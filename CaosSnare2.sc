//written by @mixfuckedup
//sharper like snare
//Part of CaosPercLib v1.3.0

CaosSnare2 : CaosEnv {

	*new {

		^super.new;

	}

	*ar {|att=0.01,rel=0.25,iphase=0.01,bw=0.5,highcutfreq=220,rq=0.5,gate=1,amp1=1,amp2=0.65,pan=0,doneAction=2|
		var sna,env;

		sna = this.signal(iphase,bw,highcutfreq,rq,amp1,amp2);
		sna = this.comp(sna,0.4,0.39,0.7);
		env = this.envKR(att,rel,gate,doneAction);

		^Pan2.ar(sna*env,pan) * CaosAmpCalibrator.trim(this);

	}

	ar {|att=0.01,rel=0.25,iphase=0.01,bw=0.5,highcutfreq=220,rq=0.5,gate=1,amp1=1,amp2=0.65,pan=0,doneAction=2|
		^this.class.ar(att,rel,iphase,bw,highcutfreq,rq,gate,amp1,amp2,pan,doneAction);

	}

	*robot {|att=0.01,rel=0.25,iphase=0.01,bw=0.5,highcutfreq=220,rq=0.5,amp1=1,amp2=0.65,t=1,tp=0,pan=0,doneAction=0|
		var sna,env,amps;

		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		sna=Limiter.ar(RHPF.ar(Silent.ar(1) + PinkNoise.ar(amps[0])+
			LFPulse.ar(Mix(220,480,1125,2220,4218),iphase,bw,amps[1]/4)+
			GrayNoise.ar(amps[0]/1.5),highcutfreq,rq),0.7);
		sna = CompanderD.ar(sna,0.4,0.39,0.7);
		env = this.envKR(att,rel,Impulse.kr(t,tp),doneAction);

		^Pan2.ar(sna*env,pan) * CaosAmpCalibrator.robotTrim(this);

	}

	*signal {|iphase,bw,highcutfreq,rq,amp1,amp2|
		var amps, tones;

		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		tones = LFPulse.ar([120,240,480], iphase, bw, amps[0]/4 * [1, 0.5, 0.25]).sum;

		^Limiter.ar(RHPF.ar(Silent.ar(1) + BrownNoise.ar(amps[1])+
			tones +
			WhiteNoise.ar(amps[1]),highcutfreq,rq),0.75);

	}

	signal {|iphase,bw,highcutfreq,rq,amp1,amp2|

		^this.class.signal(iphase,bw,highcutfreq,rq,amp1,amp2);

	}

}
