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

~snare = {CaosHats.robot};
~snare = {CaosHats.robot(amp:1,amp2:0)};
~snare = {CaosHats.robot(amp:0,amp2:1)};
~snare = {CaosHats.robot(amp:1,amp2:1)};

~out = ~snare;
~out = 0;

p.pop;

