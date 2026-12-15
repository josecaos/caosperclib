//written by @mixfuckedup
//Simple ambience pad
//Part of CaosPercLib v1.3.0
CaosPad : CaosEnv {

	*new {

		^super.new;

	}

	*ar {|waveform='sin',att=3,rel=3,note=48,semi=0,phase=0.5,cutf=2920,rq=0.85,gate=1,amp=1,harm=0,pan=0,doneAction=2|
		var sig,env;

		sig = this.signal(waveform,note,semi,phase,cutf,rq,amp,harm);
		sig = this.comp(sig,0.95,0.75,0.76,0.001);
		env = this.envKR(att,rel,gate,doneAction);

		^Pan2.ar(sig*env,pan) * CaosAmpCalibrator.trim(this);

	}

	ar {|waveform='sin',att=3,rel=3,note=48,semi=0,phase=0.5,cutf=2920,rq=0.85,gate=1,amp=1,harm=0,pan=0,doneAction=2|

		^this.class.ar(waveform,att,rel,note,semi,phase,cutf,rq,gate,amp,harm,pan,doneAction);

	}

	*robot {|waveform = 'sin',att=3,rel=3,note=48,semi=0,phase=0.5,cutf=2920,rq=0.85,amp=1,harm=0,pan=0,t=0.25,tp=0,doneAction=0|
		var sig,env;

		sig = this.signalRobot(waveform,note,semi,phase,cutf,rq,amp,harm);
		sig = this.comp(sig,0.95,0.75,0.76,0.001);
		env = this.envKR(att,rel,Impulse.kr(t,tp),doneAction);

		^Pan2.ar(sig*env,pan) * CaosAmpCalibrator.robotTrim(this);

	}

	*signal {|waveform,note,semi,phase,cutf,rq,amp,harm|
		var sig,filt,osc,tag,waveindex,freqs,base,ratios,coeffs,layers,h,phaseArg;

		osc = [SinOsc,LFTri,Pulse];
		tag = ['sin','tri','pulse'];
		waveindex = tag.indexOf(waveform);

		if(waveindex != nil, {

			freqs = [note.midicps,(note + semi).midicps];
			phaseArg = if(waveform == tag[2], { phase.clip(0.01,0.99) }, { phase });
			base = Mix(osc[waveindex].ar(freqs,phaseArg,amp));
			h = harm.clip(0,4);
			ratios = [2,3,4,6];
			coeffs = [0.5,0.333333,0.25,0.166667];
			layers = ratios.collect {|ratio,i|
				osc[waveindex].ar(note.midicps * ratio,phaseArg,amp * coeffs[i] * (h - i).clip(0,1))
			};
			sig = base + Mix(layers) + Silent.ar(1);
			filt = RLPF.ar(sig,cutf,rq);

		^filt;

		}, {
		^"Use only: 'sin', 'tri' or 'pulse' as first CaosPad argument".warn;
		});

	}

	signal {|waveform,note,semi,phase,cutf,rq,amp,harm|

		^this.class.signal(waveform,note,semi,phase,cutf,rq,amp,harm);

	}

	*signalRobot {|waveform,note,semi,phase,cutf,rq,amp,harm|

		^this.signal(waveform,note,semi,phase,cutf,rq,amp,harm);

	}

}
