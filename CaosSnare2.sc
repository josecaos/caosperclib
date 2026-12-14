//written by @mixfuckedup
//sharper like snare
//Part of CaosPercLib v1.3.0

CaosSnare2 : CaosEnv {

	*new {

		^super.new;

	}

	*ar {|att=0.01,rel=0.18,iphase=0.01,bw=0.5,highcutfreq=120,rq=0.5,gate=1,amp1=1,amp2=0.65,pan=0,doneAction=2,balance=0.6|
		var sna,env;

		sna = this.signal(iphase,bw,highcutfreq,rq,amp1,amp2,balance);
		sna = this.comp(sna,0.4,0.39,0.7);
		env = this.envKR(att,rel,gate,doneAction);

		^Pan2.ar(sna*env,pan) * CaosAmpCalibrator.trim(this);

	}

	ar {|att=0.01,rel=0.18,iphase=0.01,bw=0.5,highcutfreq=120,rq=0.5,gate=1,amp1=1,amp2=0.65,pan=0,doneAction=2,balance=0.6|
		^this.class.ar(att,rel,iphase,bw,highcutfreq,rq,gate,amp1,amp2,pan,doneAction,balance);

	}

	*robot {|att=0.01,rel=0.25,iphase=0.01,bw=0.5,highcutfreq=220,rq=0.5,amp1=1,amp2=0.65,t=1,tp=0,pan=0,doneAction=0,balance=0.6|
		var sna,env,trig;

		trig = Impulse.kr(t,tp);
		sna = this.signalRobot(iphase,bw,highcutfreq,rq,amp1,amp2,balance);
		sna = this.comp(sna,0.4,0.39,0.7);
		env = this.envKR(att,rel,trig,doneAction);

		^Pan2.ar(sna*env,pan) * CaosAmpCalibrator.robotTrim(this);

	}

	*signalRobot {|iphase,bw,highcutfreq,rq,amp1,amp2,balance|

		^this.signal(iphase,bw,highcutfreq,rq,amp1,amp2,balance);

	}

	*signal {|iphase,bw,highcutfreq,rq,amp1,amp2,balance|
		var amps, tones, air, wood, bal;

		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		bal = balance.clip(0,1);
		tones = LFPulse.ar([120,240,480], iphase, bw, amps[0]/4 * [1, 0.5, 0.25]).sum;
		air = WhiteNoise.ar(amps[1] * (1 - bal)) + Silent.ar(1);
		wood = Resonz.ar(WhiteNoise.ar(amps[1] * bal) + Silent.ar(1), 2600, 0.15) * 1.33;

		^Limiter.ar(RHPF.ar(Silent.ar(1) + BrownNoise.ar(amps[1])+
			tones + air + wood,highcutfreq,rq),0.75);

	}

	signal {|iphase,bw,highcutfreq,rq,amp1,amp2,balance|

		^this.class.signal(iphase,bw,highcutfreq,rq,amp1,amp2,balance);

	}

}
