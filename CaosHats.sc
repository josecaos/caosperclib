//written by @mixfuckedup
//simple hihats
//Part of CaosPercLib v1.3.0
CaosHats : CaosEnv {

	*new {

		^super.new;

	}

	*ar {|att=0.01,rel=0.15,highcutfreq=10000,rq=0.5,gate=1,amp1=4.93,amp2=4.67,pan=0,doneAction=2|
		var hats,env;

		hats = this.signal(highcutfreq,rq,amp1,amp2);
		hats = this.comp(hats,0.6,0.58,0.8);
		env = this.envKR(att,rel,gate,doneAction);

		^Pan2.ar(hats*env,pan);

	}

	ar {|att=0.01,rel=0.15,highcutfreq=10000,rq=0.5,gate=1,amp1=4.93,amp2=4.67,pan=0,doneAction=2|
		var hats,env;

		hats = this.signal(highcutfreq,rq,amp1,amp2);
		hats = this.comp(hats,0.6,0.58,0.8);
		env =this.envKR(att,rel,gate,doneAction);

		^Pan2.ar(hats*env,pan);

	}

	*robot {|att=0.01,rel=0.15,highcutfreq=10000,rq=0.5,amp1=4.9285,amp2=4.67,t=1,tp=0,pan=0,doneAction=0|
		var hats,env;

		hats = this.signal(highcutfreq,rq,amp1,amp2);
		hats = this.comp(hats,0.6,0.58,0.8);
		env = this.envKR(att,rel,Impulse.kr(t,tp),doneAction);

		^Pan2.ar(hats*env,pan);
	}

	*signal {|highcutfreq,rq,amp1,amp2|
		var sig;

		sig = (WhiteNoise.ar(amp1/2)*GrayNoise.ar(amp2/2))+Silent.ar(1);

		^Limiter.ar(RHPF.ar(sig,highcutfreq,rq),0.8);

	}

	signal {|highcutfreq,rq,amp1,amp2|

		^this.class.signal(highcutfreq,rq,amp1,amp2);

	}

}