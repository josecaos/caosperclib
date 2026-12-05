//written by @mixfuckedup
//rougher hihats / shakers
//Part of CaosPercLib v1.3.0

CaosHats2 : CaosEnv {

	*new {

		^super.new;

	}

	*ar {|att=0.025,rel=0.5,highcutfreq=10000,rq=0.5,gate=1,amp1=3.14,amp2=3.14,pan=0,doneAction=2|
		var hats,env;

		hats = this.signal(highcutfreq,rq,amp1,amp2);
		hats = this.comp(hats,0.5,0.49,0.7);
		env = this.envAR(att,rel,gate,doneAction);

		^Pan2.ar(hats*env,pan);

	}

	ar {|att=0.025,rel=0.5,highcutfreq=10000,rq=0.5,gate=1,amp1=3.14,amp2=3.14,pan=0,doneAction=2|
		var hats,env;

		hats = this.signal(highcutfreq,rq,amp1,amp2);
		hats = this.comp(hats,0.5,0.49,0.7);
		env = this.envAR(att,rel,gate,doneAction);

		^Pan2.ar(hats*env,pan);

	}

	*robot {|att=0.025,rel=0.5,highcutfreq=10000,rq=0.5,amp1=3.14,amp2=3.14,t=1,tp=0,pan=0,doneAction=0|
		var hats,env;

		hats = this.signal(highcutfreq,rq,amp1,amp2);
		hats = this.comp(hats,0.5,0.49,0.7);
		env = this.envAR(att,rel,Impulse.kr(t,tp),doneAction);

		^Pan2.ar(hats*env,pan);

	}

	*signal {|highcutfreq,rq,amp1,amp2|

		^Limiter.ar(BPF.ar(BrownNoise.ar(amp1/1.5)*PinkNoise.ar(amp2/2).wrap(0.32),highcutfreq,rq),0.8);

	}

	signal {|highcutfreq,rq,amp1,amp2|

		^Limiter.ar(BPF.ar(BrownNoise.ar(amp1/2)*PinkNoise.ar(amp2/2.8).wrap(0.32),highcutfreq,rq),0.8);

	}

}