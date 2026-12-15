//Written by @mixfuckedup
//Chord generator as common Guitar interval disposition with note swipping
//Part of CaosPercLib  v1.3.9
CaosGuitChords : CaosEnv {

	*new {

		^super.new;

	}

	*ar{|chord='m',att=0.05,rel=1,note=60,cutf=12000,rq=0.5,gate=1,amp=1,swipe=0,swipeDir=1,pan=0,doneAction=2|
		var sig, env;

		sig = this.signal(chord,note,cutf,rq,amp,swipe,swipeDir);
		env = this.envKR(att,rel,gate,doneAction);

		^Pan2.ar(sig*env,pan) * CaosAmpCalibrator.trim(this);
	}

	ar{|chord='m',att=0.05,rel=1,note=60,cutf=12000,rq=0.5,gate=1,amp=1,swipe=0,swipeDir=1,pan=0,doneAction=2|

		^this.class.ar(chord,att,rel,note,cutf,rq,gate,amp,swipe,swipeDir,pan,doneAction);
	}

	*robot{|chord='m',att=0.05,rel=1,note=60,cutf=12000,rq=0.5,amp=1,swipe=0,swipeDir=1,pan=0,t=1, tp=0,doneAction=0|
		var sig,trig;

		trig = Impulse.kr(t,tp);
		sig = this.signalRobot(chord,note,cutf,rq,amp,swipe,swipeDir,att,rel,trig,doneAction);
		sig = this.comp(sig);

		^Pan2.ar(sig,pan) * CaosAmpCalibrator.robotTrim(this);
	}

	*voices {|chord,note,amp|
		var interval,notes,chords,ton,third,fifth,seventh,oct,octfifth,a;
		chords=['M', 'm', 'M7', 'm7', 'Mmaj7', 'mmaj7', 'M9', 'M9m', 'm9', 'm9m'];
		interval = [
			[0,7,12,16,19,24],
			[0,7,12,15,19,24],
			[0,7,10,16,19,24],
			[0,7,10,15,19,24],
			[0,7,10,15,19,24],
			[0,7,11,16,19,24],
			[0,7,11,15,19,24],
			[0,7,14,16,19,24],
			[0,7,13,16,19,24],
			[0,7,14,15,19,24],
			[0,7,13,15,19,24]
		];
		if(chords.includes(chord),{
			notes = note+interval[chords.indexOf(chord)];
			},{7.do{"ERR: Use 'M', 'm', 'M7', 'm7', 'Mmaj7', 'mmaj7', 'M9',  'M9m', 'm9' or 'm9m' only as first CaosChord.ar argument".warn}
		});
		ton=notes[0];
		third=notes[3];
		fifth=notes[1];
		seventh=notes[2];
		octfifth=notes[4];
		oct=notes[5];
		a = CaosAmpCalibrator.amp(this, amp);
		^[
			SinOsc.ar(ton.midicps,0,a*0.85),
			LFTri.ar(fifth.midicps,0.15,a*0.5),
			LFTri.ar(seventh.midicps,0.25,a*0.45),
			LFTri.ar(third.midicps,0.5,a*0.43),
			LFTri.ar(octfifth.midicps,0.75,a*0.35),
			Saw.ar(oct.midicps,a*0.25)
		];
	}

	*swipeDelays {|swipe,swipeDir|
		var swipeTime,dir;
		swipeTime = swipe.abs;
		dir = (1 - swipeDir) / 2;
		^[0,1,2,3,4,5].collect {|i|
			swipeTime * (i + (dir * (5 - (2 * i))))
		};
	}

	*signal {|chord,note,cutf,rq,amp,swipe,swipeDir|
		var voices,delays,sint,filt;
		voices = this.voices(chord,note,amp);
		delays = this.swipeDelays(swipe,swipeDir);
		sint = Mix(voices.collect {|voice,i|
			DelayN.ar(voice + Silent.ar(1),1.0,delays[i])
		});
		filt=LPF.ar(sint,cutf,rq);

		^sint+filt;
	}

	signal {|chord,note,cutf,rq,amp,swipe,swipeDir|

		^this.class.signal(chord,note,cutf,rq,amp,swipe,swipeDir);
	}

	*signalRobot {|chord,note,cutf,rq,amp,swipe,swipeDir,att=0.05,rel=1,trig=0,doneAction=0|
		var voices,delays,sint,filt,last;
		voices = this.voices(chord,note,amp);
		delays = this.swipeDelays(swipe,swipeDir);
		last = if(swipeDir < 0, {0}, {5});
		sint = Mix(voices.collect {|voice,i|
			var eTrig,done;
			eTrig = DelayN.kr(trig,1.0,delays[i]);
			done = if(i == last, {doneAction}, {0});
			(voice + Silent.ar(1)) * EnvGen.ar(Env.perc(att,rel),eTrig,doneAction:done)
		});
		filt=LPF.ar(sint,cutf,rq);

		^sint+filt;
	}

}
