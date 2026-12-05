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

~out = ~kick;
~out = 0;

p.pop;

// CaosKick2
CaosAmpCalibrator.cal(\CaosKick2);
CaosAmpCalibrator.robotTrim(\CaosKick2);

play{CaosKick2.ar};
play{CaosKick2.ar(amp1:1,amp2:0)};
play{CaosKick2.ar(amp1:0,amp2:1)};
play{CaosKick2.ar(amp1:1,amp2:1)};
play{CaosKick2.ar(amp1:0,amp2:0)};

play{CaosKick2.new.ar};
play{CaosKick2.new.ar(amp1:1,amp2:0)};
play{CaosKick2.new.ar(amp1:0,amp2:1)};
play{CaosKick2.new.ar(amp1:1,amp2:1)};

p = ProxySpace.push;

~out.play;

~kick = {CaosKick2.robot};
~kick = {CaosKick2.robot(amp1:1,amp2:0)};
~kick = {CaosKick2.robot(amp1:0,amp2:1)};
~kick = {CaosKick2.robot(amp1:1,amp2:1)};

~out = ~kick;
~out = 0;

p.pop;