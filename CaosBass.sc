// written by @mixfuckedup
//Simple Bass
//Part of CaosPercLib v1.3.6
CaosBass : CaosEnv {

	*new {

		^super.new;

	}

	*ar {|att=0.1,rel=0.5,note=36,filtminf=60,filtmaxf=4200,filtime=0.2,rq=0.5,iphase=0.25,gate=1,amp1=1,amp2=1,pan=0,doneAction=2|
		var bass,env;
		bass = this.signal(note,filtminf,filtmaxf,filtime,rq,iphase,amp1,amp2);
		env = this.envKR(att,rel,gate,doneAction);

		^Pan2.ar(bass*env,pan) * CaosAmpCalibrator.trim(this);
	}

	ar {|att=0.1,rel=0.5,note=36,filtminf=60,filtmaxf=4200,filtime=0.2,rq=0.5,iphase=0.25,gate=1,amp1=1,amp2=1,pan=0,doneAction=2|

		^this.class.ar(att,rel,note,filtminf,filtmaxf,filtime,rq,iphase,gate,amp1,amp2,pan,doneAction);
	}

	*robot {|att=0.1,rel=0.5,note=36,filtminf=60,filtmaxf=4200,filtime=0.2,rq=0.5,iphase=0.25,amp1=1,amp2=1,t=1,tp=0,pan=0,doneAction=0|
		var bass,env,trig;

		trig = Impulse.kr(t,tp);
		bass = this.signalRobot(note,filtminf,filtmaxf,filtime,rq,iphase,amp1,amp2,trig);
		env = this.envKR(att,rel,trig,doneAction);

		^Pan2.ar(bass*env,pan) * CaosAmpCalibrator.robotTrim(this);
	}

	*signal {|note,filtminf,filtmaxf,filtime,rq,iphase,amp1,amp2|
		var bass, filtro, amps;

		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		bass = SinOsc.ar(note.midicps,0,amps[0]/2)+LFSaw.ar(note.midicps,iphase,amps[1]/4)+Silent.ar(1);
		filtro = RLPF.ar(bass,XLine.kr(filtminf,filtmaxf,filtime),rq);

		^filtro;

	}

	signal {|note,filtminf,filtmaxf,filtime,rq,iphase,amp1,amp2|

		^this.class.signal(note,filtminf,filtmaxf,filtime,rq,iphase,amp1,amp2);

	}

	*signalRobot {|note,filtminf,filtmaxf,filtime,rq,iphase,amp1,amp2,trig=0|
		var bass, filtro, amps, phase;

		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		bass = SinOsc.ar(note.midicps,0,amps[0]/2)+LFSaw.ar(note.midicps,iphase,amps[1]/4)+Silent.ar(1);
		phase = Sweep.ar(trig, 1 / filtime).clip(0,1);
		filtro = RLPF.ar(bass,filtminf + ((filtmaxf - filtminf) * phase),rq);

		^filtro;

	}

}
