//written by @mixfuckedup
//rougher hihats / shakers
//Part of CaosPercLib v1.3.5

CaosHats2 : CaosEnv {

	*new {

		^super.new;

	}

	*ar {|att=0.025,rel=0.5,highcutfreq=10000,rq=0.5,gate=1,amp1=1,amp2=1,pan=0,doneAction=2|
		var hats,env;

		hats = this.signal(highcutfreq,rq,amp1,amp2);
		hats = this.comp(hats,0.5,0.49,0.7);
		env = this.envAR(att,rel,gate,doneAction);

		^Pan2.ar(hats*env,pan) * CaosAmpCalibrator.trim(this);

	}

	ar {|att=0.025,rel=0.5,highcutfreq=10000,rq=0.5,gate=1,amp1=1,amp2=1,pan=0,doneAction=2|

		^this.class.ar(att,rel,highcutfreq,rq,gate,amp1,amp2,pan,doneAction);

	}

	*robot {|att=0.025,rel=0.5,highcutfreq=10000,rq=0.5,amp1=1,amp2=1,t=1,tp=0,pan=0,doneAction=0|
		var hats,env;

		hats = this.signalRobot(highcutfreq,rq,amp1,amp2);
		hats = this.comp(hats,0.5,0.49,0.7);
		env = this.envAR(att,rel,Impulse.kr(t,tp),doneAction);

		^Pan2.ar(hats*env,pan) * CaosAmpCalibrator.robotTrim(this);

	}

	*signal {|highcutfreq,rq,amp1,amp2|
		var amps,sig;

		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		sig = BrownNoise.ar(amps[0]/1.5) +
			(PinkNoise.ar(amps[1]/2) + Silent.ar(1)).wrap(0.32);

		^Limiter.ar(BPF.ar(sig + Silent.ar(1),highcutfreq,rq),0.8) * (amps[0] + amps[1]).clip(0,1) + Silent.ar(1);

	}

	signal {|highcutfreq,rq,amp1,amp2|

		^this.class.signal(highcutfreq,rq,amp1,amp2);

	}

	*signalRobot {|highcutfreq,rq,amp1,amp2|

		^this.signal(highcutfreq,rq,amp1,amp2);

	}

}
