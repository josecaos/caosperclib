// Audio test for amp calibration
s.boot;

// CaosKick
CaosAmpCalibrator.cal(\CaosKick);
CaosAmpCalibrator.robotTrim(\CaosKick);

play{CaosKick.ar};
play{CaosKick.ar(amp1:1,amp2:0)};
play{CaosKick.ar(amp1:0,amp2:1)};
play{CaosKick.ar(amp1:1,amp2:1)};
play{CaosKick.ar(amp1:0,amp2:0)};

play{CaosKick.new.ar};
play{CaosKick.new.ar(amp1:1,amp2:0)};
play{CaosKick.new.ar(amp1:0,amp2:1)};
play{CaosKick.new.ar(amp1:1,amp2:1)};

p = ProxySpace.push;

~out.play;

~kick = {CaosKick.robot};
~kick = {CaosKick.robot(amp1:1,amp2:0)};
~kick = {CaosKick.robot(amp1:0,amp2:1)};
~kick = {CaosKick.robot(amp1:1,amp2:1)};
~kick = {CaosKick.robot(amp1:0,amp2:0)};

~out = ~kick;
~out = 0;

p.pop;

// CaosKick2
CaosAmpCalibrator.cal(\CaosKick2);
CaosAmpCalibrator.robotTrim(\CaosKick2);

play{CaosKick2.ar};
play{CaosKick2.ar(amp:1,amp2:0)};
play{CaosKick2.ar(amp:0,amp2:1)};
play{CaosKick2.ar(amp:1,amp2:1)};
play{CaosKick2.ar(amp:0,amp2:0)};

play{CaosKick2.new.ar};
play{CaosKick2.new.ar(amp:1,amp2:0)};
play{CaosKick2.new.ar(amp:0,amp2:1)};
play{CaosKick2.new.ar(amp:1,amp2:1)};
play{CaosKick2.new.ar(amp:0,amp2:0)};

p = ProxySpace.push;

~out.play;

~kick = {CaosKick2.robot};
~kick = {CaosKick2.robot(amp:1,amp2:0)};
~kick = {CaosKick2.robot(amp:0,amp2:1)};
~kick = {CaosKick2.robot(amp:1,amp2:1)};

~out = ~kick;
~out = 0;

p.pop;

// CaosSnare
CaosAmpCalibrator.cal(\CaosSnare);
CaosAmpCalibrator.trim(\CaosSnare);
CaosAmpCalibrator.robotTrim(\CaosSnare);

s.boot;
play{CaosSnare.ar};
play{CaosSnare.ar(amp1:1,amp2:0)};
play{CaosSnare.ar(amp1:1,amp2:0.7,fund:120)};
play{CaosSnare.ar(amp1:1,amp2:0.2,fund:2490)};
play{CaosSnare.ar(amp1:0.55,amp2:0,fund:20)};
play{CaosSnare.ar(amp1:1,amp2:0.5)};
play{CaosSnare.ar(amp1:0,amp2:1)};
play{CaosSnare.ar(amp1:1,amp2:1)};
play{CaosSnare.ar(amp1:0,amp2:0)};


a = Array.series(101,0,0.01);
b = Array.series(320,36,1);
play{CaosSnare.ar(amp1:a.choose.postcln,amp2:a.choose.postcln,fund:b.choose.postcln)};

play{CaosSnare.new.ar};
play{CaosSnare.new.ar(amp1:1,amp2:0)};
play{CaosSnare.new.ar(amp1:0,amp2:1)};
play{CaosSnare.new.ar(amp1:1,amp2:1)};
play{CaosSnare.new.ar(amp1:0,amp2:0)};

p = ProxySpace.push(s.boot);

~out.play;

~snare = {CaosSnare.robot};
~snare = {CaosSnare.robot(amp1:1,amp2:0)};
~snare = {CaosSnare.robot(amp1:0,amp2:1)};
~snare = {CaosSnare.robot(amp1:1,amp2:1)};

~out = ~snare;
~out = 0;

p.pop;

// CaosSnare2
CaosAmpCalibrator.cal(\CaosSnare2);
CaosAmpCalibrator.trim(\CaosSnare2);
CaosAmpCalibrator.robotTrim(\CaosSnare2);

