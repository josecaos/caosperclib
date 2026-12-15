// written by @mixfuckedup
// Simple hard Bass
// Part of CaosPercLib 1.3.6
CaosBass2 : CaosEnv {

	*new {

		^super.new;

	}

	*ar {|att=0.1,rel=0.5,note=36,trig=1,filtminf=60,filtmaxf=6200,filtime=1,rq=0.5,bandw=0.5,iphase=0.25,gate=1,amp1=1,amp2=1,pan=0,doneAction=2|
		var bass,env;

		bass = this.signal(note,trig,filtminf,filtmaxf,filtime,rq,bandw,iphase,amp1,amp2);
		env = this.envKR(att,rel,gate,doneAction);

		^Pan2.ar(bass*env,pan) * CaosAmpCalibrator.trim(this)

	}

	ar {|att=0.1,rel=0.5,note=36,trig=1,filtminf=60,filtmaxf=6200,filtime=1,rq=0.5,bandw=0.5,iphase=0.25,gate=1,amp1=1,amp2=1,pan=0,doneAction=2|

		^this.class.ar(att,rel,note,trig,filtminf,filtmaxf,filtime,rq,bandw,iphase,gate,amp1,amp2,pan,doneAction);

	}

	*robot {|att=0.1,rel=0.5,note=36,filtminf=60,filtmaxf=6200,filtime=1,rq=0.5,bandw=0.5,iphase=0.25,amp1=1,amp2=1,t=1,tp=0,pan=0,doneAction=0|
		var bass,env,trig;

		trig = Impulse.kr(t,tp);
		bass = this.signalRobot(note,trig,filtminf,filtmaxf,filtime,rq,bandw,iphase,amp1,amp2);
		env = this.envKR(att,rel,trig,doneAction);

		^Pan2.ar(bass*env,pan) * CaosAmpCalibrator.robotTrim(this);

	}

	*signal {|note,trig,filtminf,filtmaxf,filtime,rq,bandw,iphase,amp1,amp2|
		var bass,filtro,amps;

		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		bass = LFTri.ar(note.midicps,0,amps[0]/2)+LFPulse.ar(note.midicps,iphase,bandw,amps[1]/4)+Silent.ar(1);
		filtro = RLPF.ar(bass,Phasor.kr(Impulse.kr(trig),filtime,filtminf,filtmaxf),rq);

		^filtro;

	}

	signal {|note,trig,filtminf,filtmaxf,filtime,rq,bandw,iphase,amp1,amp2|

		^this.class.signal(note,trig,filtminf,filtmaxf,filtime,rq,bandw,iphase,amp1,amp2);

	}

	*signalRobot {|note,trig,filtminf,filtmaxf,filtime,rq,bandw,iphase,amp1,amp2|
		var bass,filtro,amps;

		amps = CaosAmpCalibrator.amps(this, amp1, amp2);
		bass = LFTri.ar(note.midicps,0,amps[0]/2)+LFPulse.ar(note.midicps,iphase,bandw,amps[1]/4)+Silent.ar(1);
		filtro = RLPF.ar(bass,Phasor.kr(trig,filtime,filtminf,filtmaxf),rq);

		^filtro;

	}

}
