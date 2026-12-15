# CaosPercLib v1.3.9

### TODOs:
- Update CaosKick and CaosKick2 Documentation
- Create documentation for all other classes
- CaosKick2
    - Update arguments
        - amp for amp1
---

### Changelog   

- ## v1.3.9
    - Apply CaosAmpCalibrator:
        - CaosChords
        - CaosGuitChords
    - CaosGuitChords
        - Implement swipe and swipeDir
            - Plays chord notes with a delay as a pick swipping

- ## v1.3.8
    - Apply CaosAmpCalibrator:
        - CaosPad
            - Update signal
                - New argument: mix
                    - Mixes between modes: Blip - Blip FM

- ## v1.3.7
    - Apply CaosAmpCalibrator:
        - CaosPad
            - Update signal
                - Fix Wave mix
                - New harm argument
                    - 0 - 4 steps adds octaves and fifths layers

- ## v1.3.6
    - Apply CaosAmpCalibrator:
        - CaosBass
        - CaosBass2
            - Add .robotSignal for filter sync fix     

- ## v1.3.5
    - Apply CaosAmpCalibrator:
        - CaosHats
        - CaosHats2
    - Bugfix:
        - If amp1 / amp2 has 0 amp value, both sound sient

- ## v1.3.4
    - Update timbre
        - CaosSnare
            - .signalRobot
        - CaosSnare2
            - .balance
            - .signalRobot
        - Recalibrations for snares

- ## v1.3.3
    - Apply CaosAmpCalibrator:
        - CaosSnare
        - CaosSnare2
    - Timbre update:
        - CaosSnare
            - Group 3 harmonics to the snare fundamental tone
        - CaosSnare2
            - Unify timbre defaults
            - Clean instance signal method code

- ## v1.3.2
    - Apply CaosAmpCalibrator:
        - CaosKick2
    - Bugfix:
        - CaosKick and CaosKick2 fails on 0 amplitude values
            - Add Silent.ar(1) to signal

- ## v1.3.1
    - Bugfix: CaosGuitChords
        - .robot method has duplicated envelope sending 0 value on trigger
    - CaosAmpCalibrator
        - Apply calibrated values to amplification table
    - Apply CaosAmpCalibrator:
        - CaosKick 
    - Test
        - Add test file for amp calibration
            - test-amp-calibration.scd

- ## v1.3.0
    - Timbre amplitude calibration
        - Normalize amplitude values for all classes
        - New Class CaosAmpCalibrator
            - Controls the amplitude of any signal to a nominal level
            - 1 as nominal amp level

- ## v1.2.8
    - Bigfixes:
        - CaosPad2: *ar out does not multiplies for envelope
        - CaosHats: *ar has a delcaration in an argument position
        - CaosPad: Distinguish between phase and width

- ## v1.2.7
    - CaosSnare: 
        - Clean code to avoid duplicated method content
        - Signal method revamp
            - Structure
            - Add new argument .fundGlideTime


- ## v1.2.6
    - CaosKick2:
        - Change wave argument name to oscType for semantic consistency
        - Clean code to avoid duplicated method content
        - New signal algorythm + more controlled amps
        - Create new signalRobot method
            - Syncs internal trigger / Modulation

- ## v1.2.5
    - Caos Env: Clean code to avoid duplicated method content
    - CaosKick: Debug .robot method
        - Create new signalRobot method
            - Syncs internal trigger / Modulation

- ## v1.2.4
    - Debug base signal method in CaosKick class 
        - Control modulation to avoid clipping on longer releases
        - Fix: amp1 and amp2 does not balance timbre properly

- ## v1.2.3
    - CaosKick2 debug

- ## v1.2.2
    - README.md
        - Add Available Classes section
    - CaosEnv
        - Add Documentation files for Help Browser
        - Update 'customSignal' method to accept Functions or UGENs as non optional input signal
    - CaosKick
        - Revamp 'signal' method for better timbre control
        - Update Documentation files for Help Browser
    - Update version number in all files

- ## v1.2.1
    - CaosEnv
        - Update Compander to avoid DC offset by adding LeakDC.ar to input signal
        - Fixed: Gate ignored in various methods
        - Fixed: envAR method use kr instead of ar
        - Fixed: customSignal method structure to properly use gate and doneAction parameters
        - Fixed: Signal method has wrong Warning message
        - Signal method update evaluations to 'switch' for better performance
        - Fixed: comp method bad Argument tresh breaks API
        - Signal method update to use indexOf(waveform)
        - Revamp LFO Signal for simpler and lighter performance
        - Improved robot method
        - Arguments updated in 'signal' for semantic consistency

- ## v1.2.0
    - General improvements and refactoring of all classes

- ## Previous versions Changelog is lost