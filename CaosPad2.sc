//written by @mixfuckedup
//Trippy pad ambience
//Part of CaosPercLib 1.3.0
CaosPad2 : CaosEnv {

	*new {

		^super.new;

	}

	*ar {|att=0.5,rel=2,note=60,maxNote=60,fm=0.00125,harm=4,gate=1,amp1=1,amp2=1,mix=1,pan=0,doneAction=2|
		var sig,env;

		sig = this.signal(att,rel,note,maxNote,fm,harm,amp1,amp2,mix);
		sig = this.comp(sig);
		env = this.envKR(att,rel,gate,doneAction);

		^Pan2.ar(sig*env,pan) * CaosAmpCalibrator.trim(this);

	}

	ar {|att=0.5,rel=2,note=60,maxNote=60,fm=0.00125,harm=4,gate=1,amp1=1,amp2=1,mix=1,pan=0,doneAction=2|

		^this.class.ar(att,rel,note,maxNote,fm,harm,gate,amp1,amp2,mix,pan,doneAction);

	}

	*robot {|att=0.5,rel=2,note=60,maxNote=60,fm=0.00125,harm=4,amp1=1,amp2=1,mix=1,pan=0,t=0.25,tp=0,doneAction=0|
		var sig,env;

		sig = this.signalRobot(att,rel,note,maxNote,fm,harm,amp1,amp2,mix);
		sig = this.comp(sig);
		env = this.envKR(att,rel,Impulse.kr(t,tp),doneAction);

		^Pan2.ar(sig*env,pan) * CaosAmpCalibrator.robotTrim(this);

	}

	*signal {|att,rel,note,maxNote,fm,harm,amp1,amp2,mix|
		var sig1,sig2,notes,freq,clean,nested,m,amps;

		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		notes = [note,maxNote].midicps;
		freq = Pulse.kr(fm,0.25,notes[1] - notes[0],notes[0]);
		m = mix.clip(0,1);
		sig1 = SinOsc.ar(freq,0,amps[0]/4);
		clean = Blip.ar(freq,harm,amps[1]/4) * 2.0;
		nested = Blip.ar(Blip.ar(fm,harm/3,notes[0],notes[1]),harm,amps[1]/4);
		sig2 = (clean * (1 - m)) + (nested * m);

		^sig1 * sig2 + Silent.ar(1);

	}

	signal {|att,rel,note,maxNote,fm,harm,amp1,amp2,mix|

		^this.class.signal(att,rel,note,maxNote,fm,harm,amp1,amp2,mix);

	}

	*signalRobot {|att,rel,note,maxNote,fm,harm,amp1,amp2,mix|

		^this.signal(att,rel,note,maxNote,fm,harm,amp1,amp2,mix);

	}

}