s.boot;
play{CaosSnare.ar};
play{CaosSnare2.ar};
play{CaosSnare2.ar(amp1:1,amp2:0)};
play{CaosSnare2.ar(amp1:0,amp2:1)};
play{CaosSnare2.ar(amp1:1,amp2:1)};
play{CaosSnare2.ar(amp1:0,amp2:0)};
play{CaosSnare2.ar(amp1:1,amp2:0.5,balance:1)};
play{CaosSnare2.ar(amp1:1,amp2:0.5,balance:0.01)};
play{CaosSnare2.ar(amp1:0.5,amp2:1,balance:1)};
play{CaosSnare2.ar(amp1:1,amp2:0.5,balance:0.01)};


play{CaosSnare2.new.ar};
play{CaosSnare2.new.ar(amp1:1,amp2:0)};
play{CaosSnare2.new.ar(amp1:0,amp2:1)};
play{CaosSnare2.new.ar(amp1:1,amp2:1)};
play{CaosSnare2.new.ar(amp1:0,amp2:0)};

p = ProxySpace.push;

~out.play;

~snare = {CaosSnare2.robot};
~snare = {CaosSnare2.robot(amp:1,amp2:0)};
~snare = {CaosSnare2.robot(amp:0,amp2:1)};
~snare = {CaosSnare2.robot(amp:1,amp2:1)};

~out = ~snare;
~out = 0;

p.pop;

// CaosHats
CaosAmpCalibrator.cal(\CaosHats);
CaosAmpCalibrator.trim(\CaosHats);
CaosAmpCalibrator.robotTrim(\CaosHats);

s.boot;
play{CaosHats.ar};
play{CaosHats.ar(amp1:1,amp2:0)};
play{CaosHats.ar(amp1:0,amp2:1)};
play{CaosHats.ar(amp1:1,amp2:1)};
play{CaosHats.ar(amp1:0,amp2:0)};

play{CaosHats.new.ar};
play{CaosHats.new.ar(amp1:1,amp2:0)};
play{CaosHats.new.ar(amp1:0,amp2:1)};
play{CaosHats.new.ar(amp1:1,amp2:1)};
play{CaosHats.new.ar(amp1:0,amp2:0)};

p = ProxySpace.push;

~out.play;

~hats = {CaosHats.robot};
~hats = {CaosHats.robot(amp1:1,amp2:0)};
~hats = {CaosHats.robot(amp1:0,amp2:1)};
~hats = {CaosHats.robot(amp1:1,amp2:1)};

~out = ~hats;
~out = 0;

p.pop;

// CaosHats2
CaosAmpCalibrator.cal(\CaosHats2);
CaosAmpCalibrator.trim(\CaosHats2);
CaosAmpCalibrator.robotTrim(\CaosHats2);

s.boot;
play{CaosHats.ar};
play{CaosHats2.ar};
play{CaosHats2.ar(amp1:1,amp2:0)};
play{CaosHats2.ar(amp1:0,amp2:1)};
play{CaosHats2.ar(amp1:1,amp2:1)};
play{CaosHats2.ar(amp1:0,amp2:0)};

play{CaosHats2.new.ar};
play{CaosHats2.new.ar(amp1:1,amp2:0)};
play{CaosHats2.new.ar(amp1:0,amp2:1)};
play{CaosHats2.new.ar(amp1:1,amp2:1)};
play{CaosHats2.new.ar(amp1:0,amp2:0)};

p = ProxySpace.push;

~out.play;

~hats = {CaosHats2.robot};
~hats = {CaosHats2.robot(amp1:1,amp2:0)};
~hats = {CaosHats2.robot(amp1:0,amp2:1)};
~hats = {CaosHats2.robot(amp1:1,amp2:1)};

~out = ~hats;
~out = 0;

p.pop;

// CaosBass
CaosAmpCalibrator.cal(\CaosBass);
CaosAmpCalibrator.trim(\CaosBass);
CaosAmpCalibrator.robotTrim(\CaosBass);

s.boot;
play{CaosBass.ar};
play{CaosBass.ar(amp1:1,amp2:0)};
play{CaosBass.ar(amp1:0,amp2:1)};
play{CaosBass.ar(amp1:1,amp2:1)};
play{CaosBass.ar(amp1:0,amp2:0)};

