//written by @mixfuckedup
//simple like snare
//Part of CaosPercLib v1.3.0

CaosSnare : CaosEnv {

	*new {

		^super.new;

	}

	*ar {|att=0.01,rel=0.25,highcutfreq=90,rq=0.9,gate=1,amp1=1,amp2=0.875,pan=0,doneAction=2,fund=238,fundGlideTime=0.125|
		var sna,env;

		sna = this.signal(highcutfreq,rq,amp1,amp2,fund,fundGlideTime);
		sna = this.comp(sna,0.5,0.6,0.7);
		env = this.envKR(att,rel,gate,doneAction);

		^Pan2.ar(sna*env,pan) * CaosAmpCalibrator.trim(this);

	}

	ar {|att=0.01,rel=0.25,highcutfreq=90,rq=0.9,gate=1,amp1=1,amp2=0.875,pan=0,doneAction=2,fund=238,fundGlideTime=0.125|

		^this.class.ar(att,rel,highcutfreq,rq,gate,amp1,amp2,pan,doneAction,fund,fundGlideTime);

	}

	*robot {|att=0.01,rel=0.35,highcutfreq=90,rq=0.9,amp1=1,amp2=0.875,t=1,tp=0,pan=0,doneAction=0,fund=238,fundGlideTime=0.125|

		var sna,env,trig;
		trig = Impulse.kr(t,tp);
		sna = this.signalRobot(highcutfreq,rq,amp1,amp2,fund,fundGlideTime,trig);
		sna = this.comp(sna,0.5,0.6,0.7);
		env = this.envKR(att,rel,trig,doneAction);

		^Pan2.ar(sna*env,pan) * CaosAmpCalibrator.robotTrim(this);

	}


	*signal {|highcutfreq,rq,amp1,amp2,fund,fundGlideTime|

		var pitchEnv, tone, noise, resNoise, toneAmp, amps, bodyEnv;

		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		pitchEnv = XLine.kr(fund * 1.12, fund, fundGlideTime);
        toneAmp = XLine.ar(amps[0], amps[0] - 0.5, fundGlideTime).max(0);
		bodyEnv = XLine.kr(1, 0.001, 0.16);

        tone = (
			LFTri.ar(pitchEnv, 0, toneAmp) +
			LFTri.ar(pitchEnv * 2, 0, toneAmp * 0.5) +
			LFTri.ar(pitchEnv * 1.5, 0, toneAmp * 0.25) +
			Saw.ar(pitchEnv * 3, toneAmp * 0.12)
		) * bodyEnv;
		noise = Silent.ar(1) + PinkNoise.ar(amps[1]/2) + GrayNoise.ar(amps[1]/2.25);
		resNoise = HPF.ar(noise, pitchEnv * 2, 0.75, toneAmp);

		^Limiter.ar(RHPF.ar(tone + noise + resNoise,highcutfreq,rq),0.9);

	}

	*signalRobot {|highcutfreq,rq,amp1,amp2,fund,fundGlideTime,trig=0|

		var pitchEnv, tone, noise, resNoise, toneAmp, amps, bodyEnv, phase;

		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		phase = Sweep.ar(trig, 1 / fundGlideTime).clip(0,1);
		pitchEnv = fund * (1 + (0.12 * (1 - phase)));
		toneAmp = (amps[0] - (0.5 * phase)).max(0);
		bodyEnv = Decay.kr(trig, 0.16);

        tone = (
			LFTri.ar(pitchEnv, 0, toneAmp) +
			LFTri.ar(pitchEnv * 2, 0, toneAmp * 0.5) +
			LFTri.ar(pitchEnv * 1.5, 0, toneAmp * 0.25) +
			Saw.ar(pitchEnv * 3, toneAmp * 0.12)
		) * bodyEnv;
		noise = Silent.ar(1) + PinkNoise.ar(amps[1]/2) + GrayNoise.ar(amps[1]/2.25);
		resNoise = HPF.ar(noise, pitchEnv * 2, 0.75, toneAmp);

		^Limiter.ar(RHPF.ar(tone + noise + resNoise,highcutfreq,rq),0.9);

	}

	signal {|highcutfreq,rq,amp1,amp2,fund,fundGlideTime|

		^this.class.signal(highcutfreq,rq,amp1,amp2,fund,fundGlideTime);

	}

}
