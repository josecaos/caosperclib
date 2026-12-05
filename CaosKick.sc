//written by @mixfuckedup
//Simple two amp kick
//Part of CaosPercLib v1.3.0

CaosKick : CaosEnv {

	*new {

		^super.new;

	}

	*ar {|att=0.01,rel=0.5,modFreq=1,modbw=0.5,freq1=60,freq2=60,lowcutfreq=40,gate=1,amp1=1,amp2=0.33,pan=0,doneAction=2|
		var sig,env;

		sig = this.signal(modFreq,modbw,freq1,freq2,lowcutfreq,amp1,amp2);
		sig = this.comp(sig);
		env = this.envKR(att,rel,gate,doneAction);

		^Pan2.ar(sig*env,pan);
	}

	ar {|att=0.01,rel=0.5,modFreq=1,modbw=0.5,freq1=60,freq2=60,lowcutfreq=40,gate=1,amp1=1,amp2=0.33,pan=0,doneAction=2|
		var sig,env;

		^this.class.ar(att,rel,modFreq,modbw,freq1,freq2,lowcutfreq,gate,amp1,amp2,pan,doneAction);
	}

	*robot {|att=0.01,rel=0.55,modFreq=1,modbw=0.5,freq1=60,freq2=60,lowcutfreq=40,amp1=1,amp2=0.33,pan=0,t=1,tp=0,doneAction=0|
		var sig,env,trig;

		trig = Impulse.kr(t,tp.wrap(0,1));
		sig = this.signalRobot(modFreq,modbw,freq1,freq2,lowcutfreq,amp1,amp2,trig);
		sig = this.comp(sig);
		env = this.envKR(att,rel,trig,doneAction);

		^Pan2.ar(sig*env,pan) * CaosAmpCalibrator.robotTrim(this);

	}

	*signal {|modFreq,modbw,freq1,freq2,lowcutfreq,amp1,amp2|
    	var mod, sig1, sig2, sig, floor, amps;
    
		floor = 20;
		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		mod = Pulse.ar(modFreq, modbw,freq1,freq2).max(floor);
    	sig1 = SinOsc.ar(mod, 0, amps[0]);
    	sig2 = LFTri.ar(mod, 0, amps[1]);
    	sig = LeakDC.ar(sig1 + sig2 + Silent.ar(1));
    
    	^RHPF.ar(sig, lowcutfreq, 0.99);
	}

	signal {|modFreq,modbw,freq1,freq2,lowcutfreq,amp1,amp2|

		^this.class.signal(modFreq,modbw,freq1,freq2,lowcutfreq,amp1,amp2);

	}

	*signalRobot {|modFreq,modbw,freq1,freq2,lowcutfreq,amp1,amp2,trig=0|
    	var mod, sig1, sig2, sig, phase, low, high, floor, amps;

		floor = 20;
		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		low = freq2 - freq1;
		high = freq2 + freq1;

    	phase = Phasor.ar(trig, modFreq / SampleRate.ir, 0, 1, 0);
    	mod   = Select.ar(phase < modbw, [DC.ar(low),DC.ar(high)]).max(floor);

    	sig1 = SinOsc.ar(mod, 0, amps[0]);
    	sig2 = LFTri.ar(mod, 0, amps[1]);
    	sig  = LeakDC.ar(sig1 + sig2);

    	^RHPF.ar(sig, lowcutfreq, 0.99);
	}

}