play{CaosBass.new.ar};
play{CaosBass.new.ar(amp1:1,amp2:0)};
play{CaosBass.new.ar(amp1:0,amp2:1)};
play{CaosBass.new.ar(amp1:1,amp2:1)};
play{CaosBass.new.ar(amp1:0,amp2:0)};

p = ProxySpace.push;

~out.play;

~bass = {CaosBass.robot};
~bass = {CaosBass.robot(amp1:1,amp2:0)};
~bass = {CaosBass.robot(amp1:0,amp2:1)};
~bass = {CaosBass.robot(amp1:1,amp2:1)};

~out = ~bass;
~out = 0;

p.pop;

// CaosBass2
CaosAmpCalibrator.cal(\CaosBass2);
CaosAmpCalibrator.trim(\CaosBass2);
CaosAmpCalibrator.robotTrim(\CaosBass2);

s.boot;
play{CaosBass.ar};
play{CaosBass2.ar};
play{CaosBass2.ar(amp1:1,amp2:0)};
play{CaosBass2.ar(amp1:0,amp2:1)};
play{CaosBass2.ar(amp1:1,amp2:1)};
play{CaosBass2.ar(amp1:0,amp2:0)};

play{CaosBass2.new.ar};
play{CaosBass2.new.ar(amp1:1,amp2:0)};
play{CaosBass2.new.ar(amp1:0,amp2:1)};
play{CaosBass2.new.ar(amp1:1,amp2:1)};
play{CaosBass2.new.ar(amp1:0,amp2:0)};

p = ProxySpace.push;

~out.play;

~bass = {CaosBass2.robot};
~bass = {CaosBass2.robot(0.01,2,filtime:8)};
~bass = {CaosBass2.robot(amp1:1,amp2:0)};
~bass = {CaosBass2.robot(amp1:0,amp2:1)};
~bass = {CaosBass2.robot(amp1:1,amp2:1)};

~out = ~bass;
~out = 0;

p.pop;

// CaosPad
CaosAmpCalibrator.cal(\CaosPad);
CaosAmpCalibrator.trim(\CaosPad);
CaosAmpCalibrator.robotTrim(\CaosPad);

s.boot;
play{CaosPad.ar};
play{CaosPad.ar('sin')};
play{CaosPad.ar('tri')};
play{CaosPad.ar('pulse')};
play{CaosPad.ar('tri',0.01,1,Scale.dorian.degrees.choose+48,semi:Array.series(12,0,1).choose,harm:Array.series(6,0.1).choose)};
play{CaosPad.robot('sin',0.01,1,Scale.dorian.degrees.choose+48,semi:Array.series(12,0,1).choose,harm:Array.series(6,0.1).choose)};


play{CaosPad.new.ar};
play{CaosPad.ar('tri',0.01,1,Scale.dorian.degrees.choose+48,semi:Array.series(12,0,1).choose,harm:Array.series(6,0.1).choose)};
play{CaosPad.robot('sin',0.01,1,Scale.dorian.degrees.choose+48,semi:Array.series(12,0,1).choose,harm:Array.series(6,0.1).choose)};

p = ProxySpace.push(s.boot);

~out.play;

~pad = {CaosPad.robot};
~pad = {CaosPad.robot('pulse',0.01,1,Scale.dorian.degrees.choose+48,semi:3,harm:0,t:2)};
~pad = {CaosPad.robot('tri',1,4,Scale.minor.degrees.choose+36,semi:7,harm:0,t:0.5)};
~pad = {CaosPad.robot('pulse',1,4,Scale.minor.degrees.choose+36,semi:3,harm:1,t:0.5)};
~pad = {CaosPad.robot('pulse',1,4,36,semi:0,harm:2,t:0.5)};
~pad = {CaosPad.robot(amp:0.25)};
~out = ~pad;
~out = 0;

p.pop;

// CaosPad
CaosAmpCalibrator.cal(\CaosPad2);
CaosAmpCalibrator.trim(\CaosPad2);
CaosAmpCalibrator.robotTrim(\CaosPad2);

s.boot;
play{CaosPad2.ar};


play{CaosPad.new.ar};

p = ProxySpace.push(s.boot);

~out.play;

~pad = {CaosPad.robot};

~out = ~pad;
~out = 0;

p.pop;

