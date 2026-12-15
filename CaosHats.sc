//written by @mixfuckedup
//simple hihats
//Part of CaosPercLib v1.3.5
CaosHats : CaosEnv {

	*new {

		^super.new;

	}

	*ar {|att=0.01,rel=0.15,highcutfreq=10000,rq=0.5,gate=1,amp1=1,amp2=0.95,pan=0,doneAction=2|
		var hats,env;

		hats = this.signal(highcutfreq,rq,amp1,amp2);
		hats = this.comp(hats,0.6,0.58,0.8);
		env = this.envKR(att,rel,gate,doneAction);

		^Pan2.ar(hats*env,pan) * CaosAmpCalibrator.trim(this);

	}

	ar {|att=0.01,rel=0.15,highcutfreq=10000,rq=0.5,gate=1,amp1=1,amp2=0.95,pan=0,doneAction=2|

		^this.class.ar(att,rel,highcutfreq,rq,gate,amp1,amp2,pan,doneAction);

	}

	*robot {|att=0.01,rel=0.15,highcutfreq=10000,rq=0.5,amp1=1,amp2=0.95,t=1,tp=0,pan=0,doneAction=0|
		var hats,env;

		hats = this.signalRobot(highcutfreq,rq,amp1,amp2);
		hats = this.comp(hats,0.6,0.58,0.8);
		env = this.envKR(att,rel,Impulse.kr(t,tp),doneAction);

		^Pan2.ar(hats*env,pan) * CaosAmpCalibrator.robotTrim(this);

	}

	*signal {|highcutfreq,rq,amp1,amp2|
		var sig,amps;

		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		sig = WhiteNoise.ar(amps[0]/2) + GrayNoise.ar(amps[1]/2) + Silent.ar(1);

		^Limiter.ar(RHPF.ar(sig,highcutfreq,rq),0.8);

	}

	signal {|highcutfreq,rq,amp1,amp2|

		^this.class.signal(highcutfreq,rq,amp1,amp2);

	}

	*signalRobot {|highcutfreq,rq,amp1,amp2|

		^this.signal(highcutfreq,rq,amp1,amp2);

	}

}
