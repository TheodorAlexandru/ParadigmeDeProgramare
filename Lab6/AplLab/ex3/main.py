import os


class AudioFile:
    def __init__(self, filename):
        if not filename.endswith(self.ext):
            raise Exception("Format nesuportat")
        self.filename = filename


class MP3File(AudioFile):
    ext = "mp3"

    def play(self):
        print("se canta {} un mp3".format(self.filename))


class WavFile(AudioFile):
    ext = "wav"

    def play(self):
        print("se canta {} un wav".format(self.filename))


class OggFile(AudioFile):
    ext = "ogg"

    def play(self):
        print("se canta {} un ogg".format(self.filename))


class FlacFile:
    def __init__(self, filename):
        if not filename.endswith(".flac"):
            raise Exception("Format necunoscut")
        self.filename = filename

    def play(self):
        print("se canta {} un flac".format(self.filename))


if __name__ == '__main__':
    filename = input('a.mp3; a.wav; a.ogg; a.flac file = ')
    name, extensie = os.path.splitext(filename)
    if os.path.isfile(filename):
        if extensie == ".mp3":
            mp3 = MP3File(filename)
            mp3.play()
        elif extensie == ".wav":
            wav = WavFile(filename)
            wav.play()
        elif extensie == ".ogg":
            ogg = OggFile(filename)
            ogg.play()
        elif extensie == ".flac":
            flac = FlacFile(filename)
            flac.play()
        else:
            print("Format necunoscut")
    else:
        print("nu exista acest fisier")
