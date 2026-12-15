//written by @mixfuckedup
// Calibration data for CaosPercLib instruments
//Part of CaosPercLib v1.3.6

CaosAmpCalibrator {

	classvar <data;

	*initClass {
		data = (
			CaosKick: (cal: 0.72, trim: 1.0, robotTrim: 0.96),
			CaosKick2: (cal: 0.71, trim: 1.0, robotTrim: 0.72),
			CaosSnare: (cal: 1.96, trim: 1.32, robotTrim: 1.15),
			CaosSnare2: (cal: 0.50, trim: 2.10, robotTrim: 1.42),
			CaosHats: (cal: 4.93, trim: 1.79, robotTrim: 1.14),
			CaosHats2: (cal: 2.80, trim: 1.37, robotTrim: 1.37),
			CaosBass: (cal: 0.89, trim: 1.0, robotTrim: 1.63),
			CaosBass2: (cal: 1.04, trim: 1.0, robotTrim: 0.52),
			CaosPad: (cal: 1.01, trim: 0.61, robotTrim: 0.61),
			CaosPad2: (cal: 17.3, trim: 0.075, robotTrim: 0.075),
			CaosChords: (cal: 0.255, trim: 1.14, robotTrim: 1.23),
			CaosGuitChords: (cal: 0.38, trim: 0.83, robotTrim: 0.85)
		);
	}

	*entry {|class|
		var key;
		key = if(class.isKindOf(Symbol), { class }, { class.name.asSymbol });
		^data[key] ? (cal: 1.0, trim: 1.0)
	}

	*cal {|class|
		^this.entry(class)[\cal]
	}

	*trim {|class|
		^this.entry(class)[\trim]
	}

	*robotTrim {|class|
		^this.entry(class)[\robotTrim] ? this.trim(class)
	}

	*amp {|class, amp|
		^amp * this.cal(class)
	}

	*amps {|class, amp1, amp2|
		var cal;
		cal = this.cal(class);
		^[amp1 * cal, amp2 * cal]
	}

}
