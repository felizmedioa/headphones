package e0;

import I.c;
import Y1.H;
import android.content.res.AssetManager;
import android.location.Location;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* renamed from: e0.c  reason: case insensitive filesystem */
public class C0404c {

    /* renamed from: A  reason: collision with root package name */
    public static final byte[] f5056A = {102, 116, 121, 112};

    /* renamed from: B  reason: collision with root package name */
    public static final byte[] f5057B = {109, 105, 102, 49};

    /* renamed from: C  reason: collision with root package name */
    public static final byte[] f5058C = {104, 101, 105, 99};

    /* renamed from: D  reason: collision with root package name */
    public static final byte[] f5059D = {79, 76, 89, 77, 80, 0};

    /* renamed from: E  reason: collision with root package name */
    public static final byte[] f5060E = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};

    /* renamed from: F  reason: collision with root package name */
    public static final byte[] f5061F = {-119, 80, 78, 71, 13, 10, 26, 10};

    /* renamed from: G  reason: collision with root package name */
    public static final byte[] f5062G = {101, 88, 73, 102};

    /* renamed from: H  reason: collision with root package name */
    public static final byte[] f5063H = {73, 72, 68, 82};

    /* renamed from: I  reason: collision with root package name */
    public static final byte[] f5064I = {73, 69, 78, 68};

    /* renamed from: J  reason: collision with root package name */
    public static final byte[] f5065J = {82, 73, 70, 70};

    /* renamed from: K  reason: collision with root package name */
    public static final byte[] f5066K = {87, 69, 66, 80};

    /* renamed from: L  reason: collision with root package name */
    public static final byte[] f5067L = {69, 88, 73, 70};

    /* renamed from: M  reason: collision with root package name */
    public static final byte[] f5068M = {-99, 1, 42};
    public static final byte[] N = "VP8X".getBytes(Charset.defaultCharset());

    /* renamed from: O  reason: collision with root package name */
    public static final byte[] f5069O = "VP8L".getBytes(Charset.defaultCharset());

    /* renamed from: P  reason: collision with root package name */
    public static final byte[] f5070P = "VP8 ".getBytes(Charset.defaultCharset());

    /* renamed from: Q  reason: collision with root package name */
    public static final byte[] f5071Q = "ANIM".getBytes(Charset.defaultCharset());

    /* renamed from: R  reason: collision with root package name */
    public static final byte[] f5072R = "ANMF".getBytes(Charset.defaultCharset());

    /* renamed from: S  reason: collision with root package name */
    public static final SimpleDateFormat f5073S;

    /* renamed from: T  reason: collision with root package name */
    public static final String[] f5074T = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: U  reason: collision with root package name */
    public static final int[] f5075U = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: V  reason: collision with root package name */
    public static final byte[] f5076V = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: W  reason: collision with root package name */
    public static final C0406e f5077W = new C0406e("StripOffsets", 273, 3);

    /* renamed from: X  reason: collision with root package name */
    public static final C0406e[][] f5078X;

    /* renamed from: Y  reason: collision with root package name */
    public static final C0406e[] f5079Y = {new C0406e("SubIFDPointer", 330, 4), new C0406e("ExifIFDPointer", 34665, 4), new C0406e("GPSInfoIFDPointer", 34853, 4), new C0406e("InteroperabilityIFDPointer", 40965, 4), new C0406e("CameraSettingsIFDPointer", 8224, 1), new C0406e("ImageProcessingIFDPointer", 8256, 1)};

    /* renamed from: Z  reason: collision with root package name */
    public static final HashMap[] f5080Z = new HashMap[10];

    /* renamed from: a0  reason: collision with root package name */
    public static final HashMap[] f5081a0 = new HashMap[10];

    /* renamed from: b0  reason: collision with root package name */
    public static final HashSet f5082b0 = new HashSet(Arrays.asList(new String[]{"FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"}));

    /* renamed from: c0  reason: collision with root package name */
    public static final HashMap f5083c0 = new HashMap();

    /* renamed from: d0  reason: collision with root package name */
    public static final Charset f5084d0;

    /* renamed from: e0  reason: collision with root package name */
    public static final byte[] f5085e0;

    /* renamed from: f0  reason: collision with root package name */
    public static final byte[] f5086f0;

    /* renamed from: g0  reason: collision with root package name */
    public static final Pattern f5087g0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

    /* renamed from: h0  reason: collision with root package name */
    public static final Pattern f5088h0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

    /* renamed from: i0  reason: collision with root package name */
    public static final Pattern f5089i0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

    /* renamed from: u  reason: collision with root package name */
    public static final boolean f5090u = Log.isLoggable("ExifInterface", 3);

    /* renamed from: v  reason: collision with root package name */
    public static final List f5091v = Arrays.asList(new Integer[]{1, 6, 3, 8});

    /* renamed from: w  reason: collision with root package name */
    public static final List f5092w = Arrays.asList(new Integer[]{2, 7, 4, 5});

    /* renamed from: x  reason: collision with root package name */
    public static final int[] f5093x = {8, 8, 8};

    /* renamed from: y  reason: collision with root package name */
    public static final int[] f5094y = {8};

    /* renamed from: z  reason: collision with root package name */
    public static final byte[] f5095z = {-1, -40, -1};

    /* renamed from: a  reason: collision with root package name */
    public String f5096a;

    /* renamed from: b  reason: collision with root package name */
    public FileDescriptor f5097b;

    /* renamed from: c  reason: collision with root package name */
    public AssetManager.AssetInputStream f5098c;

    /* renamed from: d  reason: collision with root package name */
    public int f5099d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f5100e;

    /* renamed from: f  reason: collision with root package name */
    public final HashMap[] f5101f;

    /* renamed from: g  reason: collision with root package name */
    public final HashSet f5102g;
    public ByteOrder h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5103i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f5104j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f5105k;

    /* renamed from: l  reason: collision with root package name */
    public int f5106l;

    /* renamed from: m  reason: collision with root package name */
    public int f5107m;

    /* renamed from: n  reason: collision with root package name */
    public byte[] f5108n;

    /* renamed from: o  reason: collision with root package name */
    public int f5109o;

    /* renamed from: p  reason: collision with root package name */
    public int f5110p;

    /* renamed from: q  reason: collision with root package name */
    public int f5111q;

    /* renamed from: r  reason: collision with root package name */
    public int f5112r;

    /* renamed from: s  reason: collision with root package name */
    public int f5113s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f5114t;

    /* renamed from: e0.c$a */
    public static class a extends FilterOutputStream {

        /* renamed from: a  reason: collision with root package name */
        public final OutputStream f5115a;

        /* renamed from: b  reason: collision with root package name */
        public ByteOrder f5116b;

        public a(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f5115a = outputStream;
            this.f5116b = byteOrder;
        }

        public void setByteOrder(ByteOrder byteOrder) {
            this.f5116b = byteOrder;
        }

        public void write(byte[] bArr) {
            this.f5115a.write(bArr);
        }

        public void writeByte(int i2) {
            this.f5115a.write(i2);
        }

        public void writeInt(int i2) {
            ByteOrder byteOrder = this.f5116b;
            ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
            OutputStream outputStream = this.f5115a;
            if (byteOrder == byteOrder2) {
                outputStream.write(i2 & 255);
                outputStream.write((i2 >>> 8) & 255);
                outputStream.write((i2 >>> 16) & 255);
                outputStream.write((i2 >>> 24) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                outputStream.write((i2 >>> 24) & 255);
                outputStream.write((i2 >>> 16) & 255);
                outputStream.write((i2 >>> 8) & 255);
                outputStream.write(i2 & 255);
            }
        }

        public void writeShort(short s2) {
            ByteOrder byteOrder = this.f5116b;
            ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
            OutputStream outputStream = this.f5115a;
            if (byteOrder == byteOrder2) {
                outputStream.write(s2 & 255);
                outputStream.write((s2 >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                outputStream.write((s2 >>> 8) & 255);
                outputStream.write(s2 & 255);
            }
        }

        public void writeUnsignedInt(long j2) {
            writeInt((int) j2);
        }

        public void writeUnsignedShort(int i2) {
            writeShort((short) i2);
        }

        public void write(byte[] bArr, int i2, int i3) {
            this.f5115a.write(bArr, i2, i3);
        }
    }

    static {
        C0406e[] eVarArr = {new C0406e("NewSubfileType", 254, 4), new C0406e("SubfileType", 255, 4), new C0406e("ImageWidth", 256, 3, 4), new C0406e("ImageLength", 257, 3, 4), new C0406e("BitsPerSample", 258, 3), new C0406e("Compression", 259, 3), new C0406e("PhotometricInterpretation", 262, 3), new C0406e("ImageDescription", 270, 2), new C0406e("Make", 271, 2), new C0406e("Model", 272, 2), new C0406e("StripOffsets", 273, 3, 4), new C0406e("Orientation", 274, 3), new C0406e("SamplesPerPixel", 277, 3), new C0406e("RowsPerStrip", 278, 3, 4), new C0406e("StripByteCounts", 279, 3, 4), new C0406e("XResolution", 282, 5), new C0406e("YResolution", 283, 5), new C0406e("PlanarConfiguration", 284, 3), new C0406e("ResolutionUnit", 296, 3), new C0406e("TransferFunction", 301, 3), new C0406e("Software", 305, 2), new C0406e("DateTime", 306, 2), new C0406e("Artist", 315, 2), new C0406e("WhitePoint", 318, 5), new C0406e("PrimaryChromaticities", 319, 5), new C0406e("SubIFDPointer", 330, 4), new C0406e("JPEGInterchangeFormat", 513, 4), new C0406e("JPEGInterchangeFormatLength", 514, 4), new C0406e("YCbCrCoefficients", 529, 5), new C0406e("YCbCrSubSampling", 530, 3), new C0406e("YCbCrPositioning", 531, 3), new C0406e("ReferenceBlackWhite", 532, 5), new C0406e("Copyright", 33432, 2), new C0406e("ExifIFDPointer", 34665, 4), new C0406e("GPSInfoIFDPointer", 34853, 4), new C0406e("SensorTopBorder", 4, 4), new C0406e("SensorLeftBorder", 5, 4), new C0406e("SensorBottomBorder", 6, 4), new C0406e("SensorRightBorder", 7, 4), new C0406e("ISO", 23, 3), new C0406e("JpgFromRaw", 46, 7), new C0406e("Xmp", 700, 1)};
        C0406e[] eVarArr2 = {new C0406e("ExposureTime", 33434, 5), new C0406e("FNumber", 33437, 5), new C0406e("ExposureProgram", 34850, 3), new C0406e("SpectralSensitivity", 34852, 2), new C0406e("PhotographicSensitivity", 34855, 3), new C0406e("OECF", 34856, 7), new C0406e("SensitivityType", 34864, 3), new C0406e("StandardOutputSensitivity", 34865, 4), new C0406e("RecommendedExposureIndex", 34866, 4), new C0406e("ISOSpeed", 34867, 4), new C0406e("ISOSpeedLatitudeyyy", 34868, 4), new C0406e("ISOSpeedLatitudezzz", 34869, 4), new C0406e("ExifVersion", 36864, 2), new C0406e("DateTimeOriginal", 36867, 2), new C0406e("DateTimeDigitized", 36868, 2), new C0406e("OffsetTime", 36880, 2), new C0406e("OffsetTimeOriginal", 36881, 2), new C0406e("OffsetTimeDigitized", 36882, 2), new C0406e("ComponentsConfiguration", 37121, 7), new C0406e("CompressedBitsPerPixel", 37122, 5), new C0406e("ShutterSpeedValue", 37377, 10), new C0406e("ApertureValue", 37378, 5), new C0406e("BrightnessValue", 37379, 10), new C0406e("ExposureBiasValue", 37380, 10), new C0406e("MaxApertureValue", 37381, 5), new C0406e("SubjectDistance", 37382, 5), new C0406e("MeteringMode", 37383, 3), new C0406e("LightSource", 37384, 3), new C0406e("Flash", 37385, 3), new C0406e("FocalLength", 37386, 5), new C0406e("SubjectArea", 37396, 3), new C0406e("MakerNote", 37500, 7), new C0406e("UserComment", 37510, 7), new C0406e("SubSecTime", 37520, 2), new C0406e("SubSecTimeOriginal", 37521, 2), new C0406e("SubSecTimeDigitized", 37522, 2), new C0406e("FlashpixVersion", 40960, 7), new C0406e("ColorSpace", 40961, 3), new C0406e("PixelXDimension", 40962, 3, 4), new C0406e("PixelYDimension", 40963, 3, 4), new C0406e("RelatedSoundFile", 40964, 2), new C0406e("InteroperabilityIFDPointer", 40965, 4), new C0406e("FlashEnergy", 41483, 5), new C0406e("SpatialFrequencyResponse", 41484, 7), new C0406e("FocalPlaneXResolution", 41486, 5), new C0406e("FocalPlaneYResolution", 41487, 5), new C0406e("FocalPlaneResolutionUnit", 41488, 3), new C0406e("SubjectLocation", 41492, 3), new C0406e("ExposureIndex", 41493, 5), new C0406e("SensingMethod", 41495, 3), new C0406e("FileSource", 41728, 7), new C0406e("SceneType", 41729, 7), new C0406e("CFAPattern", 41730, 7), new C0406e("CustomRendered", 41985, 3), new C0406e("ExposureMode", 41986, 3), new C0406e("WhiteBalance", 41987, 3), new C0406e("DigitalZoomRatio", 41988, 5), new C0406e("FocalLengthIn35mmFilm", 41989, 3), new C0406e("SceneCaptureType", 41990, 3), new C0406e("GainControl", 41991, 3), new C0406e("Contrast", 41992, 3), new C0406e("Saturation", 41993, 3), new C0406e("Sharpness", 41994, 3), new C0406e("DeviceSettingDescription", 41995, 7), new C0406e("SubjectDistanceRange", 41996, 3), new C0406e("ImageUniqueID", 42016, 2), new C0406e("CameraOwnerName", 42032, 2), new C0406e("BodySerialNumber", 42033, 2), new C0406e("LensSpecification", 42034, 5), new C0406e("LensMake", 42035, 2), new C0406e("LensModel", 42036, 2), new C0406e("Gamma", 42240, 5), new C0406e("DNGVersion", 50706, 1), new C0406e("DefaultCropSize", 50720, 3, 4)};
        C0406e[] eVarArr3 = {new C0406e("GPSVersionID", 0, 1), new C0406e("GPSLatitudeRef", 1, 2), new C0406e("GPSLatitude", 2, 5, 10), new C0406e("GPSLongitudeRef", 3, 2), new C0406e("GPSLongitude", 4, 5, 10), new C0406e("GPSAltitudeRef", 5, 1), new C0406e("GPSAltitude", 6, 5), new C0406e("GPSTimeStamp", 7, 5), new C0406e("GPSSatellites", 8, 2), new C0406e("GPSStatus", 9, 2), new C0406e("GPSMeasureMode", 10, 2), new C0406e("GPSDOP", 11, 5), new C0406e("GPSSpeedRef", 12, 2), new C0406e("GPSSpeed", 13, 5), new C0406e("GPSTrackRef", 14, 2), new C0406e("GPSTrack", 15, 5), new C0406e("GPSImgDirectionRef", 16, 2), new C0406e("GPSImgDirection", 17, 5), new C0406e("GPSMapDatum", 18, 2), new C0406e("GPSDestLatitudeRef", 19, 2), new C0406e("GPSDestLatitude", 20, 5), new C0406e("GPSDestLongitudeRef", 21, 2), new C0406e("GPSDestLongitude", 22, 5), new C0406e("GPSDestBearingRef", 23, 2), new C0406e("GPSDestBearing", 24, 5), new C0406e("GPSDestDistanceRef", 25, 2), new C0406e("GPSDestDistance", 26, 5), new C0406e("GPSProcessingMethod", 27, 7), new C0406e("GPSAreaInformation", 28, 7), new C0406e("GPSDateStamp", 29, 2), new C0406e("GPSDifferential", 30, 3), new C0406e("GPSHPositioningError", 31, 5)};
        C0406e[] eVarArr4 = {new C0406e("InteroperabilityIndex", 1, 2)};
        C0406e eVar = new C0406e("NewSubfileType", 254, 4);
        C0406e eVar2 = new C0406e("SubfileType", 255, 4);
        C0406e[] eVarArr5 = eVarArr3;
        C0406e eVar3 = eVar;
        C0406e eVar4 = new C0406e("ThumbnailImageWidth", 256, 3, 4);
        C0406e eVar5 = new C0406e("ThumbnailImageLength", 257, 3, 4);
        C0406e eVar6 = new C0406e("BitsPerSample", 258, 3);
        C0406e eVar7 = new C0406e("Compression", 259, 3);
        C0406e eVar8 = new C0406e("PhotometricInterpretation", 262, 3);
        C0406e eVar9 = new C0406e("ImageDescription", 270, 2);
        C0406e eVar10 = new C0406e("Make", 271, 2);
        C0406e eVar11 = new C0406e("Model", 272, 2);
        C0406e eVar12 = eVar9;
        C0406e eVar13 = new C0406e("StripOffsets", 273, 3, 4);
        C0406e eVar14 = new C0406e("ThumbnailOrientation", 274, 3);
        C0406e eVar15 = new C0406e("SamplesPerPixel", 277, 3);
        C0406e eVar16 = new C0406e("RowsPerStrip", 278, 3, 4);
        C0406e eVar17 = new C0406e("StripByteCounts", 279, 3, 4);
        C0406e eVar18 = new C0406e("XResolution", 282, 5);
        C0406e eVar19 = new C0406e("YResolution", 283, 5);
        C0406e eVar20 = eVar19;
        f5078X = new C0406e[][]{eVarArr, eVarArr2, eVarArr5, eVarArr4, new C0406e[]{eVar3, eVar2, eVar4, eVar5, eVar6, eVar7, eVar8, eVar12, eVar10, eVar11, eVar13, eVar14, eVar15, eVar16, eVar17, eVar18, eVar20, new C0406e("PlanarConfiguration", 284, 3), new C0406e("ResolutionUnit", 296, 3), new C0406e("TransferFunction", 301, 3), new C0406e("Software", 305, 2), new C0406e("DateTime", 306, 2), new C0406e("Artist", 315, 2), new C0406e("WhitePoint", 318, 5), new C0406e("PrimaryChromaticities", 319, 5), new C0406e("SubIFDPointer", 330, 4), new C0406e("JPEGInterchangeFormat", 513, 4), new C0406e("JPEGInterchangeFormatLength", 514, 4), new C0406e("YCbCrCoefficients", 529, 5), new C0406e("YCbCrSubSampling", 530, 3), new C0406e("YCbCrPositioning", 531, 3), new C0406e("ReferenceBlackWhite", 532, 5), new C0406e("Copyright", 33432, 2), new C0406e("ExifIFDPointer", 34665, 4), new C0406e("GPSInfoIFDPointer", 34853, 4), new C0406e("DNGVersion", 50706, 1), new C0406e("DefaultCropSize", 50720, 3, 4)}, eVarArr, new C0406e[]{new C0406e("ThumbnailImage", 256, 7), new C0406e("CameraSettingsIFDPointer", 8224, 4), new C0406e("ImageProcessingIFDPointer", 8256, 4)}, new C0406e[]{new C0406e("PreviewImageStart", 257, 4), new C0406e("PreviewImageLength", 258, 4)}, new C0406e[]{new C0406e("AspectFrame", 4371, 3)}, new C0406e[]{new C0406e("ColorSpace", 55, 3)}};
        Charset forName = Charset.forName("US-ASCII");
        f5084d0 = forName;
        f5085e0 = "Exif\u0000\u0000".getBytes(forName);
        f5086f0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        f5073S = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i2 = 0;
        while (true) {
            C0406e[][] eVarArr6 = f5078X;
            if (i2 < eVarArr6.length) {
                f5080Z[i2] = new HashMap();
                f5081a0[i2] = new HashMap();
                for (C0406e eVar21 : eVarArr6[i2]) {
                    f5080Z[i2].put(Integer.valueOf(eVar21.f5121a), eVar21);
                    f5081a0[i2].put(eVar21.f5122b, eVar21);
                }
                i2++;
            } else {
                HashMap hashMap = f5083c0;
                C0406e[] eVarArr7 = f5079Y;
                hashMap.put(Integer.valueOf(eVarArr7[0].f5121a), 5);
                hashMap.put(Integer.valueOf(eVarArr7[1].f5121a), 1);
                hashMap.put(Integer.valueOf(eVarArr7[2].f5121a), 2);
                hashMap.put(Integer.valueOf(eVarArr7[3].f5121a), 3);
                hashMap.put(Integer.valueOf(eVarArr7[4].f5121a), 7);
                hashMap.put(Integer.valueOf(eVarArr7[5].f5121a), 8);
                Pattern.compile(".*[1-9].*");
                return;
            }
        }
    }

    public C0404c(File file) {
        C0406e[][] eVarArr = f5078X;
        this.f5101f = new HashMap[eVarArr.length];
        this.f5102g = new HashSet(eVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (file != null) {
            t(file.getAbsolutePath());
            return;
        }
        throw new NullPointerException("file cannot be null");
    }

    public static String b(double d3) {
        long j2 = (long) d3;
        double d4 = d3 - ((double) j2);
        long j3 = (long) (d4 * 60.0d);
        long round = Math.round((d4 - (((double) j3) / 60.0d)) * 3600.0d * 1.0E7d);
        return j2 + "/1," + j3 + "/1," + round + "/10000000";
    }

    public static void c(C0403b bVar, a aVar, byte[] bArr, byte[] bArr2) {
        String str;
        while (true) {
            byte[] bArr3 = new byte[4];
            if (bVar.read(bArr3) != 4) {
                StringBuilder sb = new StringBuilder("Encountered invalid length while copying WebP chunks up tochunk type ");
                Charset charset = f5084d0;
                sb.append(new String(bArr, charset));
                if (bArr2 == null) {
                    str = "";
                } else {
                    str = " or ".concat(new String(bArr2, charset));
                }
                sb.append(str);
                throw new IOException(sb.toString());
            }
            int readInt = bVar.readInt();
            aVar.write(bArr3);
            aVar.writeInt(readInt);
            if (readInt % 2 == 1) {
                readInt++;
            }
            H.f(bVar, aVar, readInt);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:67|68|69) */
    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        java.lang.Double.parseDouble(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x014a, code lost:
        return new android.util.Pair(12, -1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0150, code lost:
        return new android.util.Pair(2, -1);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x013c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.Pair r(java.lang.String r10) {
        /*
            java.lang.String r0 = ","
            boolean r1 = r10.contains(r0)
            r2 = 0
            r3 = 1
            r4 = 2
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r6 = -1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            if (r1 == 0) goto L_0x00a6
            java.lang.String[] r10 = r10.split(r0, r6)
            r0 = r10[r2]
            android.util.Pair r0 = r(r0)
            java.lang.Object r1 = r0.first
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            if (r1 != r4) goto L_0x0029
            return r0
        L_0x0029:
            int r1 = r10.length
            if (r3 >= r1) goto L_0x00a5
            r1 = r10[r3]
            android.util.Pair r1 = r(r1)
            java.lang.Object r2 = r1.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Object r4 = r0.first
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x004d
            java.lang.Object r2 = r1.second
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Object r4 = r0.first
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L_0x004b
            goto L_0x004d
        L_0x004b:
            r2 = -1
            goto L_0x0055
        L_0x004d:
            java.lang.Object r2 = r0.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
        L_0x0055:
            java.lang.Object r4 = r0.second
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            if (r4 == r6) goto L_0x0080
            java.lang.Object r4 = r1.first
            java.lang.Integer r4 = (java.lang.Integer) r4
            java.lang.Object r8 = r0.second
            boolean r4 = r4.equals(r8)
            if (r4 != 0) goto L_0x0077
            java.lang.Object r1 = r1.second
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r4 = r0.second
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x0080
        L_0x0077:
            java.lang.Object r1 = r0.second
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            goto L_0x0081
        L_0x0080:
            r1 = -1
        L_0x0081:
            if (r2 != r6) goto L_0x008b
            if (r1 != r6) goto L_0x008b
            android.util.Pair r10 = new android.util.Pair
            r10.<init>(r5, r7)
            return r10
        L_0x008b:
            if (r2 != r6) goto L_0x0097
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r1, r7)
            goto L_0x00a2
        L_0x0097:
            if (r1 != r6) goto L_0x00a2
            android.util.Pair r0 = new android.util.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r0.<init>(r1, r7)
        L_0x00a2:
            int r3 = r3 + 1
            goto L_0x0029
        L_0x00a5:
            return r0
        L_0x00a6:
            java.lang.String r0 = "/"
            boolean r1 = r10.contains(r0)
            r8 = 0
            if (r1 == 0) goto L_0x0105
            java.lang.String[] r10 = r10.split(r0, r6)
            int r0 = r10.length
            if (r0 != r4) goto L_0x00ff
            r0 = r10[r2]     // Catch:{ NumberFormatException -> 0x00ff }
            double r0 = java.lang.Double.parseDouble(r0)     // Catch:{ NumberFormatException -> 0x00ff }
            long r0 = (long) r0     // Catch:{ NumberFormatException -> 0x00ff }
            r10 = r10[r3]     // Catch:{ NumberFormatException -> 0x00ff }
            double r2 = java.lang.Double.parseDouble(r10)     // Catch:{ NumberFormatException -> 0x00ff }
            long r2 = (long) r2     // Catch:{ NumberFormatException -> 0x00ff }
            r10 = 10
            int r4 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r4 < 0) goto L_0x00f5
            int r4 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r4 >= 0) goto L_0x00d0
            goto L_0x00f5
        L_0x00d0:
            r4 = 5
            r8 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r6 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r6 > 0) goto L_0x00eb
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 <= 0) goto L_0x00dd
            goto L_0x00eb
        L_0x00dd:
            android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x00ff }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ NumberFormatException -> 0x00ff }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch:{ NumberFormatException -> 0x00ff }
            r0.<init>(r10, r1)     // Catch:{ NumberFormatException -> 0x00ff }
            return r0
        L_0x00eb:
            android.util.Pair r10 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x00ff }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch:{ NumberFormatException -> 0x00ff }
            r10.<init>(r0, r7)     // Catch:{ NumberFormatException -> 0x00ff }
            return r10
        L_0x00f5:
            android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x00ff }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ NumberFormatException -> 0x00ff }
            r0.<init>(r10, r7)     // Catch:{ NumberFormatException -> 0x00ff }
            return r0
        L_0x00ff:
            android.util.Pair r10 = new android.util.Pair
            r10.<init>(r5, r7)
            return r10
        L_0x0105:
            long r0 = java.lang.Long.parseLong(r10)     // Catch:{ NumberFormatException -> 0x013c }
            r2 = 4
            int r3 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x0124
            r8 = 65535(0xffff, double:3.23786E-319)
            int r4 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r4 > 0) goto L_0x0124
            android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x013c }
            r1 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ NumberFormatException -> 0x013c }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ NumberFormatException -> 0x013c }
            r0.<init>(r1, r2)     // Catch:{ NumberFormatException -> 0x013c }
            return r0
        L_0x0124:
            if (r3 >= 0) goto L_0x0132
            android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x013c }
            r1 = 9
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ NumberFormatException -> 0x013c }
            r0.<init>(r1, r7)     // Catch:{ NumberFormatException -> 0x013c }
            return r0
        L_0x0132:
            android.util.Pair r0 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x013c }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)     // Catch:{ NumberFormatException -> 0x013c }
            r0.<init>(r1, r7)     // Catch:{ NumberFormatException -> 0x013c }
            return r0
        L_0x013c:
            java.lang.Double.parseDouble(r10)     // Catch:{ NumberFormatException -> 0x014b }
            android.util.Pair r10 = new android.util.Pair     // Catch:{ NumberFormatException -> 0x014b }
            r0 = 12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NumberFormatException -> 0x014b }
            r10.<init>(r0, r7)     // Catch:{ NumberFormatException -> 0x014b }
            return r10
        L_0x014b:
            android.util.Pair r10 = new android.util.Pair
            r10.<init>(r5, r7)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C0404c.r(java.lang.String):android.util.Pair");
    }

    public static boolean u(FileDescriptor fileDescriptor) {
        try {
            C0409h.c(fileDescriptor, 0, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f5090u) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    public static ByteOrder z(C0403b bVar) {
        short readShort = bVar.readShort();
        boolean z2 = f5090u;
        if (readShort == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        } else if (readShort == 19789) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        } else {
            throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
        }
    }

    public final void A(byte[] bArr, int i2) {
        C0408g gVar = new C0408g(bArr);
        x(gVar);
        B(gVar, i2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:105:0x0252  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0269  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x026e  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x02a7  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0163  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x016e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B(e0.C0408g r37, int r38) {
        /*
            r36 = this;
            r0 = r36
            r1 = r37
            r2 = r38
            int r9 = r1.f5054c
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.util.HashSet r10 = r0.f5102g
            r10.add(r9)
            short r9 = r1.readShort()
            java.lang.String r11 = "ExifInterface"
            boolean r12 = f5090u
            if (r12 == 0) goto L_0x002c
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "numberOfDirectoryEntry: "
            r13.<init>(r14)
            r13.append(r9)
            java.lang.String r13 = r13.toString()
            android.util.Log.d(r11, r13)
        L_0x002c:
            if (r9 > 0) goto L_0x0030
            goto L_0x03b0
        L_0x0030:
            r13 = 0
        L_0x0031:
            r16 = 0
            java.util.HashMap[] r7 = r0.f5101f
            if (r13 >= r9) goto L_0x033d
            r17 = 0
            int r14 = r1.readUnsignedShort()
            int r15 = r1.readUnsignedShort()
            r25 = 1
            int r8 = r1.readInt()
            r26 = 2
            int r4 = r1.f5054c
            r27 = 3
            long r3 = (long) r4
            r19 = 4
            long r3 = r3 + r19
            java.util.HashMap[] r21 = f5080Z
            r28 = 4
            r6 = r21[r2]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r14)
            java.lang.Object r5 = r6.get(r5)
            e0.e r5 = (e0.C0406e) r5
            if (r12 == 0) goto L_0x0097
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r21 = java.lang.Integer.valueOf(r14)
            r22 = r6
            if (r5 == 0) goto L_0x0073
            java.lang.String r6 = r5.f5122b
            goto L_0x0074
        L_0x0073:
            r6 = 0
        L_0x0074:
            java.lang.Integer r23 = java.lang.Integer.valueOf(r15)
            java.lang.Integer r24 = java.lang.Integer.valueOf(r8)
            r29 = r6
            r30 = r7
            r6 = 5
            java.lang.Object[] r7 = new java.lang.Object[r6]
            r7[r16] = r22
            r7[r25] = r21
            r7[r26] = r29
            r7[r27] = r23
            r7[r28] = r24
            java.lang.String r6 = "ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d"
            java.lang.String r6 = java.lang.String.format(r6, r7)
            android.util.Log.d(r11, r6)
            goto L_0x0099
        L_0x0097:
            r30 = r7
        L_0x0099:
            if (r5 != 0) goto L_0x00b2
            if (r12 == 0) goto L_0x00ae
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Skip the tag entry since tag number is not defined: "
            r6.<init>(r7)
            r6.append(r14)
            java.lang.String r6 = r6.toString()
            android.util.Log.d(r11, r6)
        L_0x00ae:
            r31 = r9
            goto L_0x015e
        L_0x00b2:
            if (r15 <= 0) goto L_0x00b9
            int[] r6 = f5075U
            int r7 = r6.length
            if (r15 < r7) goto L_0x00bd
        L_0x00b9:
            r31 = r9
            goto L_0x014b
        L_0x00bd:
            int r7 = r5.f5123c
            r23 = r6
            r6 = 7
            if (r7 == r6) goto L_0x00cd
            if (r15 != r6) goto L_0x00c7
            goto L_0x00cd
        L_0x00c7:
            if (r7 == r15) goto L_0x00cd
            int r6 = r5.f5124d
            if (r6 != r15) goto L_0x00d0
        L_0x00cd:
            r31 = r9
            goto L_0x00de
        L_0x00d0:
            r31 = r9
            r9 = 4
            if (r7 == r9) goto L_0x00d7
            if (r6 != r9) goto L_0x00d9
        L_0x00d7:
            r9 = 3
            goto L_0x00dc
        L_0x00d9:
            r9 = 9
            goto L_0x00e0
        L_0x00dc:
            if (r15 != r9) goto L_0x00d9
        L_0x00de:
            r6 = 7
            goto L_0x0116
        L_0x00e0:
            if (r7 == r9) goto L_0x00e4
            if (r6 != r9) goto L_0x00e9
        L_0x00e4:
            r9 = 8
            if (r15 != r9) goto L_0x00e9
            goto L_0x00de
        L_0x00e9:
            r9 = 12
            if (r7 == r9) goto L_0x00ef
            if (r6 != r9) goto L_0x00f4
        L_0x00ef:
            r6 = 11
            if (r15 != r6) goto L_0x00f4
            goto L_0x00de
        L_0x00f4:
            if (r12 == 0) goto L_0x015e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Skip the tag entry since data format ("
            r6.<init>(r7)
            java.lang.String[] r7 = f5074T
            r7 = r7[r15]
            r6.append(r7)
            java.lang.String r7 = ") is unexpected for tag: "
            r6.append(r7)
            java.lang.String r7 = r5.f5122b
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            android.util.Log.d(r11, r6)
            goto L_0x015e
        L_0x0116:
            if (r15 != r6) goto L_0x0119
            r15 = r7
        L_0x0119:
            long r6 = (long) r8
            r9 = r23[r15]
            r23 = r6
            long r6 = (long) r9
            long r6 = r6 * r23
            int r9 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r9 < 0) goto L_0x012f
            r23 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r9 = (r6 > r23 ? 1 : (r6 == r23 ? 0 : -1))
            if (r9 <= 0) goto L_0x012d
            goto L_0x012f
        L_0x012d:
            r9 = 1
            goto L_0x0161
        L_0x012f:
            if (r12 == 0) goto L_0x0145
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r23 = r6
            java.lang.String r6 = "Skip the tag entry since the number of components is invalid: "
            r9.<init>(r6)
            r9.append(r8)
            java.lang.String r6 = r9.toString()
            android.util.Log.d(r11, r6)
            goto L_0x0147
        L_0x0145:
            r23 = r6
        L_0x0147:
            r6 = r23
        L_0x0149:
            r9 = 0
            goto L_0x0161
        L_0x014b:
            if (r12 == 0) goto L_0x015e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Skip the tag entry since data format is invalid: "
            r6.<init>(r7)
            r6.append(r15)
            java.lang.String r6 = r6.toString()
            android.util.Log.d(r11, r6)
        L_0x015e:
            r6 = r17
            goto L_0x0149
        L_0x0161:
            if (r9 != 0) goto L_0x016e
            r1.seek(r3)
            r32 = r12
            r33 = r13
            r6 = 3
            r12 = 2
            goto L_0x0332
        L_0x016e:
            java.lang.String r9 = "Compression"
            int r23 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
            if (r23 <= 0) goto L_0x01ee
            r32 = r12
            int r12 = r1.readInt()
            r33 = r13
            if (r32 == 0) goto L_0x0192
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r19 = r14
            java.lang.String r14 = "seek to data offset: "
            r13.<init>(r14)
            r13.append(r12)
            java.lang.String r13 = r13.toString()
            android.util.Log.d(r11, r13)
            goto L_0x0194
        L_0x0192:
            r19 = r14
        L_0x0194:
            int r13 = r0.f5099d
            r14 = 7
            if (r13 != r14) goto L_0x01a5
            java.lang.String r13 = r5.f5122b
            java.lang.String r14 = "MakerNote"
            boolean r13 = r14.equals(r13)
            if (r13 == 0) goto L_0x01a8
            r0.f5111q = r12
        L_0x01a5:
            r34 = r3
            goto L_0x01e9
        L_0x01a8:
            r13 = 6
            if (r2 != r13) goto L_0x01a5
            java.lang.String r14 = r5.f5122b
            java.lang.String r13 = "ThumbnailImage"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L_0x01a5
            r0.f5112r = r12
            r0.f5113s = r8
            java.nio.ByteOrder r13 = r0.h
            r14 = 6
            e0.d r13 = e0.C0405d.e(r14, r13)
            int r14 = r0.f5112r
            r34 = r3
            long r2 = (long) r14
            java.nio.ByteOrder r4 = r0.h
            e0.d r2 = e0.C0405d.b(r2, r4)
            int r3 = r0.f5113s
            long r3 = (long) r3
            java.nio.ByteOrder r14 = r0.h
            e0.d r3 = e0.C0405d.b(r3, r14)
            r28 = 4
            r4 = r30[r28]
            r4.put(r9, r13)
            r4 = r30[r28]
            java.lang.String r13 = "JPEGInterchangeFormat"
            r4.put(r13, r2)
            r2 = r30[r28]
            java.lang.String r4 = "JPEGInterchangeFormatLength"
            r2.put(r4, r3)
        L_0x01e9:
            long r2 = (long) r12
            r1.seek(r2)
            goto L_0x01f6
        L_0x01ee:
            r34 = r3
            r32 = r12
            r33 = r13
            r19 = r14
        L_0x01f6:
            java.util.HashMap r2 = f5083c0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r19)
            java.lang.Object r2 = r2.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r32 == 0) goto L_0x021d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "nextIfdType: "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r4 = " byteCount: "
            r3.append(r4)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            android.util.Log.d(r11, r3)
        L_0x021d:
            if (r2 == 0) goto L_0x02c1
            r3 = 3
            if (r15 == r3) goto L_0x024b
            r9 = 4
            if (r15 == r9) goto L_0x023f
            r9 = 8
            if (r15 == r9) goto L_0x023a
            r9 = 9
            if (r15 == r9) goto L_0x0234
            r3 = 13
            if (r15 == r3) goto L_0x0234
            r3 = -1
            goto L_0x0250
        L_0x0234:
            int r3 = r1.readInt()
        L_0x0238:
            long r3 = (long) r3
            goto L_0x0250
        L_0x023a:
            short r3 = r1.readShort()
            goto L_0x0238
        L_0x023f:
            int r3 = r1.readInt()
            long r3 = (long) r3
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r6
            goto L_0x0250
        L_0x024b:
            int r3 = r1.readUnsignedShort()
            goto L_0x0238
        L_0x0250:
            if (r32 == 0) goto L_0x0269
            java.lang.Long r6 = java.lang.Long.valueOf(r3)
            java.lang.String r5 = r5.f5122b
            r12 = 2
            java.lang.Object[] r7 = new java.lang.Object[r12]
            r7[r16] = r6
            r7[r25] = r5
            java.lang.String r5 = "Offset: %d, tagName: %s"
            java.lang.String r5 = java.lang.String.format(r5, r7)
            android.util.Log.d(r11, r5)
            goto L_0x026a
        L_0x0269:
            r12 = 2
        L_0x026a:
            int r5 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r5 <= 0) goto L_0x02a7
            int r5 = (int) r3
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r5 = r10.contains(r5)
            if (r5 != 0) goto L_0x0286
            r1.seek(r3)
            int r2 = r2.intValue()
            r0.B(r1, r2)
        L_0x0283:
            r3 = r34
            goto L_0x02bb
        L_0x0286:
            if (r32 == 0) goto L_0x0283
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Skip jump into the IFD since it has already been read: IfdType "
            r5.<init>(r6)
            r5.append(r2)
            java.lang.String r2 = " (at "
            r5.append(r2)
            r5.append(r3)
            java.lang.String r2 = ")"
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            android.util.Log.d(r11, r2)
            goto L_0x0283
        L_0x02a7:
            if (r32 == 0) goto L_0x0283
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "Skip jump into the IFD since its offset is invalid: "
            r2.<init>(r5)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.d(r11, r2)
            goto L_0x0283
        L_0x02bb:
            r1.seek(r3)
            r6 = 3
            goto L_0x0332
        L_0x02c1:
            r3 = r34
            r12 = 2
            int r2 = r1.f5054c
            int r13 = r0.f5110p
            int r2 = r2 + r13
            int r7 = (int) r6
            byte[] r6 = new byte[r7]
            r1.readFully(r6)
            e0.d r19 = new e0.d
            long r13 = (long) r2
            r22 = r6
            r24 = r8
            r20 = r13
            r23 = r15
            r19.<init>(r20, r22, r23, r24)
            r2 = r19
            r6 = r30[r38]
            java.lang.String r7 = r5.f5122b
            r6.put(r7, r2)
            java.lang.String r5 = r5.f5122b
            java.lang.String r6 = "DNGVersion"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L_0x02f4
            r6 = 3
            r0.f5099d = r6
            goto L_0x02f5
        L_0x02f4:
            r6 = 3
        L_0x02f5:
            java.lang.String r7 = "Make"
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L_0x0305
            java.lang.String r7 = "Model"
            boolean r7 = r7.equals(r5)
            if (r7 == 0) goto L_0x0313
        L_0x0305:
            java.nio.ByteOrder r7 = r0.h
            java.lang.String r7 = r2.i(r7)
            java.lang.String r8 = "PENTAX"
            boolean r7 = r7.contains(r8)
            if (r7 != 0) goto L_0x0324
        L_0x0313:
            boolean r5 = r9.equals(r5)
            if (r5 == 0) goto L_0x0328
            java.nio.ByteOrder r5 = r0.h
            int r2 = r2.h(r5)
            r5 = 65535(0xffff, float:9.1834E-41)
            if (r2 != r5) goto L_0x0328
        L_0x0324:
            r9 = 8
            r0.f5099d = r9
        L_0x0328:
            int r2 = r1.f5054c
            long r7 = (long) r2
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x0332
            r1.seek(r3)
        L_0x0332:
            int r13 = r33 + 1
            short r13 = (short) r13
            r2 = r38
            r9 = r31
            r12 = r32
            goto L_0x0031
        L_0x033d:
            r30 = r7
            r32 = r12
            r17 = 0
            r25 = 1
            int r2 = r1.readInt()
            if (r32 == 0) goto L_0x035d
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4 = 1
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r16] = r3
            java.lang.String r3 = "nextIfdOffset: %d"
            java.lang.String r3 = java.lang.String.format(r3, r4)
            android.util.Log.d(r11, r3)
        L_0x035d:
            long r3 = (long) r2
            int r5 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r5 <= 0) goto L_0x039d
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            boolean r5 = r10.contains(r5)
            if (r5 != 0) goto L_0x0389
            r1.seek(r3)
            r9 = 4
            r2 = r30[r9]
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x037c
            r0.B(r1, r9)
            return
        L_0x037c:
            r6 = 5
            r2 = r30[r6]
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x03b0
            r0.B(r1, r6)
            return
        L_0x0389:
            if (r32 == 0) goto L_0x03b0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Stop reading file since re-reading an IFD may cause an infinite loop: "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r11, r1)
            return
        L_0x039d:
            if (r32 == 0) goto L_0x03b0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Stop reading file since a wrong offset may cause an infinite loop: "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r11, r1)
        L_0x03b0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C0404c.B(e0.g, int):void");
    }

    public final void C(String str) {
        for (int i2 = 0; i2 < f5078X.length; i2++) {
            this.f5101f[i2].remove(str);
        }
    }

    public final void D(int i2, String str, String str2) {
        HashMap[] hashMapArr = this.f5101f;
        if (!hashMapArr[i2].isEmpty() && hashMapArr[i2].get(str) != null) {
            HashMap hashMap = hashMapArr[i2];
            hashMap.put(str2, hashMap.get(str));
            hashMapArr[i2].remove(str);
        }
    }

    public final void E(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) {
        C0405d dVar;
        if (f5090u) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        C0403b bVar = new C0403b((InputStream) bufferedInputStream);
        a aVar = new a(bufferedOutputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() == -1) {
            aVar.writeByte(-1);
            if (bVar.readByte() == -40) {
                aVar.writeByte(-40);
                String d3 = d("Xmp");
                HashMap[] hashMapArr = this.f5101f;
                if (d3 == null || !this.f5114t) {
                    dVar = null;
                } else {
                    dVar = (C0405d) hashMapArr[0].remove("Xmp");
                }
                aVar.writeByte(-1);
                aVar.writeByte(-31);
                L(aVar);
                if (dVar != null) {
                    hashMapArr[0].put("Xmp", dVar);
                }
                byte[] bArr = new byte[4096];
                while (bVar.readByte() == -1) {
                    byte readByte = bVar.readByte();
                    if (readByte == -39 || readByte == -38) {
                        aVar.writeByte(-1);
                        aVar.writeByte(readByte);
                        H.g(bVar, aVar);
                        return;
                    } else if (readByte != -31) {
                        aVar.writeByte(-1);
                        aVar.writeByte(readByte);
                        int readUnsignedShort = bVar.readUnsignedShort();
                        aVar.writeUnsignedShort(readUnsignedShort);
                        int i2 = readUnsignedShort - 2;
                        if (i2 >= 0) {
                            while (i2 > 0) {
                                int read = bVar.read(bArr, 0, Math.min(i2, 4096));
                                if (read < 0) {
                                    break;
                                }
                                aVar.write(bArr, 0, read);
                                i2 -= read;
                            }
                        } else {
                            throw new IOException("Invalid length");
                        }
                    } else {
                        int readUnsignedShort2 = bVar.readUnsignedShort();
                        int i3 = readUnsignedShort2 - 2;
                        if (i3 >= 0) {
                            byte[] bArr2 = new byte[6];
                            if (i3 >= 6) {
                                if (bVar.read(bArr2) != 6) {
                                    throw new IOException("Invalid exif");
                                } else if (Arrays.equals(bArr2, f5085e0)) {
                                    bVar.skipFully(readUnsignedShort2 - 8);
                                }
                            }
                            aVar.writeByte(-1);
                            aVar.writeByte(readByte);
                            aVar.writeUnsignedShort(readUnsignedShort2);
                            if (i3 >= 6) {
                                i3 = readUnsignedShort2 - 8;
                                aVar.write(bArr2);
                            }
                            while (i3 > 0) {
                                int read2 = bVar.read(bArr, 0, Math.min(i3, 4096));
                                if (read2 < 0) {
                                    break;
                                }
                                aVar.write(bArr, 0, read2);
                                i3 -= read2;
                            }
                        } else {
                            throw new IOException("Invalid length");
                        }
                    }
                }
                throw new IOException("Invalid marker");
            }
            throw new IOException("Invalid marker");
        }
        throw new IOException("Invalid marker");
    }

    public final void F(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) {
        if (f5090u) {
            Log.d("ExifInterface", "savePngAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        C0403b bVar = new C0403b((InputStream) bufferedInputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        a aVar = new a(bufferedOutputStream, byteOrder);
        byte[] bArr = f5061F;
        H.f(bVar, aVar, bArr.length);
        int i2 = this.f5110p;
        if (i2 == 0) {
            int readInt = bVar.readInt();
            aVar.writeInt(readInt);
            H.f(bVar, aVar, readInt + 8);
        } else {
            H.f(bVar, aVar, (i2 - bArr.length) - 8);
            bVar.skipFully(bVar.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                a aVar2 = new a(byteArrayOutputStream2, byteOrder);
                L(aVar2);
                byte[] byteArray = ((ByteArrayOutputStream) aVar2.f5115a).toByteArray();
                aVar.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                aVar.writeInt((int) crc32.getValue());
                H.d(byteArrayOutputStream2);
                H.g(bVar, aVar);
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                H.d(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            H.d(byteArrayOutputStream);
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00fa, code lost:
        if (java.util.Arrays.equals(r2, r15) != false) goto L_0x00fc;
     */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01f6 A[SYNTHETIC, Splitter:B:101:0x01f6] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x019a A[SYNTHETIC, Splitter:B:86:0x019a] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01a4  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01e4 A[SYNTHETIC, Splitter:B:95:0x01e4] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void G(java.io.BufferedInputStream r23, java.io.BufferedOutputStream r24) {
        /*
            r22 = this;
            r1 = r22
            r0 = r23
            r2 = r24
            boolean r3 = f5090u
            if (r3 == 0) goto L_0x002a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "saveWebpAttributes starting with (inputStream: "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r4 = ", outputStream: "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r4 = ")"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "ExifInterface"
            android.util.Log.d(r4, r3)
        L_0x002a:
            e0.b r3 = new e0.b
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN
            r3.<init>(r0, r4)
            e0.c$a r5 = new e0.c$a
            r5.<init>(r2, r4)
            byte[] r2 = f5065J
            int r6 = r2.length
            Y1.H.f(r3, r5, r6)
            byte[] r6 = f5066K
            int r7 = r6.length
            r8 = 4
            int r7 = r7 + r8
            r3.skipFully(r7)
            r7 = 0
            java.io.ByteArrayOutputStream r9 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x0243 }
            r9.<init>()     // Catch:{ Exception -> 0x0243 }
            e0.c$a r10 = new e0.c$a     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            r10.<init>(r9, r4)     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            int r4 = r1.f5110p     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            r11 = 8
            if (r4 == 0) goto L_0x007f
            int r0 = r2.length     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            int r0 = r0 + r8
            int r2 = r6.length     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            int r0 = r0 + r2
            int r4 = r4 - r0
            int r4 = r4 - r11
            Y1.H.f(r3, r10, r4)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r3.skipFully(r8)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            int r0 = r3.readInt()     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            int r2 = r0 % 2
            if (r2 == 0) goto L_0x006b
            int r0 = r0 + 1
        L_0x006b:
            r3.skipFully(r0)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r1.L(r10)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
        L_0x0071:
            r17 = r5
            r16 = r9
            goto L_0x020a
        L_0x0077:
            r0 = move-exception
            r7 = r9
            goto L_0x024c
        L_0x007b:
            r0 = move-exception
            r7 = r9
            goto L_0x0244
        L_0x007f:
            byte[] r2 = new byte[r8]     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            int r4 = r3.read(r2)     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            if (r4 != r8) goto L_0x0238
            byte[] r4 = N     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            boolean r12 = java.util.Arrays.equals(r2, r4)     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            r13 = 1
            byte[] r14 = f5070P
            byte[] r15 = f5069O
            r16 = 0
            if (r12 == 0) goto L_0x00f0
            int r2 = r3.readInt()     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            int r12 = r2 % 2
            if (r12 != r13) goto L_0x00a1
            int r12 = r2 + 1
            goto L_0x00a2
        L_0x00a1:
            r12 = r2
        L_0x00a2:
            byte[] r12 = new byte[r12]     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r3.read(r12)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            byte r17 = r12[r16]     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r11 = r17 | 8
            byte r11 = (byte) r11     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r12[r16] = r11     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            int r11 = r11 >> r13
            r11 = r11 & r13
            if (r11 != r13) goto L_0x00b4
            r16 = 1
        L_0x00b4:
            r10.write(r4)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r10.writeInt(r2)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r10.write(r12)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            if (r16 == 0) goto L_0x00e9
            byte[] r2 = f5071Q     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            c(r3, r10, r2, r7)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
        L_0x00c4:
            byte[] r2 = new byte[r8]     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r0.read(r2)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            byte[] r4 = f5072R     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            boolean r4 = java.util.Arrays.equals(r2, r4)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            if (r4 != 0) goto L_0x00d5
            r1.L(r10)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            goto L_0x0071
        L_0x00d5:
            int r4 = r3.readInt()     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r10.write(r2)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r10.writeInt(r4)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            int r2 = r4 % 2
            if (r2 != r13) goto L_0x00e5
            int r4 = r4 + 1
        L_0x00e5:
            Y1.H.f(r3, r10, r4)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            goto L_0x00c4
        L_0x00e9:
            c(r3, r10, r14, r15)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r1.L(r10)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            goto L_0x0071
        L_0x00f0:
            boolean r0 = java.util.Arrays.equals(r2, r14)     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            if (r0 != 0) goto L_0x00fc
            boolean r0 = java.util.Arrays.equals(r2, r15)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            if (r0 == 0) goto L_0x0071
        L_0x00fc:
            int r0 = r3.readInt()     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            int r7 = r0 % 2
            if (r7 != r13) goto L_0x0107
            int r7 = r0 + 1
            goto L_0x0108
        L_0x0107:
            r7 = r0
        L_0x0108:
            r12 = 3
            r24 = 4
            byte[] r8 = new byte[r12]     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            boolean r17 = java.util.Arrays.equals(r2, r14)     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            r18 = 8
            r19 = 1
            byte[] r13 = f5068M
            if (r17 == 0) goto L_0x014c
            r3.read(r8)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            byte[] r11 = new byte[r12]     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r17 = r7
            int r7 = r3.read(r11)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            if (r7 != r12) goto L_0x0144
            boolean r7 = java.util.Arrays.equals(r13, r11)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            if (r7 == 0) goto L_0x0144
            int r7 = r3.readInt()     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            int r11 = r7 << 18
            int r11 = r11 >> 18
            int r12 = r7 << 2
            int r12 = r12 >> 18
            int r17 = r17 + -10
            r19 = r12
            r12 = r11
            r11 = r17
            r17 = r19
        L_0x0141:
            r19 = 0
            goto L_0x018e
        L_0x0144:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            java.lang.String r2 = "Encountered error while checking VP8 signature"
            r0.<init>(r2)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            throw r0     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
        L_0x014c:
            r17 = r7
            boolean r7 = java.util.Arrays.equals(r2, r15)     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            if (r7 == 0) goto L_0x0187
            byte r7 = r3.readByte()     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r11 = 47
            if (r7 != r11) goto L_0x017f
            int r7 = r3.readInt()     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r11 = r7 & 16383(0x3fff, float:2.2957E-41)
            int r11 = r11 + 1
            r12 = 268419072(0xfffc000, float:2.5218897E-29)
            r12 = r12 & r7
            int r12 = r12 >>> 14
            int r12 = r12 + 1
            r20 = 268435456(0x10000000, float:2.5243549E-29)
            r20 = r7 & r20
            if (r20 == 0) goto L_0x0173
            goto L_0x0175
        L_0x0173:
            r19 = 0
        L_0x0175:
            int r17 = r17 + -5
            r21 = r12
            r12 = r11
            r11 = r17
            r17 = r21
            goto L_0x018e
        L_0x017f:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            java.lang.String r2 = "Encountered error while checking VP8L signature"
            r0.<init>(r2)     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            throw r0     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
        L_0x0187:
            r11 = r17
            r7 = 0
            r12 = 0
            r17 = 0
            goto L_0x0141
        L_0x018e:
            r10.write(r4)     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            r4 = 10
            r10.writeInt(r4)     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            byte[] r4 = new byte[r4]     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            if (r19 == 0) goto L_0x01a4
            byte r19 = r4[r16]     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r20 = r12
            r12 = r19 | 16
            byte r12 = (byte) r12     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            r4[r16] = r12     // Catch:{ Exception -> 0x007b, all -> 0x0077 }
            goto L_0x01a6
        L_0x01a4:
            r20 = r12
        L_0x01a6:
            byte r12 = r4[r16]     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            r12 = r12 | 8
            byte r12 = (byte) r12     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            r4[r16] = r12     // Catch:{ Exception -> 0x0235, all -> 0x0232 }
            int r12 = r20 + -1
            r16 = r9
            int r9 = r17 + -1
            r17 = r5
            byte r5 = (byte) r12
            r4[r24] = r5     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            int r5 = r12 >> 8
            byte r5 = (byte) r5     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            r19 = 5
            r4[r19] = r5     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            int r5 = r12 >> 16
            byte r5 = (byte) r5     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            r12 = 6
            r4[r12] = r5     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            r5 = 7
            byte r12 = (byte) r9     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            r4[r5] = r12     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            int r5 = r9 >> 8
            byte r5 = (byte) r5     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            r4[r18] = r5     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            int r5 = r9 >> 16
            byte r5 = (byte) r5     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            r9 = 9
            r4[r9] = r5     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            r10.write(r4)     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            r10.write(r2)     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            r10.writeInt(r0)     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            boolean r0 = java.util.Arrays.equals(r2, r14)     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            if (r0 == 0) goto L_0x01f6
            r10.write(r8)     // Catch:{ Exception -> 0x01f2, all -> 0x01ee }
            r10.write(r13)     // Catch:{ Exception -> 0x01f2, all -> 0x01ee }
            r10.writeInt(r7)     // Catch:{ Exception -> 0x01f2, all -> 0x01ee }
            goto L_0x0204
        L_0x01ee:
            r0 = move-exception
            r7 = r16
            goto L_0x024c
        L_0x01f2:
            r0 = move-exception
            r7 = r16
            goto L_0x0244
        L_0x01f6:
            boolean r0 = java.util.Arrays.equals(r2, r15)     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            if (r0 == 0) goto L_0x0204
            r0 = 47
            r10.write(r0)     // Catch:{ Exception -> 0x01f2, all -> 0x01ee }
            r10.writeInt(r7)     // Catch:{ Exception -> 0x01f2, all -> 0x01ee }
        L_0x0204:
            Y1.H.f(r3, r10, r11)     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            r1.L(r10)     // Catch:{ Exception -> 0x022e, all -> 0x022a }
        L_0x020a:
            Y1.H.g(r3, r10)     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            int r0 = r16.size()     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            int r2 = r6.length     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            int r0 = r0 + r2
            r2 = r17
            r2.writeInt(r0)     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            r2.write(r6)     // Catch:{ Exception -> 0x022e, all -> 0x022a }
            r3 = r16
            r3.writeTo(r2)     // Catch:{ Exception -> 0x0227, all -> 0x0224 }
            Y1.H.d(r3)
            return
        L_0x0224:
            r0 = move-exception
        L_0x0225:
            r7 = r3
            goto L_0x024c
        L_0x0227:
            r0 = move-exception
        L_0x0228:
            r7 = r3
            goto L_0x0244
        L_0x022a:
            r0 = move-exception
            r3 = r16
            goto L_0x0225
        L_0x022e:
            r0 = move-exception
            r3 = r16
            goto L_0x0228
        L_0x0232:
            r0 = move-exception
            r3 = r9
            goto L_0x0225
        L_0x0235:
            r0 = move-exception
            r3 = r9
            goto L_0x0228
        L_0x0238:
            r3 = r9
            java.io.IOException r0 = new java.io.IOException     // Catch:{ Exception -> 0x0227, all -> 0x0224 }
            java.lang.String r2 = "Encountered invalid length while parsing WebP chunk type"
            r0.<init>(r2)     // Catch:{ Exception -> 0x0227, all -> 0x0224 }
            throw r0     // Catch:{ Exception -> 0x0227, all -> 0x0224 }
        L_0x0241:
            r0 = move-exception
            goto L_0x024c
        L_0x0243:
            r0 = move-exception
        L_0x0244:
            java.io.IOException r2 = new java.io.IOException     // Catch:{ all -> 0x0241 }
            java.lang.String r3 = "Failed to save WebP file"
            r2.<init>(r3, r0)     // Catch:{ all -> 0x0241 }
            throw r2     // Catch:{ all -> 0x0241 }
        L_0x024c:
            Y1.H.d(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C0404c.G(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    public final void H(C0403b bVar) {
        C0405d dVar;
        int h2;
        C0403b bVar2 = bVar;
        HashMap hashMap = this.f5101f[4];
        C0405d dVar2 = (C0405d) hashMap.get("Compression");
        if (dVar2 != null) {
            int h3 = dVar2.h(this.h);
            this.f5109o = h3;
            int i2 = 1;
            if (h3 != 1) {
                if (h3 == 6) {
                    s(bVar2, hashMap);
                    return;
                } else if (h3 != 7) {
                    return;
                }
            }
            C0405d dVar3 = (C0405d) hashMap.get("BitsPerSample");
            if (dVar3 != null) {
                int[] iArr = (int[]) dVar3.j(this.h);
                int[] iArr2 = f5093x;
                if (Arrays.equals(iArr2, iArr) || (this.f5099d == 3 && (dVar = (C0405d) hashMap.get("PhotometricInterpretation")) != null && (((h2 = dVar.h(this.h)) == 1 && Arrays.equals(iArr, f5094y)) || (h2 == 6 && Arrays.equals(iArr, iArr2))))) {
                    C0405d dVar4 = (C0405d) hashMap.get("StripOffsets");
                    C0405d dVar5 = (C0405d) hashMap.get("StripByteCounts");
                    if (dVar4 != null && dVar5 != null) {
                        long[] e2 = H.e(dVar4.j(this.h));
                        long[] e3 = H.e(dVar5.j(this.h));
                        if (e2 == null || e2.length == 0) {
                            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                            return;
                        } else if (e3 == null || e3.length == 0) {
                            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                            return;
                        } else if (e2.length != e3.length) {
                            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                            return;
                        } else {
                            long j2 = 0;
                            for (long j3 : e3) {
                                j2 += j3;
                            }
                            int i3 = (int) j2;
                            byte[] bArr = new byte[i3];
                            this.f5105k = true;
                            this.f5104j = true;
                            this.f5103i = true;
                            int i4 = 0;
                            int i5 = 0;
                            int i6 = 0;
                            while (i4 < e2.length) {
                                int i7 = (int) e2[i4];
                                int i8 = (int) e3[i4];
                                if (i4 < e2.length - i2 && ((long) (i7 + i8)) != e2[i4 + 1]) {
                                    this.f5105k = false;
                                }
                                int i9 = i7 - i5;
                                if (i9 < 0) {
                                    Log.d("ExifInterface", "Invalid strip offset value");
                                    return;
                                }
                                long j4 = (long) i9;
                                if (bVar2.skip(j4) != j4) {
                                    Log.d("ExifInterface", "Failed to skip " + i9 + " bytes.");
                                    return;
                                }
                                int i10 = i5 + i9;
                                byte[] bArr2 = new byte[i8];
                                if (bVar2.read(bArr2) != i8) {
                                    Log.d("ExifInterface", "Failed to read " + i8 + " bytes.");
                                    return;
                                }
                                i5 = i10 + i8;
                                System.arraycopy(bArr2, 0, bArr, i6, i8);
                                i6 += i8;
                                i4++;
                                i2 = 1;
                            }
                            this.f5108n = bArr;
                            if (this.f5105k) {
                                this.f5106l = (int) e2[0];
                                this.f5107m = i3;
                                return;
                            }
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
            if (f5090u) {
                Log.d("ExifInterface", "Unsupported data type value");
                return;
            }
            return;
        }
        this.f5109o = 6;
        s(bVar2, hashMap);
    }

    public final void I(int i2, int i3) {
        HashMap[] hashMapArr = this.f5101f;
        boolean isEmpty = hashMapArr[i2].isEmpty();
        boolean z2 = f5090u;
        if (!isEmpty && !hashMapArr[i3].isEmpty()) {
            C0405d dVar = (C0405d) hashMapArr[i2].get("ImageLength");
            C0405d dVar2 = (C0405d) hashMapArr[i2].get("ImageWidth");
            C0405d dVar3 = (C0405d) hashMapArr[i3].get("ImageLength");
            C0405d dVar4 = (C0405d) hashMapArr[i3].get("ImageWidth");
            if (dVar == null || dVar2 == null) {
                if (z2) {
                    Log.d("ExifInterface", "First image does not contain valid size information");
                }
            } else if (dVar3 != null && dVar4 != null) {
                int h2 = dVar.h(this.h);
                int h3 = dVar2.h(this.h);
                int h4 = dVar3.h(this.h);
                int h5 = dVar4.h(this.h);
                if (h2 < h4 && h3 < h5) {
                    HashMap hashMap = hashMapArr[i2];
                    hashMapArr[i2] = hashMapArr[i3];
                    hashMapArr[i3] = hashMap;
                }
            } else if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
            }
        } else if (z2) {
            Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
        }
    }

    public final void J(C0408g gVar, int i2) {
        C0405d dVar;
        C0405d dVar2;
        HashMap[] hashMapArr = this.f5101f;
        C0405d dVar3 = (C0405d) hashMapArr[i2].get("DefaultCropSize");
        C0405d dVar4 = (C0405d) hashMapArr[i2].get("SensorTopBorder");
        C0405d dVar5 = (C0405d) hashMapArr[i2].get("SensorLeftBorder");
        C0405d dVar6 = (C0405d) hashMapArr[i2].get("SensorBottomBorder");
        C0405d dVar7 = (C0405d) hashMapArr[i2].get("SensorRightBorder");
        if (dVar3 != null) {
            if (dVar3.f5117a == 5) {
                C0407f[] fVarArr = (C0407f[]) dVar3.j(this.h);
                if (fVarArr == null || fVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(fVarArr));
                    return;
                }
                C0407f fVar = fVarArr[0];
                C0407f[] fVarArr2 = {fVar};
                dVar2 = C0405d.d(fVarArr2, this.h);
                C0407f fVar2 = fVarArr[1];
                C0407f[] fVarArr3 = {fVar2};
                dVar = C0405d.d(fVarArr3, this.h);
            } else {
                int[] iArr = (int[]) dVar3.j(this.h);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                dVar2 = C0405d.e(iArr[0], this.h);
                dVar = C0405d.e(iArr[1], this.h);
            }
            hashMapArr[i2].put("ImageWidth", dVar2);
            hashMapArr[i2].put("ImageLength", dVar);
        } else if (dVar4 == null || dVar5 == null || dVar6 == null || dVar7 == null) {
            C0405d dVar8 = (C0405d) hashMapArr[i2].get("ImageLength");
            C0405d dVar9 = (C0405d) hashMapArr[i2].get("ImageWidth");
            if (dVar8 == null || dVar9 == null) {
                C0405d dVar10 = (C0405d) hashMapArr[i2].get("JPEGInterchangeFormat");
                C0405d dVar11 = (C0405d) hashMapArr[i2].get("JPEGInterchangeFormatLength");
                if (dVar10 != null && dVar11 != null) {
                    int h2 = dVar10.h(this.h);
                    int h3 = dVar10.h(this.h);
                    gVar.seek((long) h2);
                    byte[] bArr = new byte[h3];
                    gVar.read(bArr);
                    h(new C0403b(bArr), h2, i2);
                }
            }
        } else {
            int h4 = dVar4.h(this.h);
            int h5 = dVar6.h(this.h);
            int h6 = dVar7.h(this.h);
            int h7 = dVar5.h(this.h);
            if (h5 > h4 && h6 > h7) {
                C0405d e2 = C0405d.e(h5 - h4, this.h);
                C0405d e3 = C0405d.e(h6 - h7, this.h);
                hashMapArr[i2].put("ImageLength", e2);
                hashMapArr[i2].put("ImageWidth", e3);
            }
        }
    }

    public final void K() {
        I(0, 5);
        I(0, 4);
        I(5, 4);
        HashMap[] hashMapArr = this.f5101f;
        C0405d dVar = (C0405d) hashMapArr[1].get("PixelXDimension");
        C0405d dVar2 = (C0405d) hashMapArr[1].get("PixelYDimension");
        if (!(dVar == null || dVar2 == null)) {
            hashMapArr[0].put("ImageWidth", dVar);
            hashMapArr[0].put("ImageLength", dVar2);
        }
        if (hashMapArr[4].isEmpty() && v(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        if (!v(hashMapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        D(0, "ThumbnailOrientation", "Orientation");
        D(0, "ThumbnailImageLength", "ImageLength");
        D(0, "ThumbnailImageWidth", "ImageWidth");
        D(5, "ThumbnailOrientation", "Orientation");
        D(5, "ThumbnailImageLength", "ImageLength");
        D(5, "ThumbnailImageWidth", "ImageWidth");
        D(4, "Orientation", "ThumbnailOrientation");
        D(4, "ImageLength", "ThumbnailImageLength");
        D(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final void L(a aVar) {
        HashMap[] hashMapArr;
        int[] iArr;
        short s2;
        int i2;
        int i3;
        int i4;
        a aVar2 = aVar;
        C0406e[][] eVarArr = f5078X;
        int[] iArr2 = new int[eVarArr.length];
        int[] iArr3 = new int[eVarArr.length];
        C0406e[] eVarArr2 = f5079Y;
        for (C0406e eVar : eVarArr2) {
            C(eVar.f5122b);
        }
        if (this.f5103i) {
            if (this.f5104j) {
                C("StripOffsets");
                C("StripByteCounts");
            } else {
                C("JPEGInterchangeFormat");
                C("JPEGInterchangeFormatLength");
            }
        }
        int i5 = 0;
        while (true) {
            int length = eVarArr.length;
            hashMapArr = this.f5101f;
            if (i5 >= length) {
                break;
            }
            Object[] array = hashMapArr[i5].entrySet().toArray();
            int length2 = array.length;
            int i6 = 0;
            while (i6 < length2) {
                Map.Entry entry = (Map.Entry) array[i6];
                if (entry.getValue() == null) {
                    i4 = i6;
                    hashMapArr[i5].remove(entry.getKey());
                } else {
                    i4 = i6;
                }
                i6 = i4 + 1;
            }
            i5++;
        }
        if (!hashMapArr[1].isEmpty()) {
            hashMapArr[0].put(eVarArr2[1].f5122b, C0405d.b(0, this.h));
        }
        if (!hashMapArr[2].isEmpty()) {
            hashMapArr[0].put(eVarArr2[2].f5122b, C0405d.b(0, this.h));
        }
        if (!hashMapArr[3].isEmpty()) {
            hashMapArr[1].put(eVarArr2[3].f5122b, C0405d.b(0, this.h));
        }
        if (this.f5103i) {
            if (this.f5104j) {
                hashMapArr[4].put("StripOffsets", C0405d.e(0, this.h));
                hashMapArr[4].put("StripByteCounts", C0405d.e(this.f5107m, this.h));
            } else {
                hashMapArr[4].put("JPEGInterchangeFormat", C0405d.b(0, this.h));
                hashMapArr[4].put("JPEGInterchangeFormatLength", C0405d.b((long) this.f5107m, this.h));
            }
        }
        int i7 = 0;
        while (true) {
            int length3 = eVarArr.length;
            iArr = f5075U;
            if (i7 >= length3) {
                break;
            }
            int i8 = 0;
            for (Map.Entry value : hashMapArr[i7].entrySet()) {
                C0405d dVar = (C0405d) value.getValue();
                dVar.getClass();
                int i9 = iArr[dVar.f5117a] * dVar.f5118b;
                if (i9 > 4) {
                    i8 += i9;
                }
            }
            iArr3[i7] = iArr3[i7] + i8;
            i7++;
        }
        int i10 = 8;
        for (int i11 = 0; i11 < eVarArr.length; i11++) {
            if (!hashMapArr[i11].isEmpty()) {
                iArr2[i11] = i10;
                i10 += (hashMapArr[i11].size() * 12) + 6 + iArr3[i11];
            }
        }
        if (this.f5103i) {
            if (this.f5104j) {
                hashMapArr[4].put("StripOffsets", C0405d.e(i10, this.h));
            } else {
                hashMapArr[4].put("JPEGInterchangeFormat", C0405d.b((long) i10, this.h));
            }
            this.f5106l = i10;
            i10 += this.f5107m;
        }
        if (this.f5099d == 4) {
            i10 += 8;
        }
        if (f5090u) {
            for (int i12 = 0; i12 < eVarArr.length; i12++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", new Object[]{Integer.valueOf(i12), Integer.valueOf(iArr2[i12]), Integer.valueOf(hashMapArr[i12].size()), Integer.valueOf(iArr3[i12]), Integer.valueOf(i10)}));
            }
        }
        if (!hashMapArr[1].isEmpty()) {
            hashMapArr[0].put(eVarArr2[1].f5122b, C0405d.b((long) iArr2[1], this.h));
        }
        if (!hashMapArr[2].isEmpty()) {
            hashMapArr[0].put(eVarArr2[2].f5122b, C0405d.b((long) iArr2[2], this.h));
        }
        if (!hashMapArr[3].isEmpty()) {
            hashMapArr[1].put(eVarArr2[3].f5122b, C0405d.b((long) iArr2[3], this.h));
        }
        int i13 = this.f5099d;
        if (i13 == 4) {
            aVar2.writeUnsignedShort(i10);
            aVar2.write(f5085e0);
        } else if (i13 == 13) {
            aVar2.writeInt(i10);
            aVar2.write(f5062G);
        } else if (i13 == 14) {
            aVar2.write(f5067L);
            aVar2.writeInt(i10);
        }
        if (this.h == ByteOrder.BIG_ENDIAN) {
            s2 = 19789;
        } else {
            s2 = 18761;
        }
        aVar2.writeShort(s2);
        aVar2.setByteOrder(this.h);
        aVar2.writeUnsignedShort(42);
        aVar2.writeUnsignedInt(8);
        int i14 = 0;
        while (i14 < eVarArr.length) {
            if (!hashMapArr[i14].isEmpty()) {
                aVar2.writeUnsignedShort(hashMapArr[i14].size());
                int size = (hashMapArr[i14].size() * 12) + iArr2[i14] + 2 + 4;
                for (Map.Entry entry2 : hashMapArr[i14].entrySet()) {
                    int i15 = ((C0406e) f5081a0[i14].get(entry2.getKey())).f5121a;
                    C0405d dVar2 = (C0405d) entry2.getValue();
                    dVar2.getClass();
                    int i16 = dVar2.f5117a;
                    int i17 = iArr[i16];
                    int i18 = dVar2.f5118b;
                    int i19 = i17 * i18;
                    aVar2.writeUnsignedShort(i15);
                    aVar2.writeUnsignedShort(i16);
                    aVar2.writeInt(i18);
                    if (i19 > 4) {
                        i3 = i10;
                        aVar2.writeUnsignedInt((long) size);
                        size += i19;
                    } else {
                        i3 = i10;
                        aVar2.write(dVar2.f5120d);
                        if (i19 < 4) {
                            while (i19 < 4) {
                                aVar2.writeByte(0);
                                i19++;
                            }
                        }
                    }
                    i10 = i3;
                }
                i2 = i10;
                if (i14 != 0 || hashMapArr[4].isEmpty()) {
                    aVar2.writeUnsignedInt(0);
                } else {
                    aVar2.writeUnsignedInt((long) iArr2[4]);
                }
                for (Map.Entry value2 : hashMapArr[i14].entrySet()) {
                    byte[] bArr = ((C0405d) value2.getValue()).f5120d;
                    if (bArr.length > 4) {
                        aVar2.write(bArr, 0, bArr.length);
                    }
                }
            } else {
                i2 = i10;
            }
            i14++;
            i10 = i2;
        }
        int i20 = i10;
        if (this.f5103i) {
            aVar2.write(p());
        }
        if (this.f5099d == 14 && i20 % 2 == 1) {
            aVar2.writeByte(0);
        }
        aVar2.setByteOrder(ByteOrder.BIG_ENDIAN);
    }

    public final void a() {
        String d3 = d("DateTimeOriginal");
        HashMap[] hashMapArr = this.f5101f;
        if (d3 != null && d("DateTime") == null) {
            hashMapArr[0].put("DateTime", C0405d.a(d3));
        }
        if (d("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", C0405d.b(0, this.h));
        }
        if (d("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", C0405d.b(0, this.h));
        }
        if (d("Orientation") == null) {
            hashMapArr[0].put("Orientation", C0405d.b(0, this.h));
        }
        if (d("LightSource") == null) {
            hashMapArr[1].put("LightSource", C0405d.b(0, this.h));
        }
    }

    public final String d(String str) {
        C0405d f2 = f(str);
        if (f2 != null) {
            if (!f5082b0.contains(str)) {
                return f2.i(this.h);
            }
            if (str.equals("GPSTimeStamp")) {
                int i2 = f2.f5117a;
                if (i2 == 5 || i2 == 10) {
                    C0407f[] fVarArr = (C0407f[]) f2.j(this.h);
                    if (fVarArr == null || fVarArr.length != 3) {
                        Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr));
                        return null;
                    }
                    C0407f fVar = fVarArr[0];
                    Integer valueOf = Integer.valueOf((int) (((float) fVar.f5125a) / ((float) fVar.f5126b)));
                    C0407f fVar2 = fVarArr[1];
                    Integer valueOf2 = Integer.valueOf((int) (((float) fVar2.f5125a) / ((float) fVar2.f5126b)));
                    C0407f fVar3 = fVarArr[2];
                    return String.format("%02d:%02d:%02d", new Object[]{valueOf, valueOf2, Integer.valueOf((int) (((float) fVar3.f5125a) / ((float) fVar3.f5126b)))});
                }
                Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i2);
                return null;
            }
            try {
                return Double.toString(f2.g(this.h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int e() {
        C0405d f2 = f("Orientation");
        if (f2 == null) {
            return 1;
        }
        try {
            return f2.h(this.h);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    public final C0405d f(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (f5090u) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i2 = 0; i2 < f5078X.length; i2++) {
            C0405d dVar = (C0405d) this.f5101f[i2].get(str);
            if (dVar != null) {
                return dVar;
            }
        }
        return null;
    }

    public void flipHorizontally() {
        int i2;
        switch (e()) {
            case 1:
                i2 = 2;
                break;
            case 2:
                i2 = 1;
                break;
            case 3:
                i2 = 4;
                break;
            case 4:
                i2 = 3;
                break;
            case 5:
                i2 = 6;
                break;
            case 6:
                i2 = 5;
                break;
            case 7:
                i2 = 8;
                break;
            case 8:
                i2 = 7;
                break;
            default:
                i2 = 0;
                break;
        }
        setAttribute("Orientation", Integer.toString(i2));
    }

    public void flipVertically() {
        int i2;
        switch (e()) {
            case 1:
                i2 = 4;
                break;
            case 2:
                i2 = 3;
                break;
            case 3:
                i2 = 2;
                break;
            case 4:
                i2 = 1;
                break;
            case 5:
                i2 = 8;
                break;
            case 6:
                i2 = 7;
                break;
            case 7:
                i2 = 6;
                break;
            case 8:
                i2 = 5;
                break;
            default:
                i2 = 0;
                break;
        }
        setAttribute("Orientation", Integer.toString(i2));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:58:0x013b, code lost:
        throw new java.lang.UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x013c, code lost:
        r2.release();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x013f, code lost:
        throw r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0048, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:56:0x0134 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(e0.C0408g r14) {
        /*
            r13 = this;
            java.lang.String r0 = "yes"
            java.lang.String r1 = "Heif meta: "
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r2 < r3) goto L_0x0140
            android.media.MediaMetadataRetriever r2 = new android.media.MediaMetadataRetriever
            r2.<init>()
            e0.a r3 = new e0.a     // Catch:{ RuntimeException -> 0x0134 }
            r3.<init>(r14)     // Catch:{ RuntimeException -> 0x0134 }
            e0.C0410i.a(r2, r3)     // Catch:{ RuntimeException -> 0x0134 }
            r3 = 33
            java.lang.String r3 = r2.extractMetadata(r3)     // Catch:{ RuntimeException -> 0x0134 }
            r4 = 34
            java.lang.String r4 = r2.extractMetadata(r4)     // Catch:{ RuntimeException -> 0x0134 }
            r5 = 26
            java.lang.String r5 = r2.extractMetadata(r5)     // Catch:{ RuntimeException -> 0x0134 }
            r6 = 17
            java.lang.String r6 = r2.extractMetadata(r6)     // Catch:{ RuntimeException -> 0x0134 }
            boolean r5 = r0.equals(r5)     // Catch:{ RuntimeException -> 0x0134 }
            if (r5 == 0) goto L_0x004b
            r0 = 29
            java.lang.String r0 = r2.extractMetadata(r0)     // Catch:{ RuntimeException -> 0x0134 }
            r5 = 30
            java.lang.String r5 = r2.extractMetadata(r5)     // Catch:{ RuntimeException -> 0x0134 }
            r6 = 31
            java.lang.String r6 = r2.extractMetadata(r6)     // Catch:{ RuntimeException -> 0x0134 }
            goto L_0x0067
        L_0x0048:
            r14 = move-exception
            goto L_0x013c
        L_0x004b:
            boolean r0 = r0.equals(r6)     // Catch:{ RuntimeException -> 0x0134 }
            if (r0 == 0) goto L_0x0064
            r0 = 18
            java.lang.String r0 = r2.extractMetadata(r0)     // Catch:{ RuntimeException -> 0x0134 }
            r5 = 19
            java.lang.String r5 = r2.extractMetadata(r5)     // Catch:{ RuntimeException -> 0x0134 }
            r6 = 24
            java.lang.String r6 = r2.extractMetadata(r6)     // Catch:{ RuntimeException -> 0x0134 }
            goto L_0x0067
        L_0x0064:
            r0 = 0
            r5 = r0
            r6 = r5
        L_0x0067:
            java.util.HashMap[] r7 = r13.f5101f
            r8 = 0
            if (r0 == 0) goto L_0x007d
            r9 = r7[r8]     // Catch:{ RuntimeException -> 0x0134 }
            java.lang.String r10 = "ImageWidth"
            int r11 = java.lang.Integer.parseInt(r0)     // Catch:{ RuntimeException -> 0x0134 }
            java.nio.ByteOrder r12 = r13.h     // Catch:{ RuntimeException -> 0x0134 }
            e0.d r11 = e0.C0405d.e(r11, r12)     // Catch:{ RuntimeException -> 0x0134 }
            r9.put(r10, r11)     // Catch:{ RuntimeException -> 0x0134 }
        L_0x007d:
            if (r5 == 0) goto L_0x0090
            r9 = r7[r8]     // Catch:{ RuntimeException -> 0x0134 }
            java.lang.String r10 = "ImageLength"
            int r11 = java.lang.Integer.parseInt(r5)     // Catch:{ RuntimeException -> 0x0134 }
            java.nio.ByteOrder r12 = r13.h     // Catch:{ RuntimeException -> 0x0134 }
            e0.d r11 = e0.C0405d.e(r11, r12)     // Catch:{ RuntimeException -> 0x0134 }
            r9.put(r10, r11)     // Catch:{ RuntimeException -> 0x0134 }
        L_0x0090:
            r9 = 6
            if (r6 == 0) goto L_0x00b8
            int r10 = java.lang.Integer.parseInt(r6)     // Catch:{ RuntimeException -> 0x0134 }
            r11 = 90
            if (r10 == r11) goto L_0x00aa
            r11 = 180(0xb4, float:2.52E-43)
            if (r10 == r11) goto L_0x00a8
            r11 = 270(0x10e, float:3.78E-43)
            if (r10 == r11) goto L_0x00a5
            r10 = 1
            goto L_0x00ab
        L_0x00a5:
            r10 = 8
            goto L_0x00ab
        L_0x00a8:
            r10 = 3
            goto L_0x00ab
        L_0x00aa:
            r10 = 6
        L_0x00ab:
            r7 = r7[r8]     // Catch:{ RuntimeException -> 0x0134 }
            java.lang.String r11 = "Orientation"
            java.nio.ByteOrder r12 = r13.h     // Catch:{ RuntimeException -> 0x0134 }
            e0.d r10 = e0.C0405d.e(r10, r12)     // Catch:{ RuntimeException -> 0x0134 }
            r7.put(r11, r10)     // Catch:{ RuntimeException -> 0x0134 }
        L_0x00b8:
            if (r3 == 0) goto L_0x010b
            if (r4 == 0) goto L_0x010b
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ RuntimeException -> 0x0134 }
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ RuntimeException -> 0x0134 }
            if (r4 <= r9) goto L_0x0103
            long r10 = (long) r3     // Catch:{ RuntimeException -> 0x0134 }
            r14.seek(r10)     // Catch:{ RuntimeException -> 0x0134 }
            byte[] r7 = new byte[r9]     // Catch:{ RuntimeException -> 0x0134 }
            int r10 = r14.read(r7)     // Catch:{ RuntimeException -> 0x0134 }
            if (r10 != r9) goto L_0x00fb
            int r3 = r3 + r9
            int r4 = r4 + -6
            byte[] r9 = f5085e0     // Catch:{ RuntimeException -> 0x0134 }
            boolean r7 = java.util.Arrays.equals(r7, r9)     // Catch:{ RuntimeException -> 0x0134 }
            if (r7 == 0) goto L_0x00f3
            byte[] r7 = new byte[r4]     // Catch:{ RuntimeException -> 0x0134 }
            int r14 = r14.read(r7)     // Catch:{ RuntimeException -> 0x0134 }
            if (r14 != r4) goto L_0x00eb
            r13.f5110p = r3     // Catch:{ RuntimeException -> 0x0134 }
            r13.A(r7, r8)     // Catch:{ RuntimeException -> 0x0134 }
            goto L_0x010b
        L_0x00eb:
            java.io.IOException r14 = new java.io.IOException     // Catch:{ RuntimeException -> 0x0134 }
            java.lang.String r0 = "Can't read exif"
            r14.<init>(r0)     // Catch:{ RuntimeException -> 0x0134 }
            throw r14     // Catch:{ RuntimeException -> 0x0134 }
        L_0x00f3:
            java.io.IOException r14 = new java.io.IOException     // Catch:{ RuntimeException -> 0x0134 }
            java.lang.String r0 = "Invalid identifier"
            r14.<init>(r0)     // Catch:{ RuntimeException -> 0x0134 }
            throw r14     // Catch:{ RuntimeException -> 0x0134 }
        L_0x00fb:
            java.io.IOException r14 = new java.io.IOException     // Catch:{ RuntimeException -> 0x0134 }
            java.lang.String r0 = "Can't read identifier"
            r14.<init>(r0)     // Catch:{ RuntimeException -> 0x0134 }
            throw r14     // Catch:{ RuntimeException -> 0x0134 }
        L_0x0103:
            java.io.IOException r14 = new java.io.IOException     // Catch:{ RuntimeException -> 0x0134 }
            java.lang.String r0 = "Invalid exif length"
            r14.<init>(r0)     // Catch:{ RuntimeException -> 0x0134 }
            throw r14     // Catch:{ RuntimeException -> 0x0134 }
        L_0x010b:
            boolean r14 = f5090u     // Catch:{ RuntimeException -> 0x0134 }
            if (r14 == 0) goto L_0x0130
            java.lang.String r14 = "ExifInterface"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ RuntimeException -> 0x0134 }
            r3.<init>(r1)     // Catch:{ RuntimeException -> 0x0134 }
            r3.append(r0)     // Catch:{ RuntimeException -> 0x0134 }
            java.lang.String r0 = "x"
            r3.append(r0)     // Catch:{ RuntimeException -> 0x0134 }
            r3.append(r5)     // Catch:{ RuntimeException -> 0x0134 }
            java.lang.String r0 = ", rotation "
            r3.append(r0)     // Catch:{ RuntimeException -> 0x0134 }
            r3.append(r6)     // Catch:{ RuntimeException -> 0x0134 }
            java.lang.String r0 = r3.toString()     // Catch:{ RuntimeException -> 0x0134 }
            android.util.Log.d(r14, r0)     // Catch:{ RuntimeException -> 0x0134 }
        L_0x0130:
            r2.release()
            return
        L_0x0134:
            java.lang.UnsupportedOperationException r14 = new java.lang.UnsupportedOperationException     // Catch:{ all -> 0x0048 }
            java.lang.String r0 = "Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported."
            r14.<init>(r0)     // Catch:{ all -> 0x0048 }
            throw r14     // Catch:{ all -> 0x0048 }
        L_0x013c:
            r2.release()
            throw r14
        L_0x0140:
            java.lang.UnsupportedOperationException r14 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Reading EXIF from HEIF files is supported from SDK 28 and above"
            r14.<init>(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C0404c.g(e0.g):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0188 A[LOOP:0: B:8:0x0034->B:74:0x0188, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x018f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(e0.C0403b r24, int r25, int r26) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r26
            java.lang.String r3 = "ExifInterface"
            boolean r4 = f5090u
            if (r4 == 0) goto L_0x001d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "getJpegAttributes starting with: "
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            android.util.Log.d(r3, r5)
        L_0x001d:
            java.nio.ByteOrder r5 = java.nio.ByteOrder.BIG_ENDIAN
            r1.setByteOrder(r5)
            byte r5 = r1.readByte()
            java.lang.String r6 = "Invalid marker: "
            r7 = -1
            if (r5 != r7) goto L_0x01d3
            byte r8 = r1.readByte()
            r9 = -40
            if (r8 != r9) goto L_0x01bb
            r5 = 2
        L_0x0034:
            byte r6 = r1.readByte()
            if (r6 != r7) goto L_0x01a1
            byte r6 = r1.readByte()
            if (r4 == 0) goto L_0x0057
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Found JPEG segment indicator: "
            r8.<init>(r9)
            r9 = r6 & 255(0xff, float:3.57E-43)
            java.lang.String r9 = java.lang.Integer.toHexString(r9)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            android.util.Log.d(r3, r8)
        L_0x0057:
            r8 = -39
            if (r6 == r8) goto L_0x019b
            r8 = -38
            if (r6 != r8) goto L_0x0061
            goto L_0x019b
        L_0x0061:
            int r8 = r1.readUnsignedShort()
            int r9 = r8 + -2
            r10 = 4
            int r5 = r5 + r10
            if (r4 == 0) goto L_0x008f
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "JPEG segment: "
            r11.<init>(r12)
            r12 = r6 & 255(0xff, float:3.57E-43)
            java.lang.String r12 = java.lang.Integer.toHexString(r12)
            r11.append(r12)
            java.lang.String r12 = " (length: "
            r11.append(r12)
            r11.append(r8)
            java.lang.String r12 = ")"
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            android.util.Log.d(r3, r11)
        L_0x008f:
            java.lang.String r11 = "Invalid length"
            if (r9 < 0) goto L_0x0195
            r13 = 1
            r14 = -31
            java.util.HashMap[] r15 = r0.f5101f
            if (r6 == r14) goto L_0x010b
            r14 = -2
            if (r6 == r14) goto L_0x00e0
            switch(r6) {
                case -64: goto L_0x00ab;
                case -63: goto L_0x00ab;
                case -62: goto L_0x00ab;
                case -61: goto L_0x00ab;
                default: goto L_0x00a0;
            }
        L_0x00a0:
            switch(r6) {
                case -59: goto L_0x00ab;
                case -58: goto L_0x00ab;
                case -57: goto L_0x00ab;
                default: goto L_0x00a3;
            }
        L_0x00a3:
            switch(r6) {
                case -55: goto L_0x00ab;
                case -54: goto L_0x00ab;
                case -53: goto L_0x00ab;
                default: goto L_0x00a6;
            }
        L_0x00a6:
            switch(r6) {
                case -51: goto L_0x00ab;
                case -50: goto L_0x00ab;
                case -49: goto L_0x00ab;
                default: goto L_0x00a9;
            }
        L_0x00a9:
            goto L_0x0186
        L_0x00ab:
            r1.skipFully(r13)
            r6 = r15[r2]
            if (r2 == r10) goto L_0x00b5
            java.lang.String r9 = "ImageLength"
            goto L_0x00b7
        L_0x00b5:
            java.lang.String r9 = "ThumbnailImageLength"
        L_0x00b7:
            int r12 = r1.readUnsignedShort()
            long r12 = (long) r12
            java.nio.ByteOrder r14 = r0.h
            e0.d r12 = e0.C0405d.b(r12, r14)
            r6.put(r9, r12)
            r6 = r15[r2]
            if (r2 == r10) goto L_0x00cc
            java.lang.String r9 = "ImageWidth"
            goto L_0x00ce
        L_0x00cc:
            java.lang.String r9 = "ThumbnailImageWidth"
        L_0x00ce:
            int r10 = r1.readUnsignedShort()
            long r12 = (long) r10
            java.nio.ByteOrder r10 = r0.h
            e0.d r10 = e0.C0405d.b(r12, r10)
            r6.put(r9, r10)
            int r9 = r8 + -7
            goto L_0x0186
        L_0x00e0:
            byte[] r6 = new byte[r9]
            int r8 = r1.read(r6)
            if (r8 != r9) goto L_0x0103
            java.lang.String r8 = "UserComment"
            java.lang.String r9 = r0.d(r8)
            if (r9 != 0) goto L_0x0100
            r9 = r15[r13]
            java.lang.String r10 = new java.lang.String
            java.nio.charset.Charset r13 = f5084d0
            r10.<init>(r6, r13)
            e0.d r6 = e0.C0405d.a(r10)
            r9.put(r8, r6)
        L_0x0100:
            r9 = 0
            goto L_0x0186
        L_0x0103:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "Invalid exif"
            r1.<init>(r2)
            throw r1
        L_0x010b:
            byte[] r6 = new byte[r9]
            r1.readFully(r6)
            int r8 = r5 + r9
            byte[] r10 = f5085e0
            if (r10 != 0) goto L_0x0119
        L_0x0116:
            r16 = 0
            goto L_0x0129
        L_0x0119:
            int r14 = r10.length
            if (r9 >= r14) goto L_0x011d
            goto L_0x0116
        L_0x011d:
            r14 = 0
        L_0x011e:
            int r7 = r10.length
            if (r14 >= r7) goto L_0x016b
            byte r7 = r6[r14]
            r16 = 0
            byte r12 = r10[r14]
            if (r7 == r12) goto L_0x0168
        L_0x0129:
            byte[] r7 = f5086f0
            if (r7 != 0) goto L_0x012e
            goto L_0x0183
        L_0x012e:
            int r10 = r7.length
            if (r9 >= r10) goto L_0x0132
            goto L_0x0183
        L_0x0132:
            r10 = 0
        L_0x0133:
            int r12 = r7.length
            if (r10 >= r12) goto L_0x0140
            byte r12 = r6[r10]
            byte r14 = r7[r10]
            if (r12 == r14) goto L_0x013d
            goto L_0x0183
        L_0x013d:
            int r10 = r10 + 1
            goto L_0x0133
        L_0x0140:
            int r10 = r7.length
            int r5 = r5 + r10
            int r7 = r7.length
            byte[] r6 = java.util.Arrays.copyOfRange(r6, r7, r9)
            java.lang.String r7 = "Xmp"
            java.lang.String r9 = r0.d(r7)
            if (r9 != 0) goto L_0x0183
            r9 = r15[r16]
            e0.d r17 = new e0.d
            int r10 = r6.length
            long r14 = (long) r5
            r21 = 1
            r20 = r6
            r22 = r10
            r18 = r14
            r17.<init>(r18, r20, r21, r22)
            r5 = r17
            r9.put(r7, r5)
            r0.f5114t = r13
            goto L_0x0183
        L_0x0168:
            int r14 = r14 + 1
            goto L_0x011e
        L_0x016b:
            r16 = 0
            int r7 = r10.length
            byte[] r6 = java.util.Arrays.copyOfRange(r6, r7, r9)
            int r5 = r25 + r5
            int r7 = r10.length
            int r5 = r5 + r7
            r0.f5110p = r5
            r0.A(r6, r2)
            e0.b r5 = new e0.b
            r5.<init>((byte[]) r6)
            r0.H(r5)
        L_0x0183:
            r5 = r8
            goto L_0x0100
        L_0x0186:
            if (r9 < 0) goto L_0x018f
            r1.skipFully(r9)
            int r5 = r5 + r9
            r7 = -1
            goto L_0x0034
        L_0x018f:
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r11)
            throw r1
        L_0x0195:
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r11)
            throw r1
        L_0x019b:
            java.nio.ByteOrder r2 = r0.h
            r1.setByteOrder(r2)
            return
        L_0x01a1:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid marker:"
            r2.<init>(r3)
            r3 = r6 & 255(0xff, float:3.57E-43)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x01bb:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            r3 = r5 & 255(0xff, float:3.57E-43)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x01d3:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            r3 = r5 & 255(0xff, float:3.57E-43)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C0404c.h(e0.b, int, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0167, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0061, code lost:
        if (r9 < 16) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00cd, code lost:
        if (r8 != null) goto L_0x007c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0141 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0188  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00c6 A[Catch:{ all -> 0x0067 }] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x010a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x010c A[SYNTHETIC, Splitter:B:90:0x010c] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int i(java.io.BufferedInputStream r18) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r2 = 5000(0x1388, float:7.006E-42)
            r0.mark(r2)
            byte[] r3 = new byte[r2]
            r0.read(r3)
            r0.reset()
            r0 = 0
        L_0x0012:
            byte[] r5 = f5095z
            int r6 = r5.length
            r7 = 4
            if (r0 >= r6) goto L_0x019b
            byte r6 = r3[r0]
            byte r5 = r5[r0]
            if (r6 == r5) goto L_0x0195
            java.lang.String r0 = "FUJIFILMCCD-RAW"
            java.nio.charset.Charset r5 = java.nio.charset.Charset.defaultCharset()
            byte[] r0 = r0.getBytes(r5)
            r5 = 0
        L_0x0029:
            int r6 = r0.length
            if (r5 >= r6) goto L_0x0192
            byte r6 = r3[r5]
            byte r8 = r0[r5]
            if (r6 == r8) goto L_0x018c
            r6 = 0
            e0.b r8 = new e0.b     // Catch:{ Exception -> 0x00be, all -> 0x00bb }
            r8.<init>((byte[]) r3)     // Catch:{ Exception -> 0x00be, all -> 0x00bb }
            int r0 = r8.readInt()     // Catch:{ Exception -> 0x006b }
            long r9 = (long) r0     // Catch:{ Exception -> 0x006b }
            byte[] r0 = new byte[r7]     // Catch:{ Exception -> 0x006b }
            r8.read(r0)     // Catch:{ Exception -> 0x006b }
            byte[] r11 = f5056A     // Catch:{ Exception -> 0x006b }
            boolean r0 = java.util.Arrays.equals(r0, r11)     // Catch:{ Exception -> 0x006b }
            if (r0 != 0) goto L_0x0051
        L_0x004a:
            r8.close()
            r18 = 0
            goto L_0x00d0
        L_0x0051:
            r11 = 8
            r13 = 1
            int r0 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r0 != 0) goto L_0x006f
            long r9 = r8.readLong()     // Catch:{ Exception -> 0x006b }
            r15 = 16
            int r0 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r0 >= 0) goto L_0x0064
            goto L_0x004a
        L_0x0064:
            r18 = 0
            goto L_0x0071
        L_0x0067:
            r0 = move-exception
            r6 = r8
            goto L_0x0186
        L_0x006b:
            r0 = move-exception
            r18 = 0
            goto L_0x00c2
        L_0x006f:
            r15 = r11
            goto L_0x0064
        L_0x0071:
            long r4 = (long) r2
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0077
            r9 = r4
        L_0x0077:
            long r9 = r9 - r15
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 >= 0) goto L_0x0080
        L_0x007c:
            r8.close()
            goto L_0x00d0
        L_0x0080:
            byte[] r0 = new byte[r7]     // Catch:{ Exception -> 0x00b9 }
            r4 = 0
            r2 = 0
            r11 = 0
        L_0x0086:
            r15 = 4
            long r15 = r9 / r15
            int r12 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            if (r12 >= 0) goto L_0x007c
            int r12 = r8.read(r0)     // Catch:{ Exception -> 0x00b9 }
            if (r12 == r7) goto L_0x0095
            goto L_0x007c
        L_0x0095:
            int r12 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r12 != 0) goto L_0x009a
            goto L_0x00b7
        L_0x009a:
            byte[] r12 = f5057B     // Catch:{ Exception -> 0x00b9 }
            boolean r12 = java.util.Arrays.equals(r0, r12)     // Catch:{ Exception -> 0x00b9 }
            if (r12 == 0) goto L_0x00a4
            r2 = 1
            goto L_0x00ad
        L_0x00a4:
            byte[] r12 = f5058C     // Catch:{ Exception -> 0x00b9 }
            boolean r12 = java.util.Arrays.equals(r0, r12)     // Catch:{ Exception -> 0x00b9 }
            if (r12 == 0) goto L_0x00ad
            r11 = 1
        L_0x00ad:
            if (r2 == 0) goto L_0x00b7
            if (r11 == 0) goto L_0x00b7
            r8.close()
            r0 = 12
            return r0
        L_0x00b7:
            long r4 = r4 + r13
            goto L_0x0086
        L_0x00b9:
            r0 = move-exception
            goto L_0x00c2
        L_0x00bb:
            r0 = move-exception
            goto L_0x0186
        L_0x00be:
            r0 = move-exception
            r18 = 0
            r8 = r6
        L_0x00c2:
            boolean r2 = f5090u     // Catch:{ all -> 0x0067 }
            if (r2 == 0) goto L_0x00cd
            java.lang.String r2 = "ExifInterface"
            java.lang.String r4 = "Exception parsing HEIF file type box."
            android.util.Log.d(r2, r4, r0)     // Catch:{ all -> 0x0067 }
        L_0x00cd:
            if (r8 == 0) goto L_0x00d0
            goto L_0x007c
        L_0x00d0:
            e0.b r2 = new e0.b     // Catch:{ Exception -> 0x00f9, all -> 0x00f7 }
            r2.<init>((byte[]) r3)     // Catch:{ Exception -> 0x00f9, all -> 0x00f7 }
            java.nio.ByteOrder r0 = z(r2)     // Catch:{ Exception -> 0x00f5, all -> 0x00f2 }
            r1.h = r0     // Catch:{ Exception -> 0x00f5, all -> 0x00f2 }
            r2.setByteOrder(r0)     // Catch:{ Exception -> 0x00f5, all -> 0x00f2 }
            short r0 = r2.readShort()     // Catch:{ Exception -> 0x00f5, all -> 0x00f2 }
            r4 = 20306(0x4f52, float:2.8455E-41)
            if (r0 == r4) goto L_0x00ed
            r4 = 21330(0x5352, float:2.989E-41)
            if (r0 != r4) goto L_0x00eb
            goto L_0x00ed
        L_0x00eb:
            r0 = 0
            goto L_0x00ee
        L_0x00ed:
            r0 = 1
        L_0x00ee:
            r2.close()
            goto L_0x0108
        L_0x00f2:
            r0 = move-exception
            r6 = r2
            goto L_0x00fc
        L_0x00f5:
            goto L_0x0102
        L_0x00f7:
            r0 = move-exception
            goto L_0x00fc
        L_0x00f9:
            r2 = r6
            goto L_0x0102
        L_0x00fc:
            if (r6 == 0) goto L_0x0101
            r6.close()
        L_0x0101:
            throw r0
        L_0x0102:
            if (r2 == 0) goto L_0x0107
            r2.close()
        L_0x0107:
            r0 = 0
        L_0x0108:
            if (r0 == 0) goto L_0x010c
            r0 = 7
            return r0
        L_0x010c:
            e0.b r2 = new e0.b     // Catch:{ Exception -> 0x0131, all -> 0x012f }
            r2.<init>((byte[]) r3)     // Catch:{ Exception -> 0x0131, all -> 0x012f }
            java.nio.ByteOrder r0 = z(r2)     // Catch:{ Exception -> 0x012c, all -> 0x0129 }
            r1.h = r0     // Catch:{ Exception -> 0x012c, all -> 0x0129 }
            r2.setByteOrder(r0)     // Catch:{ Exception -> 0x012c, all -> 0x0129 }
            short r0 = r2.readShort()     // Catch:{ Exception -> 0x012c, all -> 0x0129 }
            r4 = 85
            if (r0 != r4) goto L_0x0124
            r0 = 1
            goto L_0x0125
        L_0x0124:
            r0 = 0
        L_0x0125:
            r2.close()
            goto L_0x013f
        L_0x0129:
            r0 = move-exception
            r6 = r2
            goto L_0x0133
        L_0x012c:
            r6 = r2
            goto L_0x0139
        L_0x012f:
            r0 = move-exception
            goto L_0x0133
        L_0x0131:
            goto L_0x0139
        L_0x0133:
            if (r6 == 0) goto L_0x0138
            r6.close()
        L_0x0138:
            throw r0
        L_0x0139:
            if (r6 == 0) goto L_0x013e
            r6.close()
        L_0x013e:
            r0 = 0
        L_0x013f:
            if (r0 == 0) goto L_0x0144
            r0 = 10
            return r0
        L_0x0144:
            r0 = 0
        L_0x0145:
            byte[] r2 = f5061F
            int r4 = r2.length
            if (r0 >= r4) goto L_0x0155
            byte r4 = r3[r0]
            byte r2 = r2[r0]
            if (r4 == r2) goto L_0x0152
            r0 = 0
            goto L_0x0156
        L_0x0152:
            int r0 = r0 + 1
            goto L_0x0145
        L_0x0155:
            r0 = 1
        L_0x0156:
            if (r0 == 0) goto L_0x015b
            r0 = 13
            return r0
        L_0x015b:
            r0 = 0
        L_0x015c:
            byte[] r2 = f5065J
            int r4 = r2.length
            if (r0 >= r4) goto L_0x016c
            byte r4 = r3[r0]
            byte r2 = r2[r0]
            if (r4 == r2) goto L_0x0169
        L_0x0167:
            r5 = 0
            goto L_0x0180
        L_0x0169:
            int r0 = r0 + 1
            goto L_0x015c
        L_0x016c:
            r0 = 0
        L_0x016d:
            byte[] r4 = f5066K
            int r5 = r4.length
            if (r0 >= r5) goto L_0x017f
            int r5 = r2.length
            int r5 = r5 + r0
            int r5 = r5 + r7
            byte r5 = r3[r5]
            byte r4 = r4[r0]
            if (r5 == r4) goto L_0x017c
            goto L_0x0167
        L_0x017c:
            int r0 = r0 + 1
            goto L_0x016d
        L_0x017f:
            r5 = 1
        L_0x0180:
            if (r5 == 0) goto L_0x0185
            r0 = 14
            return r0
        L_0x0185:
            return r18
        L_0x0186:
            if (r6 == 0) goto L_0x018b
            r6.close()
        L_0x018b:
            throw r0
        L_0x018c:
            r18 = 0
            int r5 = r5 + 1
            goto L_0x0029
        L_0x0192:
            r0 = 9
            return r0
        L_0x0195:
            r18 = 0
            int r0 = r0 + 1
            goto L_0x0012
        L_0x019b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C0404c.i(java.io.BufferedInputStream):int");
    }

    public final void j(C0408g gVar) {
        int i2;
        int i3;
        m(gVar);
        HashMap[] hashMapArr = this.f5101f;
        C0405d dVar = (C0405d) hashMapArr[1].get("MakerNote");
        if (dVar != null) {
            C0408g gVar2 = new C0408g(dVar.f5120d);
            gVar2.setByteOrder(this.h);
            byte[] bArr = f5059D;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.seek(0);
            byte[] bArr3 = f5060E;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.seek(8);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.seek(12);
            }
            B(gVar2, 6);
            C0405d dVar2 = (C0405d) hashMapArr[7].get("PreviewImageStart");
            C0405d dVar3 = (C0405d) hashMapArr[7].get("PreviewImageLength");
            if (!(dVar2 == null || dVar3 == null)) {
                hashMapArr[5].put("JPEGInterchangeFormat", dVar2);
                hashMapArr[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            C0405d dVar4 = (C0405d) hashMapArr[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.j(this.h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i4 = iArr[2];
                int i5 = iArr[0];
                if (i4 > i5 && (i2 = iArr[3]) > (i3 = iArr[1])) {
                    int i6 = (i4 - i5) + 1;
                    int i7 = (i2 - i3) + 1;
                    if (i6 < i7) {
                        int i8 = i6 + i7;
                        i7 = i8 - i7;
                        i6 = i8 - i7;
                    }
                    C0405d e2 = C0405d.e(i6, this.h);
                    C0405d e3 = C0405d.e(i7, this.h);
                    hashMapArr[0].put("ImageWidth", e2);
                    hashMapArr[0].put("ImageLength", e3);
                }
            }
        }
    }

    public final void k(C0403b bVar) {
        if (f5090u) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.setByteOrder(ByteOrder.BIG_ENDIAN);
        byte[] bArr = f5061F;
        bVar.skipFully(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int readInt = bVar.readInt();
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) == 4) {
                    int i2 = length + 8;
                    if (i2 == 16) {
                        if (!Arrays.equals(bArr2, f5063H)) {
                            throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                        }
                    }
                    if (!Arrays.equals(bArr2, f5064I)) {
                        if (Arrays.equals(bArr2, f5062G)) {
                            byte[] bArr3 = new byte[readInt];
                            if (bVar.read(bArr3) == readInt) {
                                int readInt2 = bVar.readInt();
                                CRC32 crc32 = new CRC32();
                                crc32.update(bArr2);
                                crc32.update(bArr3);
                                if (((int) crc32.getValue()) == readInt2) {
                                    this.f5110p = i2;
                                    A(bArr3, 0);
                                    K();
                                    H(new C0403b(bArr3));
                                    return;
                                }
                                throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                            }
                            throw new IOException("Failed to read given length for given PNG chunk type: " + H.a(bArr2));
                        }
                        int i3 = readInt + 4;
                        bVar.skipFully(i3);
                        length = i2 + i3;
                    } else {
                        return;
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void l(C0403b bVar) {
        boolean z2 = f5090u;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.skipFully(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i2 = ByteBuffer.wrap(bArr).getInt();
        int i3 = ByteBuffer.wrap(bArr2).getInt();
        int i4 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i3];
        bVar.skipFully(i2 - bVar.f5054c);
        bVar.read(bArr4);
        h(new C0403b(bArr4), i2, 5);
        bVar.skipFully(i4 - bVar.f5054c);
        bVar.setByteOrder(ByteOrder.BIG_ENDIAN);
        int readInt = bVar.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i5 = 0; i5 < readInt; i5++) {
            int readUnsignedShort = bVar.readUnsignedShort();
            int readUnsignedShort2 = bVar.readUnsignedShort();
            if (readUnsignedShort == f5077W.f5121a) {
                short readShort = bVar.readShort();
                short readShort2 = bVar.readShort();
                C0405d e2 = C0405d.e(readShort, this.h);
                C0405d e3 = C0405d.e(readShort2, this.h);
                HashMap[] hashMapArr = this.f5101f;
                hashMapArr[0].put("ImageLength", e2);
                hashMapArr[0].put("ImageWidth", e3);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + readShort + ", width: " + readShort2);
                    return;
                }
                return;
            }
            bVar.skipFully(readUnsignedShort2);
        }
    }

    public final void m(C0408g gVar) {
        x(gVar);
        B(gVar, 0);
        J(gVar, 0);
        J(gVar, 5);
        J(gVar, 4);
        K();
        if (this.f5099d == 8) {
            HashMap[] hashMapArr = this.f5101f;
            C0405d dVar = (C0405d) hashMapArr[1].get("MakerNote");
            if (dVar != null) {
                C0408g gVar2 = new C0408g(dVar.f5120d);
                gVar2.setByteOrder(this.h);
                gVar2.skipFully(6);
                B(gVar2, 9);
                C0405d dVar2 = (C0405d) hashMapArr[9].get("ColorSpace");
                if (dVar2 != null) {
                    hashMapArr[1].put("ColorSpace", dVar2);
                }
            }
        }
    }

    public final void n(C0408g gVar) {
        if (f5090u) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + gVar);
        }
        m(gVar);
        HashMap[] hashMapArr = this.f5101f;
        C0405d dVar = (C0405d) hashMapArr[0].get("JpgFromRaw");
        if (dVar != null) {
            h(new C0403b(dVar.f5120d), (int) dVar.f5119c, 5);
        }
        C0405d dVar2 = (C0405d) hashMapArr[0].get("ISO");
        C0405d dVar3 = (C0405d) hashMapArr[1].get("PhotographicSensitivity");
        if (dVar2 != null && dVar3 == null) {
            hashMapArr[1].put("PhotographicSensitivity", dVar2);
        }
    }

    public final void o(C0408g gVar) {
        byte[] bArr = f5085e0;
        gVar.skipFully(bArr.length);
        byte[] bArr2 = new byte[gVar.f5052a.available()];
        gVar.readFully(bArr2);
        this.f5110p = bArr.length;
        A(bArr2, 0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0070 A[SYNTHETIC, Splitter:B:37:0x0070] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0091 A[Catch:{ Exception -> 0x0089 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00b1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] p() {
        /*
            r11 = this;
            java.lang.String r0 = "ExifInterface"
            boolean r1 = r11.f5103i
            r2 = 0
            if (r1 != 0) goto L_0x0009
            goto L_0x00ab
        L_0x0009:
            byte[] r1 = r11.f5108n
            if (r1 == 0) goto L_0x000e
            return r1
        L_0x000e:
            android.content.res.AssetManager$AssetInputStream r1 = r11.f5098c     // Catch:{ Exception -> 0x0040, all -> 0x003c }
            if (r1 == 0) goto L_0x0030
            boolean r3 = r1.markSupported()     // Catch:{ Exception -> 0x0022, all -> 0x001d }
            if (r3 == 0) goto L_0x0027
            r1.reset()     // Catch:{ Exception -> 0x0022, all -> 0x001d }
        L_0x001b:
            r3 = r2
            goto L_0x005a
        L_0x001d:
            r0 = move-exception
            r3 = r2
        L_0x001f:
            r2 = r1
            goto L_0x00ac
        L_0x0022:
            r3 = move-exception
            r4 = r3
            r3 = r2
            goto L_0x009e
        L_0x0027:
            java.lang.String r3 = "Cannot read thumbnail from inputstream without mark/reset support"
            android.util.Log.d(r0, r3)     // Catch:{ Exception -> 0x0022, all -> 0x001d }
            Y1.H.d(r1)
            return r2
        L_0x0030:
            java.lang.String r1 = r11.f5096a     // Catch:{ Exception -> 0x0040, all -> 0x003c }
            if (r1 == 0) goto L_0x0045
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0040, all -> 0x003c }
            java.lang.String r3 = r11.f5096a     // Catch:{ Exception -> 0x0040, all -> 0x003c }
            r1.<init>(r3)     // Catch:{ Exception -> 0x0040, all -> 0x003c }
            goto L_0x001b
        L_0x003c:
            r0 = move-exception
            r3 = r2
            goto L_0x00ac
        L_0x0040:
            r3 = move-exception
            r1 = r2
            r4 = r3
            r3 = r1
            goto L_0x009e
        L_0x0045:
            java.io.FileDescriptor r1 = r11.f5097b     // Catch:{ Exception -> 0x0040, all -> 0x003c }
            java.io.FileDescriptor r1 = e0.C0409h.b(r1)     // Catch:{ Exception -> 0x0040, all -> 0x003c }
            int r3 = android.system.OsConstants.SEEK_SET     // Catch:{ Exception -> 0x009a, all -> 0x0097 }
            r4 = 0
            e0.C0409h.c(r1, r4, r3)     // Catch:{ Exception -> 0x009a, all -> 0x0097 }
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ Exception -> 0x009a, all -> 0x0097 }
            r3.<init>(r1)     // Catch:{ Exception -> 0x009a, all -> 0x0097 }
            r10 = r3
            r3 = r1
            r1 = r10
        L_0x005a:
            int r4 = r11.f5106l     // Catch:{ Exception -> 0x0089 }
            int r5 = r11.f5110p     // Catch:{ Exception -> 0x0089 }
            int r4 = r4 + r5
            long r4 = (long) r4     // Catch:{ Exception -> 0x0089 }
            long r4 = r1.skip(r4)     // Catch:{ Exception -> 0x0089 }
            int r6 = r11.f5106l     // Catch:{ Exception -> 0x0089 }
            int r7 = r11.f5110p     // Catch:{ Exception -> 0x0089 }
            int r6 = r6 + r7
            long r6 = (long) r6
            java.lang.String r8 = "Corrupted image"
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 != 0) goto L_0x0091
            int r4 = r11.f5107m     // Catch:{ Exception -> 0x0089 }
            byte[] r4 = new byte[r4]     // Catch:{ Exception -> 0x0089 }
            int r5 = r1.read(r4)     // Catch:{ Exception -> 0x0089 }
            int r6 = r11.f5107m     // Catch:{ Exception -> 0x0089 }
            if (r5 != r6) goto L_0x008b
            r11.f5108n = r4     // Catch:{ Exception -> 0x0089 }
            Y1.H.d(r1)
            if (r3 == 0) goto L_0x0086
            Y1.H.c(r3)
        L_0x0086:
            return r4
        L_0x0087:
            r0 = move-exception
            goto L_0x001f
        L_0x0089:
            r4 = move-exception
            goto L_0x009e
        L_0x008b:
            java.io.IOException r4 = new java.io.IOException     // Catch:{ Exception -> 0x0089 }
            r4.<init>(r8)     // Catch:{ Exception -> 0x0089 }
            throw r4     // Catch:{ Exception -> 0x0089 }
        L_0x0091:
            java.io.IOException r4 = new java.io.IOException     // Catch:{ Exception -> 0x0089 }
            r4.<init>(r8)     // Catch:{ Exception -> 0x0089 }
            throw r4     // Catch:{ Exception -> 0x0089 }
        L_0x0097:
            r0 = move-exception
            r3 = r1
            goto L_0x00ac
        L_0x009a:
            r3 = move-exception
            r4 = r3
            r3 = r1
            r1 = r2
        L_0x009e:
            java.lang.String r5 = "Encountered exception while getting thumbnail"
            android.util.Log.d(r0, r5, r4)     // Catch:{ all -> 0x0087 }
            Y1.H.d(r1)
            if (r3 == 0) goto L_0x00ab
            Y1.H.c(r3)
        L_0x00ab:
            return r2
        L_0x00ac:
            Y1.H.d(r2)
            if (r3 == 0) goto L_0x00b4
            Y1.H.c(r3)
        L_0x00b4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C0404c.p():byte[]");
    }

    public final void q(C0403b bVar) {
        if (f5090u) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.setByteOrder(ByteOrder.LITTLE_ENDIAN);
        bVar.skipFully(f5065J.length);
        int readInt = bVar.readInt() + 8;
        byte[] bArr = f5066K;
        bVar.skipFully(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) == 4) {
                    int readInt2 = bVar.readInt();
                    int i2 = length + 8;
                    if (Arrays.equals(f5067L, bArr2)) {
                        byte[] bArr3 = new byte[readInt2];
                        if (bVar.read(bArr3) == readInt2) {
                            this.f5110p = i2;
                            A(bArr3, 0);
                            H(new C0403b(bArr3));
                            return;
                        }
                        throw new IOException("Failed to read given length for given PNG chunk type: " + H.a(bArr2));
                    }
                    if (readInt2 % 2 == 1) {
                        readInt2++;
                    }
                    length = i2 + readInt2;
                    if (length != readInt) {
                        if (length <= readInt) {
                            bVar.skipFully(readInt2);
                        } else {
                            throw new IOException("Encountered WebP file with invalid chunk size");
                        }
                    } else {
                        return;
                    }
                } else {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public void resetOrientation() {
        setAttribute("Orientation", Integer.toString(1));
    }

    public void rotate(int i2) {
        if (i2 % 90 == 0) {
            int e2 = e();
            Integer valueOf = Integer.valueOf(e2);
            List list = f5091v;
            int i3 = 0;
            if (list.contains(valueOf)) {
                int indexOf = ((i2 / 90) + list.indexOf(Integer.valueOf(e2))) % 4;
                if (indexOf < 0) {
                    i3 = 4;
                }
                i3 = ((Integer) list.get(indexOf + i3)).intValue();
            } else {
                Integer valueOf2 = Integer.valueOf(e2);
                List list2 = f5092w;
                if (list2.contains(valueOf2)) {
                    int indexOf2 = ((i2 / 90) + list2.indexOf(Integer.valueOf(e2))) % 4;
                    if (indexOf2 < 0) {
                        i3 = 4;
                    }
                    i3 = ((Integer) list2.get(indexOf2 + i3)).intValue();
                }
            }
            setAttribute("Orientation", Integer.toString(i3));
            return;
        }
        throw new IllegalArgumentException("degree should be a multiple of 90");
    }

    public final void s(C0403b bVar, HashMap hashMap) {
        C0405d dVar = (C0405d) hashMap.get("JPEGInterchangeFormat");
        C0405d dVar2 = (C0405d) hashMap.get("JPEGInterchangeFormatLength");
        if (dVar != null && dVar2 != null) {
            int h2 = dVar.h(this.h);
            int h3 = dVar2.h(this.h);
            if (this.f5099d == 7) {
                h2 += this.f5111q;
            }
            if (h2 > 0 && h3 > 0) {
                this.f5103i = true;
                if (this.f5096a == null && this.f5098c == null && this.f5097b == null) {
                    byte[] bArr = new byte[h3];
                    bVar.skip((long) h2);
                    bVar.read(bArr);
                    this.f5108n = bArr;
                }
                this.f5106l = h2;
                this.f5107m = h3;
            }
            if (f5090u) {
                Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + h2 + ", length: " + h3);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v4, resolved type: java.io.BufferedInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: java.io.BufferedInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v7, resolved type: java.io.BufferedInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: java.io.BufferedOutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v13, resolved type: java.io.BufferedInputStream} */
    /* JADX WARNING: type inference failed for: r9v8, types: [java.io.OutputStream, java.io.Closeable, java.io.FileOutputStream] */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x009c, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x009d, code lost:
        r12 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00ea, code lost:
        r2 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00eb, code lost:
        r11 = null;
        r9 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x00ed, code lost:
        r2 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00ee, code lost:
        r10 = null;
        r11 = null;
        r12 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x00fa, code lost:
        e0.C0409h.c(r14.f5097b, 0, android.system.OsConstants.SEEK_SET);
        r4 = new java.io.FileOutputStream(r14.f5097b);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0110, code lost:
        r4 = new java.io.FileOutputStream(r14.f5096a);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0152  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x009c A[Catch:{ Exception -> 0x00a0, all -> 0x009c }, ExcHandler: all (th java.lang.Throwable), Splitter:B:41:0x008b] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x00fa A[Catch:{ Exception -> 0x010d, all -> 0x010a }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0110 A[Catch:{ Exception -> 0x010d, all -> 0x010a }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void saveAttributes() {
        /*
            r14 = this;
            java.lang.String r0 = "Failed to save new file. Original file is stored in "
            int r1 = r14.f5099d
            r2 = 14
            r3 = 13
            r4 = 4
            if (r1 == r4) goto L_0x0018
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            goto L_0x0018
        L_0x0010:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats."
            r0.<init>(r1)
            throw r0
        L_0x0018:
            java.io.FileDescriptor r1 = r14.f5097b
            if (r1 != 0) goto L_0x0029
            java.lang.String r1 = r14.f5096a
            if (r1 == 0) goto L_0x0021
            goto L_0x0029
        L_0x0021:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "ExifInterface does not support saving attributes for the current input."
            r0.<init>(r1)
            throw r0
        L_0x0029:
            boolean r1 = r14.f5103i
            if (r1 == 0) goto L_0x003e
            boolean r1 = r14.f5104j
            if (r1 == 0) goto L_0x003e
            boolean r1 = r14.f5105k
            if (r1 == 0) goto L_0x0036
            goto L_0x003e
        L_0x0036:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips"
            r0.<init>(r1)
            throw r0
        L_0x003e:
            int r1 = r14.f5109o
            r5 = 6
            r6 = 0
            if (r1 == r5) goto L_0x004a
            r5 = 7
            if (r1 != r5) goto L_0x0048
            goto L_0x004a
        L_0x0048:
            r1 = r6
            goto L_0x004e
        L_0x004a:
            byte[] r1 = r14.p()
        L_0x004e:
            r14.f5108n = r1
            java.lang.String r1 = "temp"
            java.lang.String r5 = "tmp"
            java.io.File r1 = java.io.File.createTempFile(r1, r5)     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            java.lang.String r5 = r14.f5096a     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            r7 = 0
            if (r5 == 0) goto L_0x006e
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            java.lang.String r9 = r14.f5096a     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            r5.<init>(r9)     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            goto L_0x007c
        L_0x0066:
            r0 = move-exception
            r9 = r6
            goto L_0x016b
        L_0x006a:
            r0 = move-exception
            r9 = r6
            goto L_0x0162
        L_0x006e:
            java.io.FileDescriptor r5 = r14.f5097b     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            int r9 = android.system.OsConstants.SEEK_SET     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            e0.C0409h.c(r5, r7, r9)     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            java.io.FileDescriptor r9 = r14.f5097b     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
            r5.<init>(r9)     // Catch:{ Exception -> 0x006a, all -> 0x0066 }
        L_0x007c:
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x015f, all -> 0x015c }
            r9.<init>(r1)     // Catch:{ Exception -> 0x015f, all -> 0x015c }
            Y1.H.g(r5, r9)     // Catch:{ Exception -> 0x0159, all -> 0x0156 }
            Y1.H.d(r5)
            Y1.H.d(r9)
            r5 = 0
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch:{ Exception -> 0x00ed, all -> 0x009c }
            r9.<init>(r1)     // Catch:{ Exception -> 0x00ed, all -> 0x009c }
            java.lang.String r10 = r14.f5096a     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            if (r10 == 0) goto L_0x00a6
            java.io.FileOutputStream r10 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            java.lang.String r11 = r14.f5096a     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            r10.<init>(r11)     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            goto L_0x00b4
        L_0x009c:
            r0 = move-exception
            r12 = r6
            goto L_0x014a
        L_0x00a0:
            r2 = move-exception
            r10 = r6
            r11 = r10
        L_0x00a3:
            r12 = r11
        L_0x00a4:
            r6 = r9
            goto L_0x00f1
        L_0x00a6:
            java.io.FileDescriptor r10 = r14.f5097b     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            int r11 = android.system.OsConstants.SEEK_SET     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            e0.C0409h.c(r10, r7, r11)     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            java.io.FileOutputStream r10 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            java.io.FileDescriptor r11 = r14.f5097b     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
            r10.<init>(r11)     // Catch:{ Exception -> 0x00a0, all -> 0x009c }
        L_0x00b4:
            java.io.BufferedInputStream r11 = new java.io.BufferedInputStream     // Catch:{ Exception -> 0x00ea, all -> 0x009c }
            r11.<init>(r9)     // Catch:{ Exception -> 0x00ea, all -> 0x009c }
            java.io.BufferedOutputStream r12 = new java.io.BufferedOutputStream     // Catch:{ Exception -> 0x00e7, all -> 0x00e4 }
            r12.<init>(r10)     // Catch:{ Exception -> 0x00e7, all -> 0x00e4 }
            int r13 = r14.f5099d     // Catch:{ Exception -> 0x00e2 }
            if (r13 != r4) goto L_0x00c9
            r14.E(r11, r12)     // Catch:{ Exception -> 0x00e2 }
            goto L_0x00d4
        L_0x00c6:
            r6 = r11
            goto L_0x014a
        L_0x00c9:
            if (r13 != r3) goto L_0x00cf
            r14.F(r11, r12)     // Catch:{ Exception -> 0x00e2 }
            goto L_0x00d4
        L_0x00cf:
            if (r13 != r2) goto L_0x00d4
            r14.G(r11, r12)     // Catch:{ Exception -> 0x00e2 }
        L_0x00d4:
            Y1.H.d(r11)
            Y1.H.d(r12)
            r1.delete()
            r14.f5108n = r6
            return
        L_0x00e0:
            r0 = move-exception
            goto L_0x00c6
        L_0x00e2:
            r2 = move-exception
            goto L_0x00a4
        L_0x00e4:
            r0 = move-exception
            r12 = r6
            goto L_0x00c6
        L_0x00e7:
            r2 = move-exception
            r12 = r6
            goto L_0x00a4
        L_0x00ea:
            r2 = move-exception
            r11 = r6
            goto L_0x00a3
        L_0x00ed:
            r2 = move-exception
            r10 = r6
            r11 = r10
            r12 = r11
        L_0x00f1:
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ Exception -> 0x012b }
            r3.<init>(r1)     // Catch:{ Exception -> 0x012b }
            java.lang.String r4 = r14.f5096a     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            if (r4 != 0) goto L_0x0110
            java.io.FileDescriptor r4 = r14.f5097b     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            int r6 = android.system.OsConstants.SEEK_SET     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            e0.C0409h.c(r4, r7, r6)     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            java.io.FileDescriptor r6 = r14.f5097b     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            r4.<init>(r6)     // Catch:{ Exception -> 0x010d, all -> 0x010a }
        L_0x0108:
            r10 = r4
            goto L_0x0118
        L_0x010a:
            r0 = move-exception
            r6 = r3
            goto L_0x0143
        L_0x010d:
            r2 = move-exception
            r6 = r3
            goto L_0x012c
        L_0x0110:
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            java.lang.String r6 = r14.f5096a     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            r4.<init>(r6)     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            goto L_0x0108
        L_0x0118:
            Y1.H.g(r3, r10)     // Catch:{ Exception -> 0x010d, all -> 0x010a }
            Y1.H.d(r3)     // Catch:{ all -> 0x00e0 }
            Y1.H.d(r10)     // Catch:{ all -> 0x00e0 }
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x00e0 }
            java.lang.String r3 = "Failed to save new file"
            r0.<init>(r3, r2)     // Catch:{ all -> 0x00e0 }
            throw r0     // Catch:{ all -> 0x00e0 }
        L_0x0129:
            r0 = move-exception
            goto L_0x0143
        L_0x012b:
            r2 = move-exception
        L_0x012c:
            r5 = 1
            java.io.IOException r3 = new java.io.IOException     // Catch:{ all -> 0x0129 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0129 }
            r4.<init>(r0)     // Catch:{ all -> 0x0129 }
            java.lang.String r0 = r1.getAbsolutePath()     // Catch:{ all -> 0x0129 }
            r4.append(r0)     // Catch:{ all -> 0x0129 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x0129 }
            r3.<init>(r0, r2)     // Catch:{ all -> 0x0129 }
            throw r3     // Catch:{ all -> 0x0129 }
        L_0x0143:
            Y1.H.d(r6)     // Catch:{ all -> 0x00e0 }
            Y1.H.d(r10)     // Catch:{ all -> 0x00e0 }
            throw r0     // Catch:{ all -> 0x00e0 }
        L_0x014a:
            Y1.H.d(r6)
            Y1.H.d(r12)
            if (r5 != 0) goto L_0x0155
            r1.delete()
        L_0x0155:
            throw r0
        L_0x0156:
            r0 = move-exception
        L_0x0157:
            r6 = r5
            goto L_0x016b
        L_0x0159:
            r0 = move-exception
        L_0x015a:
            r6 = r5
            goto L_0x0162
        L_0x015c:
            r0 = move-exception
            r9 = r6
            goto L_0x0157
        L_0x015f:
            r0 = move-exception
            r9 = r6
            goto L_0x015a
        L_0x0162:
            java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x016a }
            java.lang.String r2 = "Failed to copy original file to temp file"
            r1.<init>(r2, r0)     // Catch:{ all -> 0x016a }
            throw r1     // Catch:{ all -> 0x016a }
        L_0x016a:
            r0 = move-exception
        L_0x016b:
            Y1.H.d(r6)
            Y1.H.d(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C0404c.saveAttributes():void");
    }

    public void setAltitude(double d3) {
        String str;
        if (d3 >= 0.0d) {
            str = "0";
        } else {
            str = "1";
        }
        setAttribute("GPSAltitude", new C0407f(Math.abs(d3)).toString());
        setAttribute("GPSAltitudeRef", str);
    }

    public void setAttribute(String str, String str2) {
        int i2;
        C0406e eVar;
        C0405d dVar;
        String str3;
        String str4 = str;
        String str5 = str2;
        int i3 = 1;
        if (str4 != null) {
            if (("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) && str5 != null) {
                boolean find = f5088h0.matcher(str5).find();
                boolean find2 = f5089i0.matcher(str5).find();
                if (str5.length() != 19 || (!find && !find2)) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + str5);
                    return;
                } else if (find2) {
                    str5 = str5.replaceAll("-", ":");
                }
            }
            boolean equals = "ISOSpeedRatings".equals(str4);
            boolean z2 = f5090u;
            if (equals) {
                if (z2) {
                    Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
                }
                str4 = "PhotographicSensitivity";
            }
            int i4 = 2;
            if (str5 != null && f5082b0.contains(str4)) {
                if (str4.equals("GPSTimeStamp")) {
                    Matcher matcher = f5087g0.matcher(str5);
                    if (!matcher.find()) {
                        Log.w("ExifInterface", "Invalid value for " + str4 + " : " + str5);
                        return;
                    }
                    str5 = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
                } else {
                    try {
                        str5 = new C0407f(Double.parseDouble(str5)).toString();
                    } catch (NumberFormatException unused) {
                        Log.w("ExifInterface", "Invalid value for " + str4 + " : " + str5);
                        return;
                    }
                }
            }
            int i5 = 0;
            while (i5 < f5078X.length) {
                if ((i5 != 4 || this.f5103i) && (eVar = (C0406e) f5081a0[i5].get(str4)) != null) {
                    HashMap[] hashMapArr = this.f5101f;
                    if (str5 != null) {
                        Pair r2 = r(str5);
                        int intValue = ((Integer) r2.first).intValue();
                        int i6 = -1;
                        int i7 = eVar.f5123c;
                        if (!(i7 == intValue || i7 == ((Integer) r2.second).intValue())) {
                            int i8 = eVar.f5124d;
                            if (i8 != -1 && (i8 == ((Integer) r2.first).intValue() || i8 == ((Integer) r2.second).intValue())) {
                                i7 = i8;
                            } else if (!(i7 == i3 || i7 == 7 || i7 == i4)) {
                                if (z2) {
                                    StringBuilder sb = new StringBuilder("Given tag (");
                                    sb.append(str4);
                                    sb.append(") value didn't match with one of expected formats: ");
                                    String[] strArr = f5074T;
                                    sb.append(strArr[i7]);
                                    String str6 = "";
                                    if (i8 == -1) {
                                        str3 = str6;
                                    } else {
                                        str3 = ", " + strArr[i8];
                                    }
                                    sb.append(str3);
                                    sb.append(" (guess: ");
                                    sb.append(strArr[((Integer) r2.first).intValue()]);
                                    if (((Integer) r2.second).intValue() != -1) {
                                        str6 = ", " + strArr[((Integer) r2.second).intValue()];
                                    }
                                    sb.append(str6);
                                    sb.append(")");
                                    Log.d("ExifInterface", sb.toString());
                                }
                            }
                        }
                        int[] iArr = f5075U;
                        switch (i7) {
                            case 1:
                                i2 = i5;
                                HashMap hashMap = hashMapArr[i2];
                                if (str5.length() == 1) {
                                    if (str5.charAt(0) >= '0' && str5.charAt(0) <= '1') {
                                        dVar = new C0405d(new byte[]{(byte) (str5.charAt(0) - '0')}, 1, 1);
                                        hashMap.put(str4, dVar);
                                        continue;
                                    }
                                }
                                byte[] bytes = str5.getBytes(f5084d0);
                                dVar = new C0405d(bytes, 1, bytes.length);
                                hashMap.put(str4, dVar);
                                continue;
                            case 2:
                            case 7:
                                i2 = i5;
                                hashMapArr[i2].put(str4, C0405d.a(str5));
                                break;
                            case 3:
                                i2 = i5;
                                String[] split = str5.split(",", -1);
                                int[] iArr2 = new int[split.length];
                                for (int i9 = 0; i9 < split.length; i9++) {
                                    iArr2[i9] = Integer.parseInt(split[i9]);
                                }
                                hashMapArr[i2].put(str4, C0405d.f(iArr2, this.h));
                                break;
                            case 4:
                                i2 = i5;
                                String[] split2 = str5.split(",", -1);
                                long[] jArr = new long[split2.length];
                                for (int i10 = 0; i10 < split2.length; i10++) {
                                    jArr[i10] = Long.parseLong(split2[i10]);
                                }
                                hashMapArr[i2].put(str4, C0405d.c(jArr, this.h));
                                break;
                            case 5:
                                i2 = i5;
                                int i11 = -1;
                                String[] split3 = str5.split(",", -1);
                                C0407f[] fVarArr = new C0407f[split3.length];
                                int i12 = 0;
                                while (i12 < split3.length) {
                                    String[] split4 = split3[i12].split("/", i11);
                                    fVarArr[i12] = new C0407f((long) Double.parseDouble(split4[0]), (long) Double.parseDouble(split4[1]));
                                    i12++;
                                    i11 = -1;
                                }
                                hashMapArr[i2].put(str4, C0405d.d(fVarArr, this.h));
                                break;
                            case 9:
                                i2 = i5;
                                int[] iArr3 = iArr;
                                String[] split5 = str5.split(",", -1);
                                int length = split5.length;
                                int[] iArr4 = new int[length];
                                for (int i13 = 0; i13 < split5.length; i13++) {
                                    iArr4[i13] = Integer.parseInt(split5[i13]);
                                }
                                HashMap hashMap2 = hashMapArr[i2];
                                ByteOrder byteOrder = this.h;
                                ByteBuffer wrap = ByteBuffer.wrap(new byte[(iArr3[9] * length)]);
                                wrap.order(byteOrder);
                                for (int i14 = 0; i14 < length; i14++) {
                                    wrap.putInt(iArr4[i14]);
                                }
                                hashMap2.put(str4, new C0405d(wrap.array(), 9, length));
                                break;
                            case 10:
                                String[] split6 = str5.split(",", -1);
                                int length2 = split6.length;
                                C0407f[] fVarArr2 = new C0407f[length2];
                                int i15 = 0;
                                while (i15 < split6.length) {
                                    String[] split7 = split6[i15].split("/", i6);
                                    C0407f[] fVarArr3 = fVarArr2;
                                    fVarArr3[i15] = new C0407f((long) Double.parseDouble(split7[0]), (long) Double.parseDouble(split7[1]));
                                    i15++;
                                    i5 = i5;
                                    fVarArr2 = fVarArr3;
                                    iArr = iArr;
                                    i6 = -1;
                                }
                                i2 = i5;
                                C0407f[] fVarArr4 = fVarArr2;
                                HashMap hashMap3 = hashMapArr[i2];
                                ByteOrder byteOrder2 = this.h;
                                ByteBuffer wrap2 = ByteBuffer.wrap(new byte[(iArr[10] * length2)]);
                                wrap2.order(byteOrder2);
                                for (int i16 = 0; i16 < length2; i16++) {
                                    C0407f fVar = fVarArr4[i16];
                                    wrap2.putInt((int) fVar.f5125a);
                                    wrap2.putInt((int) fVar.f5126b);
                                }
                                hashMap3.put(str4, new C0405d(wrap2.array(), 10, length2));
                                break;
                            case 12:
                                String[] split8 = str5.split(",", -1);
                                int length3 = split8.length;
                                double[] dArr = new double[length3];
                                for (int i17 = 0; i17 < split8.length; i17 += i3) {
                                    dArr[i17] = Double.parseDouble(split8[i17]);
                                }
                                HashMap hashMap4 = hashMapArr[i5];
                                ByteOrder byteOrder3 = this.h;
                                ByteBuffer wrap3 = ByteBuffer.wrap(new byte[(iArr[12] * length3)]);
                                wrap3.order(byteOrder3);
                                for (int i18 = 0; i18 < length3; i18 += i3) {
                                    wrap3.putDouble(dArr[i18]);
                                }
                                hashMap4.put(str4, new C0405d(wrap3.array(), 12, length3));
                                break;
                            default:
                                if (z2) {
                                    Log.d("ExifInterface", "Data format isn't one of expected formats: " + i7);
                                    break;
                                }
                                break;
                        }
                    } else {
                        hashMapArr[i5].remove(str4);
                    }
                }
                i2 = i5;
                i5 = i2 + 1;
                i3 = 1;
                i4 = 2;
            }
            return;
        }
        throw new NullPointerException("tag shouldn't be null");
    }

    public void setDateTime(Long l2) {
        if (l2 == null) {
            throw new NullPointerException("Timestamp should not be null.");
        } else if (l2.longValue() >= 0) {
            String l3 = Long.toString(l2.longValue() % 1000);
            for (int length = l3.length(); length < 3; length++) {
                l3 = "0" + l3;
            }
            setAttribute("DateTime", f5073S.format(new Date(l2.longValue())));
            setAttribute("SubSecTime", l3);
        } else {
            throw new IllegalArgumentException("Timestamp should a positive value.");
        }
    }

    public void setGpsInfo(Location location) {
        if (location != null) {
            setAttribute("GPSProcessingMethod", location.getProvider());
            setLatLong(location.getLatitude(), location.getLongitude());
            setAltitude(location.getAltitude());
            setAttribute("GPSSpeedRef", "K");
            setAttribute("GPSSpeed", new C0407f((double) ((location.getSpeed() * ((float) TimeUnit.HOURS.toSeconds(1))) / 1000.0f)).toString());
            String[] split = f5073S.format(new Date(location.getTime())).split("\\s+", -1);
            setAttribute("GPSDateStamp", split[0]);
            setAttribute("GPSTimeStamp", split[1]);
        }
    }

    public void setLatLong(double d3, double d4) {
        String str;
        String str2;
        if (d3 < -90.0d || d3 > 90.0d || Double.isNaN(d3)) {
            throw new IllegalArgumentException("Latitude value " + d3 + " is not valid.");
        } else if (d4 < -180.0d || d4 > 180.0d || Double.isNaN(d4)) {
            throw new IllegalArgumentException("Longitude value " + d4 + " is not valid.");
        } else {
            if (d3 >= 0.0d) {
                str = "N";
            } else {
                str = "S";
            }
            setAttribute("GPSLatitudeRef", str);
            setAttribute("GPSLatitude", b(Math.abs(d3)));
            if (d4 >= 0.0d) {
                str2 = "E";
            } else {
                str2 = "W";
            }
            setAttribute("GPSLongitudeRef", str2);
            setAttribute("GPSLongitude", b(Math.abs(d4)));
        }
    }

    public final void t(String str) {
        if (str != null) {
            FileInputStream fileInputStream = null;
            this.f5098c = null;
            this.f5096a = str;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    if (u(fileInputStream2.getFD())) {
                        this.f5097b = fileInputStream2.getFD();
                    } else {
                        this.f5097b = null;
                    }
                    w(fileInputStream2);
                    H.d(fileInputStream2);
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    H.d(fileInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                H.d(fileInputStream);
                throw th;
            }
        } else {
            throw new NullPointerException("filename cannot be null");
        }
    }

    public final boolean v(HashMap hashMap) {
        C0405d dVar = (C0405d) hashMap.get("ImageLength");
        C0405d dVar2 = (C0405d) hashMap.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        int h2 = dVar.h(this.h);
        int h3 = dVar2.h(this.h);
        if (h2 > 512 || h3 > 512) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w(java.io.InputStream r9) {
        /*
            r8 = this;
            boolean r0 = f5090u
            r1 = 0
            r2 = 0
        L_0x0004:
            e0.e[][] r3 = f5078X     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            int r3 = r3.length     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            if (r2 >= r3) goto L_0x001e
            java.util.HashMap[] r3 = r8.f5101f     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            r4.<init>()     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            r3[r2] = r4     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            int r2 = r2 + 1
            goto L_0x0004
        L_0x0015:
            r9 = move-exception
            goto L_0x00a4
        L_0x0018:
            r9 = move-exception
            goto L_0x009a
        L_0x001b:
            r9 = move-exception
            goto L_0x009a
        L_0x001e:
            boolean r2 = r8.f5100e
            if (r2 != 0) goto L_0x0030
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            r4 = 5000(0x1388, float:7.006E-42)
            r3.<init>(r9, r4)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            int r9 = r8.i(r3)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            r8.f5099d = r9     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            r9 = r3
        L_0x0030:
            int r3 = r8.f5099d     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            r4 = 14
            r5 = 13
            r6 = 9
            r7 = 4
            if (r3 == r7) goto L_0x0073
            if (r3 == r6) goto L_0x0073
            if (r3 == r5) goto L_0x0073
            if (r3 != r4) goto L_0x0042
            goto L_0x0073
        L_0x0042:
            e0.g r1 = new e0.g     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            r1.<init>((java.io.InputStream) r9)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            if (r2 == 0) goto L_0x004d
            r8.o(r1)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            goto L_0x0069
        L_0x004d:
            int r9 = r8.f5099d     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            r2 = 12
            if (r9 != r2) goto L_0x0057
            r8.g(r1)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            goto L_0x0069
        L_0x0057:
            r2 = 7
            if (r9 != r2) goto L_0x005e
            r8.j(r1)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            goto L_0x0069
        L_0x005e:
            r2 = 10
            if (r9 != r2) goto L_0x0066
            r8.n(r1)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            goto L_0x0069
        L_0x0066:
            r8.m(r1)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
        L_0x0069:
            int r9 = r8.f5110p     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            long r2 = (long) r9     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            r1.seek(r2)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            r8.H(r1)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            goto L_0x0091
        L_0x0073:
            e0.b r2 = new e0.b     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            r2.<init>((java.io.InputStream) r9)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            int r9 = r8.f5099d     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            if (r9 != r7) goto L_0x0080
            r8.h(r2, r1, r1)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            goto L_0x0091
        L_0x0080:
            if (r9 != r5) goto L_0x0086
            r8.k(r2)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            goto L_0x0091
        L_0x0086:
            if (r9 != r6) goto L_0x008c
            r8.l(r2)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
            goto L_0x0091
        L_0x008c:
            if (r9 != r4) goto L_0x0091
            r8.q(r2)     // Catch:{ IOException -> 0x001b, UnsupportedOperationException -> 0x0018 }
        L_0x0091:
            r8.a()
            if (r0 == 0) goto L_0x00b5
            r8.y()
            return
        L_0x009a:
            if (r0 == 0) goto L_0x00ad
            java.lang.String r1 = "ExifInterface"
            java.lang.String r2 = "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface."
            android.util.Log.w(r1, r2, r9)     // Catch:{ all -> 0x0015 }
            goto L_0x00ad
        L_0x00a4:
            r8.a()
            if (r0 == 0) goto L_0x00ac
            r8.y()
        L_0x00ac:
            throw r9
        L_0x00ad:
            r8.a()
            if (r0 == 0) goto L_0x00b5
            r8.y()
        L_0x00b5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C0404c.w(java.io.InputStream):void");
    }

    public final void x(C0408g gVar) {
        ByteOrder z2 = z(gVar);
        this.h = z2;
        gVar.setByteOrder(z2);
        int readUnsignedShort = gVar.readUnsignedShort();
        int i2 = this.f5099d;
        if (i2 == 7 || i2 == 10 || readUnsignedShort == 42) {
            int readInt = gVar.readInt();
            if (readInt >= 8) {
                int i3 = readInt - 8;
                if (i3 > 0) {
                    gVar.skipFully(i3);
                    return;
                }
                return;
            }
            throw new IOException(c.h(readInt, "Invalid first Ifd offset: "));
        }
        throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
    }

    public final void y() {
        int i2 = 0;
        while (true) {
            HashMap[] hashMapArr = this.f5101f;
            if (i2 < hashMapArr.length) {
                Log.d("ExifInterface", "The size of tag group[" + i2 + "]: " + hashMapArr[i2].size());
                for (Map.Entry entry : hashMapArr[i2].entrySet()) {
                    C0405d dVar = (C0405d) entry.getValue();
                    Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + dVar.toString() + ", tagValue: '" + dVar.i(this.h) + "'");
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public C0404c(String str) {
        C0406e[][] eVarArr = f5078X;
        this.f5101f = new HashMap[eVarArr.length];
        this.f5102g = new HashSet(eVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            t(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0053  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0404c(java.io.FileDescriptor r5) {
        /*
            r4 = this;
            r4.<init>()
            e0.e[][] r0 = f5078X
            int r1 = r0.length
            java.util.HashMap[] r1 = new java.util.HashMap[r1]
            r4.f5101f = r1
            java.util.HashSet r1 = new java.util.HashSet
            int r0 = r0.length
            r1.<init>(r0)
            r4.f5102g = r1
            java.nio.ByteOrder r0 = java.nio.ByteOrder.BIG_ENDIAN
            r4.h = r0
            if (r5 == 0) goto L_0x0057
            r0 = 0
            r4.f5098c = r0
            r4.f5096a = r0
            boolean r1 = u(r5)
            if (r1 == 0) goto L_0x0034
            r4.f5097b = r5
            java.io.FileDescriptor r5 = e0.C0409h.b(r5)     // Catch:{ Exception -> 0x002b }
            r1 = 1
            goto L_0x0037
        L_0x002b:
            r5 = move-exception
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Failed to duplicate file descriptor"
            r0.<init>(r1, r5)
            throw r0
        L_0x0034:
            r4.f5097b = r0
            r1 = 0
        L_0x0037:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ all -> 0x004a }
            r2.<init>(r5)     // Catch:{ all -> 0x004a }
            r4.w(r2)     // Catch:{ all -> 0x0048 }
            Y1.H.d(r2)
            if (r1 == 0) goto L_0x0047
            Y1.H.c(r5)
        L_0x0047:
            return
        L_0x0048:
            r0 = move-exception
            goto L_0x004e
        L_0x004a:
            r2 = move-exception
            r3 = r2
            r2 = r0
            r0 = r3
        L_0x004e:
            Y1.H.d(r2)
            if (r1 == 0) goto L_0x0056
            Y1.H.c(r5)
        L_0x0056:
            throw r0
        L_0x0057:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r0 = "fileDescriptor cannot be null"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C0404c.<init>(java.io.FileDescriptor):void");
    }

    public C0404c(InputStream inputStream) {
        this(inputStream, 0);
    }

    public C0404c(InputStream inputStream, int i2) {
        C0406e[][] eVarArr = f5078X;
        this.f5101f = new HashMap[eVarArr.length];
        this.f5102g = new HashSet(eVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f5096a = null;
            if (i2 == 1) {
                byte[] bArr = f5085e0;
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, bArr.length);
                bufferedInputStream.mark(bArr.length);
                byte[] bArr2 = new byte[bArr.length];
                bufferedInputStream.read(bArr2);
                bufferedInputStream.reset();
                for (int i3 = 0; i3 < bArr.length; i3++) {
                    if (bArr2[i3] != bArr[i3]) {
                        Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                        return;
                    }
                }
                this.f5100e = true;
                this.f5098c = null;
                this.f5097b = null;
                inputStream = bufferedInputStream;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.f5098c = (AssetManager.AssetInputStream) inputStream;
                this.f5097b = null;
            } else {
                if (inputStream instanceof FileInputStream) {
                    FileInputStream fileInputStream = (FileInputStream) inputStream;
                    if (u(fileInputStream.getFD())) {
                        this.f5098c = null;
                        this.f5097b = fileInputStream.getFD();
                    }
                }
                this.f5098c = null;
                this.f5097b = null;
            }
            w(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }
}
