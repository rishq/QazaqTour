package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k1b {
    public static final byte[] A;
    public static final byte[] B;
    public static final byte[] C;
    public static final byte[] D;
    public static final byte[] E;
    public static final byte[] F;
    public static final byte[] G;
    public static final byte[] H;
    public static final byte[] I;
    public static final byte[] J;
    public static final byte[] K;
    public static final byte[] L;
    public static final byte[] M;
    public static final byte[] N;
    public static final byte[] O;
    public static final byte[] P;
    public static final byte[] Q;
    public static final SimpleDateFormat R;
    public static final SimpleDateFormat S;
    public static final String[] T;
    public static final int[] U;
    public static final byte[] V;
    public static final h1b W;
    public static final h1b[][] X;
    public static final h1b[] Y;
    public static final HashMap[] Z;
    public static final HashMap[] a0;
    public static final Set b0;
    public static final HashMap c0;
    public static final Charset d0;
    public static final byte[] e0;
    public static final byte[] f0;
    public static final Pattern g0;
    public static final Pattern h0;
    public static final Pattern i0;
    public static final Pattern j0;
    public static final boolean v = Log.isLoggable("ExifInterface", 3);
    public static final int[] w;
    public static final int[] x;
    public static final byte[] y;
    public static final byte[] z;
    public String a;
    public FileDescriptor b;
    public AssetManager.AssetInputStream c;
    public int d;
    public final boolean e;
    public final HashMap[] f;
    public final HashSet g;
    public ByteOrder h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public byte[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public g1b t;
    public boolean u;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        w = new int[]{8, 8, 8};
        x = new int[]{8};
        y = new byte[]{-1, -40, -1};
        z = new byte[]{102, 116, 121, 112};
        A = new byte[]{109, 105, 102, 49};
        B = new byte[]{104, 101, 105, 99};
        C = new byte[]{97, 118, 105, 102};
        D = new byte[]{97, 118, 105, 115};
        E = new byte[]{79, 76, 89, 77, 80, 0};
        F = new byte[]{79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
        G = new byte[]{-119, 80, 78, 71, HttpConstants.CR, 10, 26, 10};
        H = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
        I = new byte[]{82, 73, 70, 70};
        J = new byte[]{87, 69, 66, 80};
        K = new byte[]{69, 88, 73, 70};
        L = new byte[]{-99, 1, 42};
        M = "VP8X".getBytes(Charset.defaultCharset());
        N = "VP8L".getBytes(Charset.defaultCharset());
        O = "VP8 ".getBytes(Charset.defaultCharset());
        P = "ANIM".getBytes(Charset.defaultCharset());
        Q = "ANMF".getBytes(Charset.defaultCharset());
        T = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        U = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        V = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        h1b[] h1bVarArr = {new h1b("NewSubfileType", 254, 4), new h1b("SubfileType", 255, 4), new h1b("ImageWidth", 256, 3, 4), new h1b("ImageLength", 257, 3, 4), new h1b("BitsPerSample", 258, 3), new h1b("Compression", 259, 3), new h1b("PhotometricInterpretation", 262, 3), new h1b("ImageDescription", 270, 2), new h1b("Make", 271, 2), new h1b("Model", 272, 2), new h1b("StripOffsets", 273, 3, 4), new h1b("Orientation", 274, 3), new h1b("SamplesPerPixel", 277, 3), new h1b("RowsPerStrip", 278, 3, 4), new h1b("StripByteCounts", 279, 3, 4), new h1b("XResolution", 282, 5), new h1b("YResolution", 283, 5), new h1b("PlanarConfiguration", 284, 3), new h1b("ResolutionUnit", 296, 3), new h1b("TransferFunction", 301, 3), new h1b("Software", 305, 2), new h1b("DateTime", 306, 2), new h1b("Artist", 315, 2), new h1b("WhitePoint", 318, 5), new h1b("PrimaryChromaticities", 319, 5), new h1b("SubIFDPointer", 330, 4), new h1b("JPEGInterchangeFormat", 513, 4), new h1b("JPEGInterchangeFormatLength", SyslogConstants.SYSLOG_PORT, 4), new h1b("YCbCrCoefficients", 529, 5), new h1b("YCbCrSubSampling", 530, 3), new h1b("YCbCrPositioning", 531, 3), new h1b("ReferenceBlackWhite", 532, 5), new h1b("Copyright", 33432, 2), new h1b("ExifIFDPointer", 34665, 4), new h1b("GPSInfoIFDPointer", 34853, 4), new h1b("SensorTopBorder", 4, 4), new h1b("SensorLeftBorder", 5, 4), new h1b("SensorBottomBorder", 6, 4), new h1b("SensorRightBorder", 7, 4), new h1b("ISO", 23, 3), new h1b("JpgFromRaw", 46, 7), new h1b("Xmp", 700, 1)};
        h1b[] h1bVarArr2 = {new h1b("ExposureTime", 33434, 5), new h1b("FNumber", 33437, 5), new h1b("ExposureProgram", 34850, 3), new h1b("SpectralSensitivity", 34852, 2), new h1b("PhotographicSensitivity", 34855, 3), new h1b("OECF", 34856, 7), new h1b("SensitivityType", 34864, 3), new h1b("StandardOutputSensitivity", 34865, 4), new h1b("RecommendedExposureIndex", 34866, 4), new h1b("ISOSpeed", 34867, 4), new h1b("ISOSpeedLatitudeyyy", 34868, 4), new h1b("ISOSpeedLatitudezzz", 34869, 4), new h1b("ExifVersion", 36864, 2), new h1b("DateTimeOriginal", 36867, 2), new h1b("DateTimeDigitized", 36868, 2), new h1b("OffsetTime", 36880, 2), new h1b("OffsetTimeOriginal", 36881, 2), new h1b("OffsetTimeDigitized", 36882, 2), new h1b("ComponentsConfiguration", 37121, 7), new h1b("CompressedBitsPerPixel", 37122, 5), new h1b("ShutterSpeedValue", 37377, 10), new h1b("ApertureValue", 37378, 5), new h1b("BrightnessValue", 37379, 10), new h1b("ExposureBiasValue", 37380, 10), new h1b("MaxApertureValue", 37381, 5), new h1b("SubjectDistance", 37382, 5), new h1b("MeteringMode", 37383, 3), new h1b("LightSource", 37384, 3), new h1b("Flash", 37385, 3), new h1b("FocalLength", 37386, 5), new h1b("SubjectArea", 37396, 3), new h1b("MakerNote", 37500, 7), new h1b("UserComment", 37510, 7), new h1b("SubSecTime", 37520, 2), new h1b("SubSecTimeOriginal", 37521, 2), new h1b("SubSecTimeDigitized", 37522, 2), new h1b("FlashpixVersion", 40960, 7), new h1b("ColorSpace", 40961, 3), new h1b("PixelXDimension", 40962, 3, 4), new h1b("PixelYDimension", 40963, 3, 4), new h1b("RelatedSoundFile", 40964, 2), new h1b("InteroperabilityIFDPointer", 40965, 4), new h1b("FlashEnergy", 41483, 5), new h1b("SpatialFrequencyResponse", 41484, 7), new h1b("FocalPlaneXResolution", 41486, 5), new h1b("FocalPlaneYResolution", 41487, 5), new h1b("FocalPlaneResolutionUnit", 41488, 3), new h1b("SubjectLocation", 41492, 3), new h1b("ExposureIndex", 41493, 5), new h1b("SensingMethod", 41495, 3), new h1b("FileSource", 41728, 7), new h1b("SceneType", 41729, 7), new h1b("CFAPattern", 41730, 7), new h1b("CustomRendered", 41985, 3), new h1b("ExposureMode", 41986, 3), new h1b("WhiteBalance", 41987, 3), new h1b("DigitalZoomRatio", 41988, 5), new h1b("FocalLengthIn35mmFilm", 41989, 3), new h1b("SceneCaptureType", 41990, 3), new h1b("GainControl", 41991, 3), new h1b("Contrast", 41992, 3), new h1b("Saturation", 41993, 3), new h1b("Sharpness", 41994, 3), new h1b("DeviceSettingDescription", 41995, 7), new h1b("SubjectDistanceRange", 41996, 3), new h1b("ImageUniqueID", 42016, 2), new h1b("CameraOwnerName", 42032, 2), new h1b("BodySerialNumber", 42033, 2), new h1b("LensSpecification", 42034, 5), new h1b("LensMake", 42035, 2), new h1b("LensModel", 42036, 2), new h1b("Gamma", 42240, 5), new h1b("DNGVersion", 50706, 1), new h1b("DefaultCropSize", 50720, 3, 4)};
        h1b[] h1bVarArr3 = {new h1b("GPSVersionID", 0, 1), new h1b("GPSLatitudeRef", 1, 2), new h1b("GPSLatitude", 2, 5, 10), new h1b("GPSLongitudeRef", 3, 2), new h1b("GPSLongitude", 4, 5, 10), new h1b("GPSAltitudeRef", 5, 1), new h1b("GPSAltitude", 6, 5), new h1b("GPSTimeStamp", 7, 5), new h1b("GPSSatellites", 8, 2), new h1b("GPSStatus", 9, 2), new h1b("GPSMeasureMode", 10, 2), new h1b("GPSDOP", 11, 5), new h1b("GPSSpeedRef", 12, 2), new h1b("GPSSpeed", 13, 5), new h1b("GPSTrackRef", 14, 2), new h1b("GPSTrack", 15, 5), new h1b("GPSImgDirectionRef", 16, 2), new h1b("GPSImgDirection", 17, 5), new h1b("GPSMapDatum", 18, 2), new h1b("GPSDestLatitudeRef", 19, 2), new h1b("GPSDestLatitude", 20, 5), new h1b("GPSDestLongitudeRef", 21, 2), new h1b("GPSDestLongitude", 22, 5), new h1b("GPSDestBearingRef", 23, 2), new h1b("GPSDestBearing", 24, 5), new h1b("GPSDestDistanceRef", 25, 2), new h1b("GPSDestDistance", 26, 5), new h1b("GPSProcessingMethod", 27, 7), new h1b("GPSAreaInformation", 28, 7), new h1b("GPSDateStamp", 29, 2), new h1b("GPSDifferential", 30, 3), new h1b("GPSHPositioningError", 31, 5)};
        h1b[] h1bVarArr4 = {new h1b("InteroperabilityIndex", 1, 2)};
        h1b[] h1bVarArr5 = {new h1b("NewSubfileType", 254, 4), new h1b("SubfileType", 255, 4), new h1b("ThumbnailImageWidth", 256, 3, 4), new h1b("ThumbnailImageLength", 257, 3, 4), new h1b("BitsPerSample", 258, 3), new h1b("Compression", 259, 3), new h1b("PhotometricInterpretation", 262, 3), new h1b("ImageDescription", 270, 2), new h1b("Make", 271, 2), new h1b("Model", 272, 2), new h1b("StripOffsets", 273, 3, 4), new h1b("ThumbnailOrientation", 274, 3), new h1b("SamplesPerPixel", 277, 3), new h1b("RowsPerStrip", 278, 3, 4), new h1b("StripByteCounts", 279, 3, 4), new h1b("XResolution", 282, 5), new h1b("YResolution", 283, 5), new h1b("PlanarConfiguration", 284, 3), new h1b("ResolutionUnit", 296, 3), new h1b("TransferFunction", 301, 3), new h1b("Software", 305, 2), new h1b("DateTime", 306, 2), new h1b("Artist", 315, 2), new h1b("WhitePoint", 318, 5), new h1b("PrimaryChromaticities", 319, 5), new h1b("SubIFDPointer", 330, 4), new h1b("JPEGInterchangeFormat", 513, 4), new h1b("JPEGInterchangeFormatLength", SyslogConstants.SYSLOG_PORT, 4), new h1b("YCbCrCoefficients", 529, 5), new h1b("YCbCrSubSampling", 530, 3), new h1b("YCbCrPositioning", 531, 3), new h1b("ReferenceBlackWhite", 532, 5), new h1b("Copyright", 33432, 2), new h1b("ExifIFDPointer", 34665, 4), new h1b("GPSInfoIFDPointer", 34853, 4), new h1b("DNGVersion", 50706, 1), new h1b("DefaultCropSize", 50720, 3, 4)};
        W = new h1b("StripOffsets", 273, 3);
        X = new h1b[][]{h1bVarArr, h1bVarArr2, h1bVarArr3, h1bVarArr4, h1bVarArr5, h1bVarArr, new h1b[]{new h1b("ThumbnailImage", 256, 7), new h1b("CameraSettingsIFDPointer", 8224, 4), new h1b("ImageProcessingIFDPointer", 8256, 4)}, new h1b[]{new h1b("PreviewImageStart", 257, 4), new h1b("PreviewImageLength", 258, 4)}, new h1b[]{new h1b("AspectFrame", 4371, 3)}, new h1b[]{new h1b("ColorSpace", 55, 3)}};
        Y = new h1b[]{new h1b("SubIFDPointer", 330, 4), new h1b("ExifIFDPointer", 34665, 4), new h1b("GPSInfoIFDPointer", 34853, 4), new h1b("InteroperabilityIFDPointer", 40965, 4), new h1b("CameraSettingsIFDPointer", 8224, 1), new h1b("ImageProcessingIFDPointer", 8256, 1)};
        Z = new HashMap[10];
        a0 = new HashMap[10];
        b0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        c0 = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        d0 = charsetForName;
        e0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        R = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        S = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            h1b[][] h1bVarArr6 = X;
            if (i >= h1bVarArr6.length) {
                HashMap map = c0;
                h1b[] h1bVarArr7 = Y;
                map.put(Integer.valueOf(h1bVarArr7[0].a), 5);
                map.put(Integer.valueOf(h1bVarArr7[1].a), 1);
                map.put(Integer.valueOf(h1bVarArr7[2].a), 2);
                map.put(Integer.valueOf(h1bVarArr7[3].a), 3);
                map.put(Integer.valueOf(h1bVarArr7[4].a), 7);
                map.put(Integer.valueOf(h1bVarArr7[5].a), 8);
                g0 = Pattern.compile(".*[1-9].*");
                h0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                i0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                j0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            Z[i] = new HashMap();
            a0[i] = new HashMap();
            for (h1b h1bVar : h1bVarArr6[i]) {
                Z[i].put(Integer.valueOf(h1bVar.a), h1bVar);
                a0[i].put(h1bVar.b, h1bVar);
            }
            i++;
        }
    }

    public k1b(InputStream inputStream) throws IOException {
        h1b[][] h1bVarArr = X;
        this.f = new HashMap[h1bVarArr.length];
        this.g = new HashSet(h1bVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        this.a = null;
        this.e = false;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.c = (AssetManager.AssetInputStream) inputStream;
            this.b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.c = null;
                this.b = fileInputStream.getFD();
            } catch (Exception unused) {
                if (v) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                this.c = null;
                this.b = null;
            }
        } else {
            this.c = null;
            this.b = null;
        }
        x(inputStream);
    }

    public static ByteOrder A(e1b e1bVar) throws IOException {
        short s = e1bVar.readShort();
        boolean z2 = v;
        if (s == 18761) {
            if (z2) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s != 19789) {
            i1f.t(Integer.toHexString(s), "Invalid byte order: ");
            return null;
        }
        if (z2) {
            Log.d("ExifInterface", "readExifSegment: Byte Align MM");
        }
        return ByteOrder.BIG_ENDIAN;
    }

    public static String b(double d) {
        long j = (long) d;
        double d2 = d - j;
        long j2 = (long) (d2 * 60.0d);
        long jRound = Math.round((d2 - (j2 / 60.0d)) * 3600.0d * 1.0E7d);
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        sb.append("/1,");
        sb.append(j2);
        return hza.c(jRound, "/1,", "/10000000", sb);
    }

    public static double c(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d2 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d3 = ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d) + (d2 / 60.0d) + d;
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d3;
            }
            return -d3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static Pair t(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairT = t(strArrSplit[0]);
            if (((Integer) pairT.first).intValue() == 2) {
                return pairT;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair pairT2 = t(strArrSplit[i]);
                int iIntValue = (((Integer) pairT2.first).equals(pairT.first) || ((Integer) pairT2.second).equals(pairT.first)) ? ((Integer) pairT.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairT.second).intValue() == -1 || !(((Integer) pairT2.first).equals(pairT.second) || ((Integer) pairT2.second).equals(pairT.second))) ? -1 : ((Integer) pairT.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairT = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairT = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairT;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j = Long.parseLong(str);
                    if (j < 0 || j > 65535) {
                        return j < 0 ? new Pair(9, -1) : new Pair(4, -1);
                    }
                    return new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j2 >= 0 && j3 >= 0) {
                    if (j2 <= 2147483647L && j3 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public final void B(int i, byte[] bArr) throws IOException {
        j1b j1bVar = new j1b(bArr);
        y(j1bVar);
        C(j1bVar, i);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0210  */
    /* JADX WARN: Code duplicated, block: B:103:0x0214  */
    /* JADX WARN: Code duplicated, block: B:108:0x0221  */
    /* JADX WARN: Code duplicated, block: B:109:0x0226  */
    /* JADX WARN: Code duplicated, block: B:110:0x0232  */
    /* JADX WARN: Code duplicated, block: B:112:0x0239  */
    /* JADX WARN: Code duplicated, block: B:115:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0299  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:132:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:134:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:137:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:139:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:148:0x0328  */
    /* JADX WARN: Code duplicated, block: B:175:0x032b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0158  */
    /* JADX WARN: Code duplicated, block: B:74:0x0160  */
    /* JADX WARN: Code duplicated, block: B:76:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0181  */
    /* JADX WARN: Code duplicated, block: B:82:0x018b  */
    /* JADX WARN: Code duplicated, block: B:83:0x018d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0191  */
    /* JADX WARN: Code duplicated, block: B:86:0x0194  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0206  */
    /* JADX WARN: Code duplicated, block: B:97:0x0209  */
    /* JADX WARN: Code duplicated, block: B:99:0x020c  */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x02a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0166, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01eb, please report this as an issue */
    public final void C(j1b j1bVar, int i) throws IOException {
        HashMap[] mapArr;
        long j;
        long j2;
        boolean z2;
        int i2;
        long j3;
        Integer num;
        HashSet hashSet;
        long j4;
        String str;
        int unsignedShort;
        long j5;
        String strI;
        int i3;
        int i4 = j1bVar.c;
        int i5 = j1bVar.f;
        Integer numValueOf = Integer.valueOf(i4);
        HashSet hashSet2 = this.g;
        hashSet2.add(numValueOf);
        short s = j1bVar.readShort();
        boolean z3 = v;
        if (z3) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s));
        }
        if (s <= 0) {
            return;
        }
        short s2 = 0;
        while (true) {
            mapArr = this.f;
            if (s2 >= s) {
                break;
            }
            int unsignedShort2 = j1bVar.readUnsignedShort();
            int unsignedShort3 = j1bVar.readUnsignedShort();
            int i6 = j1bVar.readInt();
            long j6 = ((long) j1bVar.c) + 4;
            short s3 = s;
            h1b h1bVar = (h1b) Z[i].get(Integer.valueOf(unsignedShort2));
            if (z3) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), h1bVar != null ? h1bVar.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i6)));
            }
            if (h1bVar != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = U;
                    if (unsignedShort3 < iArr.length) {
                        byte b = h1bVar.c;
                        if (b == 7 || unsignedShort3 == 7 || b == unsignedShort3 || (i2 = h1bVar.d) == unsignedShort3 || (((b == 4 || i2 == 4) && unsignedShort3 == 3) || (((b == 9 || i2 == 9) && unsignedShort3 == 8) || ((b == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = b;
                            }
                            j = j6;
                            j2 = ((long) i6) * ((long) iArr[unsignedShort3]);
                            if (j2 < 0 || j2 > 2147483647L) {
                                if (z3 != 0) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i6);
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else if (z3 != 0) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + T[unsignedShort3] + ") is unexpected for tag: " + h1bVar.b);
                        }
                    }
                    if (z2) {
                        j3 = j;
                        if (j2 > 4) {
                            i3 = j1bVar.readInt();
                            if (z3 != 0) {
                                Log.d("ExifInterface", "seek to data offset: " + i3);
                            }
                            if (this.d == 7) {
                                if ("MakerNote".equals(h1bVar.b)) {
                                    this.q = i3;
                                } else if (i != 6 && "ThumbnailImage".equals(h1bVar.b)) {
                                    this.r = i3;
                                    this.s = i6;
                                    g1b g1bVarF = g1b.f(6, this.h);
                                    g1b g1bVarC = g1b.c(this.r, this.h);
                                    g1b g1bVarC2 = g1b.c(this.s, this.h);
                                    mapArr[4].put("Compression", g1bVarF);
                                    mapArr[4].put("JPEGInterchangeFormat", g1bVarC);
                                    mapArr[4].put("JPEGInterchangeFormatLength", g1bVarC2);
                                }
                            }
                            j1bVar.b(i3);
                        } else {
                            j3 = j3;
                            unsignedShort2 = unsignedShort2;
                            h1bVar = h1bVar;
                        }
                        num = (Integer) c0.get(Integer.valueOf(unsignedShort2));
                        if (z3 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j5 = ((long) j1bVar.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = j1bVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = j1bVar.readInt();
                                } else {
                                    j5 = -1;
                                }
                                if (z3 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), h1bVar.b));
                                }
                                if (j5 > 0 || (i5 != -1 && j5 >= i5)) {
                                    hashSet = hashSet2;
                                    if (z3 != 0) {
                                        strI = d6e.i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i5 != -1) {
                                            strI = strI + " (total length: " + i5 + ")";
                                        }
                                        Log.d("ExifInterface", strI);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j5))) {
                                        j1bVar.b(j5);
                                        C(j1bVar, num.intValue());
                                    } else if (z3 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j5 + ")");
                                    }
                                }
                                j1bVar.b(j3);
                            } else {
                                unsignedShort = j1bVar.readUnsignedShort();
                            }
                            j5 = unsignedShort;
                            if (z3 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), h1bVar.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strI = d6e.i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strI = strI + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strI);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strI = d6e.i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strI = strI + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strI);
                                }
                            }
                            j1bVar.b(j3);
                        } else {
                            hashSet = hashSet2;
                            j4 = j3;
                            int i7 = j1bVar.c + this.p;
                            byte[] bArr = new byte[(int) j2];
                            j1bVar.readFully(bArr);
                            g1b g1bVar = new g1b(unsignedShort3, i7, i6, bArr);
                            HashMap map = mapArr[i];
                            str = h1bVar.b;
                            map.put(str, g1bVar);
                            if ("DNGVersion".equals(str)) {
                                this.d = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && g1bVar.j(this.h).contains("PENTAX")) || ("Compression".equals(str) && g1bVar.i(this.h) == 65535)) {
                                this.d = 8;
                            }
                            if (j1bVar.c != j4) {
                                j1bVar.b(j4);
                            }
                        }
                    } else {
                        j1bVar.b(j);
                        hashSet = hashSet2;
                    }
                    s2 = (short) (s2 + 1);
                    hashSet2 = hashSet;
                    s = s3;
                    z3 = z3;
                }
                j = j6;
                if (z3 != 0) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j2 = 0;
                z2 = false;
                if (z2) {
                    j1bVar.b(j);
                    hashSet = hashSet2;
                } else {
                    j3 = j;
                    if (j2 > 4) {
                        i3 = j1bVar.readInt();
                        if (z3 != 0) {
                            Log.d("ExifInterface", "seek to data offset: " + i3);
                        }
                        if (this.d == 7) {
                            if ("MakerNote".equals(h1bVar.b)) {
                                this.q = i3;
                            } else if (i != 6) {
                            }
                        }
                        j1bVar.b(i3);
                    } else {
                        j3 = j3;
                        unsignedShort2 = unsignedShort2;
                        h1bVar = h1bVar;
                    }
                    num = (Integer) c0.get(Integer.valueOf(unsignedShort2));
                    if (z3 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j5 = ((long) j1bVar.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = j1bVar.readInt();
                            } else {
                                unsignedShort = j1bVar.readShort();
                            }
                            if (z3 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), h1bVar.b));
                            }
                            if (j5 > 0) {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strI = d6e.i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strI = strI + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strI);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z3 != 0) {
                                    strI = d6e.i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i5 != -1) {
                                        strI = strI + " (total length: " + i5 + ")";
                                    }
                                    Log.d("ExifInterface", strI);
                                }
                            }
                            j1bVar.b(j3);
                        } else {
                            unsignedShort = j1bVar.readUnsignedShort();
                        }
                        j5 = unsignedShort;
                        if (z3 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), h1bVar.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strI = d6e.i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strI = strI + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strI);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strI = d6e.i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strI = strI + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strI);
                            }
                        }
                        j1bVar.b(j3);
                    } else {
                        hashSet = hashSet2;
                        j4 = j3;
                        int i8 = j1bVar.c + this.p;
                        byte[] bArr2 = new byte[(int) j2];
                        j1bVar.readFully(bArr2);
                        g1b g1bVar2 = new g1b(unsignedShort3, i8, i6, bArr2);
                        HashMap map2 = mapArr[i];
                        str = h1bVar.b;
                        map2.put(str, g1bVar2);
                        if ("DNGVersion".equals(str)) {
                            this.d = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.d = 8;
                        if (j1bVar.c != j4) {
                            j1bVar.b(j4);
                        }
                    }
                }
                s2 = (short) (s2 + 1);
                hashSet2 = hashSet;
                s = s3;
                z3 = z3;
            } else if (z3) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            j = j6;
            j2 = 0;
            z2 = false;
            if (z2) {
                j1bVar.b(j);
                hashSet = hashSet2;
            } else {
                j3 = j;
                if (j2 > 4) {
                    i3 = j1bVar.readInt();
                    if (z3 != 0) {
                        Log.d("ExifInterface", "seek to data offset: " + i3);
                    }
                    if (this.d == 7) {
                        if ("MakerNote".equals(h1bVar.b)) {
                            this.q = i3;
                        } else if (i != 6) {
                        }
                    }
                    j1bVar.b(i3);
                } else {
                    j3 = j3;
                    unsignedShort2 = unsignedShort2;
                    h1bVar = h1bVar;
                }
                num = (Integer) c0.get(Integer.valueOf(unsignedShort2));
                if (z3 != 0) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j2);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j5 = ((long) j1bVar.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = j1bVar.readInt();
                        } else {
                            unsignedShort = j1bVar.readShort();
                        }
                        if (z3 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), h1bVar.b));
                        }
                        if (j5 > 0) {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strI = d6e.i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strI = strI + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strI);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z3 != 0) {
                                strI = d6e.i(j5, "Skip jump into the IFD since its offset is invalid: ");
                                if (i5 != -1) {
                                    strI = strI + " (total length: " + i5 + ")";
                                }
                                Log.d("ExifInterface", strI);
                            }
                        }
                        j1bVar.b(j3);
                    } else {
                        unsignedShort = j1bVar.readUnsignedShort();
                    }
                    j5 = unsignedShort;
                    if (z3 != 0) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j5), h1bVar.b));
                    }
                    if (j5 > 0) {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strI = d6e.i(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strI = strI + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", strI);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z3 != 0) {
                            strI = d6e.i(j5, "Skip jump into the IFD since its offset is invalid: ");
                            if (i5 != -1) {
                                strI = strI + " (total length: " + i5 + ")";
                            }
                            Log.d("ExifInterface", strI);
                        }
                    }
                    j1bVar.b(j3);
                } else {
                    hashSet = hashSet2;
                    j4 = j3;
                    int i9 = j1bVar.c + this.p;
                    byte[] bArr3 = new byte[(int) j2];
                    j1bVar.readFully(bArr3);
                    g1b g1bVar3 = new g1b(unsignedShort3, i9, i6, bArr3);
                    HashMap map3 = mapArr[i];
                    str = h1bVar.b;
                    map3.put(str, g1bVar3);
                    if ("DNGVersion".equals(str)) {
                        this.d = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.d = 8;
                    if (j1bVar.c != j4) {
                        j1bVar.b(j4);
                    }
                }
            }
            s2 = (short) (s2 + 1);
            hashSet2 = hashSet;
            s = s3;
            z3 = z3;
        }
        HashSet hashSet3 = hashSet2;
        boolean z4 = z3;
        int i10 = j1bVar.readInt();
        if (z4) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i10)));
        }
        long j7 = i10;
        if (j7 <= 0) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i10);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i10))) {
            if (z4) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i10);
                return;
            }
            return;
        }
        j1bVar.b(j7);
        if (mapArr[4].isEmpty()) {
            C(j1bVar, 4);
        } else if (mapArr[5].isEmpty()) {
            C(j1bVar, 5);
        }
    }

    public final void D(String str) {
        for (int i = 0; i < X.length; i++) {
            this.f[i].remove(str);
        }
    }

    public final void E(int i, String str, String str2) {
        HashMap[] mapArr = this.f;
        if (mapArr[i].isEmpty() || mapArr[i].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i];
        map.put(str2, (g1b) map.get(str));
        mapArr[i].remove(str);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014b  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3 A[Catch: all -> 0x00fc, Exception -> 0x00ff, TryCatch #15 {Exception -> 0x00ff, all -> 0x00fc, blocks: (B:79:0x00ef, B:81:0x00f3, B:88:0x0111, B:87:0x0102), top: B:134:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0102 A[Catch: all -> 0x00fc, Exception -> 0x00ff, TryCatch #15 {Exception -> 0x00ff, all -> 0x00fc, blocks: (B:79:0x00ef, B:81:0x00f3, B:88:0x0111, B:87:0x0102), top: B:134:0x00ef }] */
    public final void F() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        FileInputStream fileInputStream2;
        FileOutputStream fileOutputStream3;
        Object obj;
        int i = this.d;
        if (i != 4 && i != 13 && i != 14) {
            k530.n("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
            return;
        }
        if (this.b == null && this.a == null) {
            k530.n("ExifInterface does not support saving attributes for the current input.");
            return;
        }
        if (this.i && this.j && !this.k) {
            k530.n("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
            return;
        }
        int i2 = this.o;
        Closeable closeable = null;
        this.n = (i2 == 6 || i2 == 7) ? r() : null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.a != null) {
                fileInputStream = new FileInputStream(this.a);
            } else {
                Os.lseek(this.b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    nat.H(fileInputStream, fileOutputStream);
                    nat.E(fileInputStream);
                    nat.E(fileOutputStream);
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (this.a != null) {
                                        fileOutputStream2 = new FileOutputStream(this.a);
                                    } else {
                                        Os.lseek(this.b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream2 = new FileOutputStream(this.b);
                                    }
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                            try {
                                                int i3 = this.d;
                                                if (i3 == 4) {
                                                    G(bufferedInputStream, bufferedOutputStream);
                                                } else if (i3 == 13) {
                                                    H(bufferedInputStream, bufferedOutputStream);
                                                } else if (i3 == 14) {
                                                    I(bufferedInputStream, bufferedOutputStream);
                                                }
                                                nat.E(bufferedInputStream);
                                                nat.E(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                this.n = null;
                                            } catch (Exception e) {
                                                e = e;
                                                closeable = fileInputStream3;
                                                try {
                                                    try {
                                                        fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                        try {
                                                            if (this.a != null) {
                                                                fileOutputStream3 = new FileOutputStream(this.a);
                                                            } else {
                                                                Os.lseek(this.b, 0L, OsConstants.SEEK_SET);
                                                                fileOutputStream3 = new FileOutputStream(this.b);
                                                            }
                                                            fileOutputStream2 = fileOutputStream3;
                                                            nat.H(fileInputStream2, fileOutputStream2);
                                                            nat.E(fileInputStream2);
                                                            nat.E(fileOutputStream2);
                                                            throw new IOException("Failed to save new file", e);
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            closeable = fileInputStream2;
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            closeable = fileInputStream2;
                                                            nat.E(closeable);
                                                            nat.E(fileOutputStream2);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                    }
                                                } catch (Exception e3) {
                                                    e = e3;
                                                }
                                            }
                                        } catch (Exception e4) {
                                            e = e4;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            closeable = bufferedInputStream;
                                            nat.E(closeable);
                                            nat.E(0);
                                            if (0 == 0) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        obj = null;
                                        closeable = fileInputStream3;
                                        fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                        if (this.a != null) {
                                            fileOutputStream3 = new FileOutputStream(this.a);
                                        } else {
                                            Os.lseek(this.b, 0L, OsConstants.SEEK_SET);
                                            fileOutputStream3 = new FileOutputStream(this.b);
                                        }
                                        fileOutputStream2 = fileOutputStream3;
                                        nat.H(fileInputStream2, fileOutputStream2);
                                        nat.E(fileInputStream2);
                                        nat.E(fileOutputStream2);
                                        throw new IOException("Failed to save new file", e);
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    fileOutputStream2 = null;
                                    obj = null;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            nat.E(closeable);
                            nat.E(0);
                            if (0 == 0) {
                                fileCreateTempFile.delete();
                            }
                            throw th;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        fileOutputStream2 = null;
                    }
                } catch (Exception e8) {
                    e = e8;
                    closeable = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th6) {
                        th = th6;
                        nat.E(closeable);
                        nat.E(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    closeable = fileInputStream;
                    nat.E(closeable);
                    nat.E(fileOutputStream);
                    throw th;
                }
            } catch (Exception e9) {
                e = e9;
                fileOutputStream = null;
            } catch (Throwable th8) {
                th = th8;
                fileOutputStream = null;
            }
        } catch (Exception e10) {
            e = e10;
            fileOutputStream = null;
        } catch (Throwable th9) {
            th = th9;
            fileOutputStream = null;
        }
    }

    public final void G(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws IOException {
        byte b;
        byte[] bArr;
        if (v) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        e1b e1bVar = new e1b(bufferedInputStream);
        f1b f1bVar = new f1b(bufferedOutputStream, ByteOrder.BIG_ENDIAN);
        if (e1bVar.readByte() != -1) {
            k530.n("Invalid marker");
            return;
        }
        f1bVar.b(-1);
        if (e1bVar.readByte() != -40) {
            k530.n("Invalid marker");
            return;
        }
        f1bVar.b(-40);
        f1bVar.b(-1);
        f1bVar.b(-31);
        this.p = R(f1bVar);
        g1b g1bVar = this.t;
        byte[] bArr2 = f0;
        if (g1bVar != null) {
            f1bVar.write(-1);
            f1bVar.b(-31);
            f1bVar.e(bArr2.length + 2 + this.t.d.length);
            f1bVar.write(bArr2);
            f1bVar.write(this.t.d);
            this.u = true;
        }
        byte[] bArr3 = new byte[4096];
        while (e1bVar.readByte() == -1) {
            do {
                b = e1bVar.readByte();
            } while (b == -1);
            if (b == -39 || b == -38) {
                f1bVar.b(-1);
                f1bVar.b(b);
                nat.H(e1bVar, f1bVar);
                return;
            }
            if (b != -31) {
                f1bVar.b(-1);
                f1bVar.b(b);
                int unsignedShort = e1bVar.readUnsignedShort();
                f1bVar.e(unsignedShort);
                int i = unsignedShort - 2;
                if (i < 0) {
                    k530.n("Invalid length");
                    return;
                }
                while (i > 0) {
                    int i2 = e1bVar.read(bArr3, 0, Math.min(i, 4096));
                    if (i2 < 0) {
                        break;
                    }
                    f1bVar.write(bArr3, 0, i2);
                    i -= i2;
                }
            } else {
                int unsignedShort2 = e1bVar.readUnsignedShort();
                int length = unsignedShort2 - 2;
                if (length < 0) {
                    k530.n("Invalid length");
                    return;
                }
                int length2 = bArr2.length;
                byte[] bArr4 = e0;
                if (length >= length2) {
                    bArr = new byte[bArr2.length];
                } else {
                    bArr = length >= bArr4.length ? new byte[bArr4.length] : null;
                }
                if (bArr != null) {
                    e1bVar.readFully(bArr);
                    if (nat.T(bArr, bArr4) || nat.T(bArr, bArr2)) {
                        e1bVar.a(length - bArr.length);
                    }
                }
                f1bVar.b(-1);
                f1bVar.b(b);
                f1bVar.e(unsignedShort2);
                if (bArr != null) {
                    length -= bArr.length;
                    f1bVar.write(bArr);
                }
                while (length > 0) {
                    int i3 = e1bVar.read(bArr3, 0, Math.min(length, 4096));
                    if (i3 < 0) {
                        break;
                    }
                    f1bVar.write(bArr3, 0, i3);
                    length -= i3;
                }
            }
        }
        k530.n("Invalid marker");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0088 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0041 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0075 -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0041
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void H(java.io.BufferedInputStream r9, java.io.BufferedOutputStream r10) {
        /*
            r8 = this;
            boolean r0 = defpackage.k1b.v
            if (r0 == 0) goto L24
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "savePngAttributes starting with (inputStream: "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = ", outputStream: "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ExifInterface"
            android.util.Log.d(r1, r0)
        L24:
            e1b r0 = new e1b
            r0.<init>(r9)
            f1b r9 = new f1b
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            r9.<init>(r10, r1)
            byte[] r10 = defpackage.k1b.G
            int r10 = r10.length
            defpackage.nat.G(r0, r9, r10)
            g1b r10 = r8.t
            r1 = 1
            r2 = 0
            if (r10 != 0) goto L40
            boolean r10 = r8.u
            if (r10 == 0) goto L75
        L40:
            r10 = r1
        L41:
            if (r1 != 0) goto L4a
            if (r10 == 0) goto L46
            goto L4a
        L46:
            defpackage.nat.H(r0, r9)
            return
        L4a:
            int r3 = r0.readInt()
            int r4 = r0.readInt()
            r5 = 1229472850(0x49484452, float:820293.1)
            if (r4 != r5) goto L77
            r9.writeInt(r3)
            r9.writeInt(r4)
            int r3 = r3 + 4
            defpackage.nat.G(r0, r9, r3)
            int r3 = r8.p
            if (r3 != 0) goto L6a
            r8.S(r9)
            r1 = r2
        L6a:
            g1b r3 = r8.t
            if (r3 == 0) goto L41
            boolean r3 = r8.u
            if (r3 != 0) goto L41
            r8.T(r9)
        L75:
            r10 = r2
            goto L41
        L77:
            r5 = 1700284774(0x65584966, float:6.383657E22)
            if (r4 != r5) goto L88
            if (r1 == 0) goto L88
            r8.S(r9)
            int r3 = r3 + 4
            r0.a(r3)
            r1 = r2
            goto L41
        L88:
            r5 = 1767135348(0x69545874, float:1.6044374E25)
            if (r4 != r5) goto Lba
            byte[] r5 = defpackage.k1b.H
            int r6 = r5.length
            if (r3 < r6) goto Lba
            int r6 = r5.length
            byte[] r7 = new byte[r6]
            r0.readFully(r7)
            int r6 = r3 - r6
            int r6 = r6 + 4
            boolean r5 = java.util.Arrays.equals(r7, r5)
            if (r5 == 0) goto Lad
            g1b r10 = r8.t
            if (r10 == 0) goto La9
            r8.T(r9)
        La9:
            r0.a(r6)
            goto L75
        Lad:
            r9.writeInt(r3)
            r9.writeInt(r4)
            r9.write(r7)
            defpackage.nat.G(r0, r9, r6)
            goto L41
        Lba:
            r9.writeInt(r3)
            r9.writeInt(r4)
            int r3 = r3 + 4
            defpackage.nat.G(r0, r9, r3)
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k1b.H(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 6941. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void I(java.io.BufferedInputStream r23, java.io.BufferedOutputStream r24) {
        /*
            Method dump skipped, instruction units count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k1b.I(java.io.BufferedInputStream, java.io.BufferedOutputStream):void");
    }

    public final void J(double d) {
        String str = d >= 0.0d ? "0" : "1";
        K("GPSAltitude", i1b.b(Math.abs(d)).toString());
        K("GPSAltitudeRef", str);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:116:0x0257 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0259  */
    /* JADX WARN: Code duplicated, block: B:118:0x026c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0278 A[LOOP:1: B:119:0x0275->B:121:0x0278, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x0297 A[LOOP:2: B:123:0x0295->B:124:0x0297, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:129:0x02bf A[LOOP:3: B:127:0x02bc->B:129:0x02bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x0302 A[LOOP:4: B:131:0x0300->B:132:0x0302, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x0321  */
    /* JADX WARN: Code duplicated, block: B:137:0x0330 A[LOOP:5: B:135:0x032d->B:137:0x0330, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:140:0x034f A[LOOP:6: B:139:0x034d->B:140:0x034f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x0367  */
    /* JADX WARN: Code duplicated, block: B:145:0x0378 A[LOOP:7: B:143:0x0375->B:145:0x0378, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:147:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:150:0x03ba A[LOOP:8: B:148:0x03b7->B:150:0x03ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:152:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:155:0x03e0 A[LOOP:9: B:153:0x03dd->B:155:0x03e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:158:0x0403  */
    /* JADX WARN: Instruction removed from duplicated block: B:117:0x0259, please report this as an issue */
    public final void K(String str, String str2) {
        int i;
        h1b h1bVar;
        int[] iArr;
        HashMap[] mapArr;
        String[] strArrSplit;
        int[] iArr2;
        int i2;
        String[] strArrSplit2;
        long[] jArr;
        int i3;
        int i4;
        String[] strArrSplit3;
        i1b[] i1bVarArr;
        int i5;
        String[] strArrSplit4;
        int length;
        int[] iArr3;
        int i6;
        ByteBuffer byteBufferWrap;
        int i7;
        String[] strArrSplit5;
        int length2;
        i1b[] i1bVarArr2;
        int i8;
        ByteBuffer byteBufferWrap2;
        int i9;
        String[] strArrSplit6;
        int length3;
        double[] dArr;
        int i10;
        ByteBuffer byteBufferWrap3;
        int i11;
        char c;
        String str3 = str;
        String strReplaceAll = str2;
        if (str3 == null) {
            k530.j("tag shouldn't be null");
            return;
        }
        boolean zEquals = "ISOSpeedRatings".equals(str3);
        boolean z2 = v;
        if (zEquals) {
            if (z2) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str3 = "PhotographicSensitivity";
        }
        byte b = 2;
        byte b2 = 1;
        if (strReplaceAll != null) {
            if (b0.contains(str3) && !strReplaceAll.contains("/")) {
                try {
                    strReplaceAll = i1b.b(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
            } else if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = h0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else if ("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) {
                boolean zFind = i0.matcher(strReplaceAll).find();
                boolean zFind2 = j0.matcher(strReplaceAll).find();
                if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                    Log.w("ExifInterface", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ServerSentEventKt.COLON);
                }
            }
        }
        boolean zEquals2 = "Xmp".equals(str3);
        char c2 = '\f';
        int i12 = 9;
        int i13 = 4;
        HashMap[] mapArr2 = this.f;
        if (zEquals2) {
            boolean z3 = mapArr2[0].containsKey("Xmp") || mapArr2[5].containsKey("Xmp");
            int i14 = this.d;
            if (i14 != 4) {
                i = 0;
                c = (i14 == 9 || i14 == 15 || i14 == 12 || i14 == 13) ? (char) 2 : (char) 1;
            } else {
                i = 0;
                c = 3;
            }
            if ((c == 2 && (this.t != null || !z3)) || (c == 3 && !z3)) {
                this.t = strReplaceAll != null ? g1b.a(strReplaceAll) : null;
                return;
            }
        } else {
            i = 0;
        }
        int i15 = i;
        while (i15 < X.length) {
            if ((i15 != i13 || this.i) && (h1bVar = (h1b) a0[i15].get(str3)) != null) {
                int i16 = h1bVar.d;
                byte b3 = h1bVar.c;
                if (strReplaceAll == null) {
                    mapArr2[i15].remove(str3);
                } else {
                    Pair pairT = t(strReplaceAll);
                    int i17 = i12;
                    int i18 = -1;
                    if (b3 == ((Integer) pairT.first).intValue() || b3 == ((Integer) pairT.second).intValue()) {
                        i16 = b3;
                        iArr = U;
                        switch (i16) {
                            case 1:
                                mapArr = mapArr2;
                                mapArr[i15].put(str3, g1b.a(strReplaceAll));
                                continue;
                                continue;
                                continue;
                            case 2:
                            case 7:
                                mapArr = mapArr2;
                                mapArr[i15].put(str3, g1b.b(strReplaceAll));
                                continue;
                                continue;
                                continue;
                            case 3:
                                mapArr = mapArr2;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                while (i2 < strArrSplit.length) {
                                    iArr2[i2] = Integer.parseInt(strArrSplit[i2]);
                                }
                                mapArr[i15].put(str3, g1b.g(iArr2, this.h));
                                continue;
                                continue;
                                continue;
                            case 4:
                                mapArr = mapArr2;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i3 < strArrSplit2.length) {
                                    jArr[i3] = Long.parseLong(strArrSplit2[i3]);
                                }
                                mapArr[i15].put(str3, g1b.d(jArr, this.h));
                                continue;
                                continue;
                                continue;
                            case 5:
                                i4 = -1;
                                mapArr = mapArr2;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                i1bVarArr = new i1b[strArrSplit3.length];
                                i5 = i;
                                while (i5 < strArrSplit3.length) {
                                    String[] strArrSplit7 = strArrSplit3[i5].split("/", i4);
                                    i1bVarArr[i5] = new i1b((long) Double.parseDouble(strArrSplit7[i]), 0, (long) Double.parseDouble(strArrSplit7[b2]));
                                    i5++;
                                    i4 = -1;
                                }
                                mapArr[i15].put(str3, g1b.e(i1bVarArr, this.h));
                                continue;
                                continue;
                                continue;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z2) {
                                    Log.d("ExifInterface", "Data format isn't one of expected formats: " + i16);
                                }
                                break;
                            case 9:
                                mapArr = mapArr2;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                while (i6 < strArrSplit4.length) {
                                    iArr3[i6] = Integer.parseInt(strArrSplit4[i6]);
                                }
                                HashMap map = mapArr[i15];
                                ByteOrder byteOrder = this.h;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[i17] * length]);
                                byteBufferWrap.order(byteOrder);
                                while (i7 < length) {
                                    byteBufferWrap.putInt(iArr3[i7]);
                                }
                                map.put(str3, new g1b(byteBufferWrap.array(), i17, length));
                                continue;
                                continue;
                                continue;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                i1bVarArr2 = new i1b[length2];
                                i8 = i;
                                while (i8 < strArrSplit5.length) {
                                    String[] strArrSplit8 = strArrSplit5[i8].split("/", i18);
                                    i1bVarArr2[i8] = new i1b((long) Double.parseDouble(strArrSplit8[i]), 0, (long) Double.parseDouble(strArrSplit8[b2]));
                                    i8++;
                                    mapArr2 = mapArr2;
                                    i18 = -1;
                                }
                                mapArr = mapArr2;
                                HashMap map2 = mapArr[i15];
                                ByteOrder byteOrder2 = this.h;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                byteBufferWrap2.order(byteOrder2);
                                while (i9 < length2) {
                                    i1b i1bVar = i1bVarArr2[i9];
                                    byteBufferWrap2.putInt((int) i1bVar.a);
                                    byteBufferWrap2.putInt((int) i1bVar.b);
                                }
                                map2.put(str3, new g1b(byteBufferWrap2.array(), 10, length2));
                                continue;
                                continue;
                                continue;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                while (i10 < strArrSplit6.length) {
                                    dArr[i10] = Double.parseDouble(strArrSplit6[i10]);
                                }
                                HashMap map3 = mapArr2[i15];
                                ByteOrder byteOrder3 = this.h;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[c2] * length3]);
                                byteBufferWrap3.order(byteOrder3);
                                i11 = i;
                                while (i11 < length3) {
                                    int i19 = i11;
                                    byteBufferWrap3.putDouble(dArr[i19]);
                                    i11 = i19 + 1;
                                }
                                map3.put(str3, new g1b(byteBufferWrap3.array(), 12, length3));
                                break;
                        }
                    } else if (i16 != -1 && (i16 == ((Integer) pairT.first).intValue() || i16 == ((Integer) pairT.second).intValue())) {
                        iArr = U;
                        switch (i16) {
                            case 1:
                                mapArr = mapArr2;
                                mapArr[i15].put(str3, g1b.a(strReplaceAll));
                                continue;
                                continue;
                                continue;
                            case 2:
                            case 7:
                                mapArr = mapArr2;
                                mapArr[i15].put(str3, g1b.b(strReplaceAll));
                                continue;
                                continue;
                                continue;
                            case 3:
                                mapArr = mapArr2;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                for (i2 = i; i2 < strArrSplit.length; i2++) {
                                    iArr2[i2] = Integer.parseInt(strArrSplit[i2]);
                                }
                                mapArr[i15].put(str3, g1b.g(iArr2, this.h));
                                continue;
                                continue;
                                continue;
                            case 4:
                                mapArr = mapArr2;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                for (i3 = i; i3 < strArrSplit2.length; i3++) {
                                    jArr[i3] = Long.parseLong(strArrSplit2[i3]);
                                }
                                mapArr[i15].put(str3, g1b.d(jArr, this.h));
                                continue;
                                continue;
                                continue;
                            case 5:
                                i4 = -1;
                                mapArr = mapArr2;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                i1bVarArr = new i1b[strArrSplit3.length];
                                i5 = i;
                                while (i5 < strArrSplit3.length) {
                                    String[] strArrSplit9 = strArrSplit3[i5].split("/", i4);
                                    i1bVarArr[i5] = new i1b((long) Double.parseDouble(strArrSplit9[i]), 0, (long) Double.parseDouble(strArrSplit9[b2]));
                                    i5++;
                                    i4 = -1;
                                }
                                mapArr[i15].put(str3, g1b.e(i1bVarArr, this.h));
                                continue;
                                continue;
                                continue;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z2) {
                                    Log.d("ExifInterface", "Data format isn't one of expected formats: " + i16);
                                }
                                break;
                            case 9:
                                mapArr = mapArr2;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                for (i6 = i; i6 < strArrSplit4.length; i6++) {
                                    iArr3[i6] = Integer.parseInt(strArrSplit4[i6]);
                                }
                                HashMap map4 = mapArr[i15];
                                ByteOrder byteOrder4 = this.h;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[i17] * length]);
                                byteBufferWrap.order(byteOrder4);
                                for (i7 = i; i7 < length; i7++) {
                                    byteBufferWrap.putInt(iArr3[i7]);
                                }
                                map4.put(str3, new g1b(byteBufferWrap.array(), i17, length));
                                continue;
                                continue;
                                continue;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                i1bVarArr2 = new i1b[length2];
                                i8 = i;
                                while (i8 < strArrSplit5.length) {
                                    String[] strArrSplit10 = strArrSplit5[i8].split("/", i18);
                                    i1bVarArr2[i8] = new i1b((long) Double.parseDouble(strArrSplit10[i]), 0, (long) Double.parseDouble(strArrSplit10[b2]));
                                    i8++;
                                    mapArr2 = mapArr2;
                                    i18 = -1;
                                }
                                mapArr = mapArr2;
                                HashMap map5 = mapArr[i15];
                                ByteOrder byteOrder5 = this.h;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                byteBufferWrap2.order(byteOrder5);
                                for (i9 = i; i9 < length2; i9++) {
                                    i1b i1bVar2 = i1bVarArr2[i9];
                                    byteBufferWrap2.putInt((int) i1bVar2.a);
                                    byteBufferWrap2.putInt((int) i1bVar2.b);
                                }
                                map5.put(str3, new g1b(byteBufferWrap2.array(), 10, length2));
                                continue;
                                continue;
                                continue;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                for (i10 = i; i10 < strArrSplit6.length; i10++) {
                                    dArr[i10] = Double.parseDouble(strArrSplit6[i10]);
                                }
                                HashMap map6 = mapArr2[i15];
                                ByteOrder byteOrder6 = this.h;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[c2] * length3]);
                                byteBufferWrap3.order(byteOrder6);
                                i11 = i;
                                while (i11 < length3) {
                                    int i110 = i11;
                                    byteBufferWrap3.putDouble(dArr[i110]);
                                    i11 = i110 + 1;
                                }
                                map6.put(str3, new g1b(byteBufferWrap3.array(), 12, length3));
                                break;
                        }
                    } else if (b3 == b2 || b3 == 7 || b3 == b) {
                        i16 = b3;
                        iArr = U;
                        switch (i16) {
                            case 1:
                                mapArr = mapArr2;
                                mapArr[i15].put(str3, g1b.a(strReplaceAll));
                                continue;
                                continue;
                                continue;
                            case 2:
                            case 7:
                                mapArr = mapArr2;
                                mapArr[i15].put(str3, g1b.b(strReplaceAll));
                                continue;
                                continue;
                                continue;
                            case 3:
                                mapArr = mapArr2;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                while (i2 < strArrSplit.length) {
                                    iArr2[i2] = Integer.parseInt(strArrSplit[i2]);
                                }
                                mapArr[i15].put(str3, g1b.g(iArr2, this.h));
                                continue;
                                continue;
                                continue;
                            case 4:
                                mapArr = mapArr2;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i3 < strArrSplit2.length) {
                                    jArr[i3] = Long.parseLong(strArrSplit2[i3]);
                                }
                                mapArr[i15].put(str3, g1b.d(jArr, this.h));
                                continue;
                                continue;
                                continue;
                            case 5:
                                i4 = -1;
                                mapArr = mapArr2;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                i1bVarArr = new i1b[strArrSplit3.length];
                                i5 = i;
                                while (i5 < strArrSplit3.length) {
                                    String[] strArrSplit11 = strArrSplit3[i5].split("/", i4);
                                    i1bVarArr[i5] = new i1b((long) Double.parseDouble(strArrSplit11[i]), 0, (long) Double.parseDouble(strArrSplit11[b2]));
                                    i5++;
                                    i4 = -1;
                                }
                                mapArr[i15].put(str3, g1b.e(i1bVarArr, this.h));
                                continue;
                                continue;
                                continue;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z2) {
                                    Log.d("ExifInterface", "Data format isn't one of expected formats: " + i16);
                                }
                                break;
                            case 9:
                                mapArr = mapArr2;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                while (i6 < strArrSplit4.length) {
                                    iArr3[i6] = Integer.parseInt(strArrSplit4[i6]);
                                }
                                HashMap map7 = mapArr[i15];
                                ByteOrder byteOrder7 = this.h;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[i17] * length]);
                                byteBufferWrap.order(byteOrder7);
                                while (i7 < length) {
                                    byteBufferWrap.putInt(iArr3[i7]);
                                }
                                map7.put(str3, new g1b(byteBufferWrap.array(), i17, length));
                                continue;
                                continue;
                                continue;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                i1bVarArr2 = new i1b[length2];
                                i8 = i;
                                while (i8 < strArrSplit5.length) {
                                    String[] strArrSplit12 = strArrSplit5[i8].split("/", i18);
                                    i1bVarArr2[i8] = new i1b((long) Double.parseDouble(strArrSplit12[i]), 0, (long) Double.parseDouble(strArrSplit12[b2]));
                                    i8++;
                                    mapArr2 = mapArr2;
                                    i18 = -1;
                                }
                                mapArr = mapArr2;
                                HashMap map8 = mapArr[i15];
                                ByteOrder byteOrder8 = this.h;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * length2]);
                                byteBufferWrap2.order(byteOrder8);
                                while (i9 < length2) {
                                    i1b i1bVar3 = i1bVarArr2[i9];
                                    byteBufferWrap2.putInt((int) i1bVar3.a);
                                    byteBufferWrap2.putInt((int) i1bVar3.b);
                                }
                                map8.put(str3, new g1b(byteBufferWrap2.array(), 10, length2));
                                continue;
                                continue;
                                continue;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                while (i10 < strArrSplit6.length) {
                                    dArr[i10] = Double.parseDouble(strArrSplit6[i10]);
                                }
                                HashMap map9 = mapArr2[i15];
                                ByteOrder byteOrder9 = this.h;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[c2] * length3]);
                                byteBufferWrap3.order(byteOrder9);
                                i11 = i;
                                while (i11 < length3) {
                                    int i111 = i11;
                                    byteBufferWrap3.putDouble(dArr[i111]);
                                    i11 = i111 + 1;
                                }
                                map9.put(str3, new g1b(byteBufferWrap3.array(), 12, length3));
                                break;
                        }
                    } else if (z2) {
                        StringBuilder sbU = u.u("Given tag (", str3, ") value didn't match with one of expected formats: ");
                        String[] strArr = T;
                        sbU.append(strArr[b3]);
                        sbU.append(i16 == -1 ? "" : ", " + strArr[i16]);
                        sbU.append(" (guess: ");
                        sbU.append(strArr[((Integer) pairT.first).intValue()]);
                        sbU.append(((Integer) pairT.second).intValue() != -1 ? ", " + strArr[((Integer) pairT.second).intValue()] : "");
                        sbU.append(")");
                        Log.d("ExifInterface", sbU.toString());
                    }
                    mapArr = mapArr2;
                }
                b2 = b2;
                mapArr = mapArr2;
            } else {
                b2 = b2;
                mapArr = mapArr2;
            }
            i15++;
            b2 = b2;
            mapArr2 = mapArr;
            b = 2;
            c2 = '\f';
            i12 = 9;
            i13 = 4;
        }
    }

    public final void L(Long l) {
        if (l.longValue() < 0) {
            k530.l("Timestamp should a positive value.");
            return;
        }
        String string = Long.toString(l.longValue() % 1000);
        for (int length = string.length(); length < 3; length++) {
            string = "0".concat(string);
        }
        K("DateTime", R.format(new Date(l.longValue())));
        K("SubSecTime", string);
    }

    public final void M(double d, double d2) {
        if (d < -90.0d || d > 90.0d || Double.isNaN(d)) {
            k530.l(u.h("Latitude value ", d, " is not valid."));
            return;
        }
        if (d2 < -180.0d || d2 > 180.0d || Double.isNaN(d2)) {
            k530.l(u.h("Longitude value ", d2, " is not valid."));
            return;
        }
        K("GPSLatitudeRef", d >= 0.0d ? "N" : "S");
        K("GPSLatitude", b(Math.abs(d)));
        K("GPSLongitudeRef", d2 >= 0.0d ? "E" : "W");
        K("GPSLongitude", b(Math.abs(d2)));
    }

    public final void N(e1b e1bVar) throws Throwable {
        String str;
        g1b g1bVar;
        int i;
        HashMap map = this.f[4];
        g1b g1bVar2 = (g1b) map.get("Compression");
        if (g1bVar2 == null) {
            this.o = 6;
            u(e1bVar, map);
            return;
        }
        int i2 = g1bVar2.i(this.h);
        this.o = i2;
        int i3 = 1;
        if (i2 != 1) {
            if (i2 == 6) {
                u(e1bVar, map);
                return;
            } else if (i2 != 7) {
                return;
            }
        }
        g1b g1bVar3 = (g1b) map.get("BitsPerSample");
        String str2 = "ExifInterface";
        if (g1bVar3 != null) {
            int[] iArr = (int[]) g1bVar3.k(this.h);
            int[] iArr2 = w;
            if (Arrays.equals(iArr2, iArr) || (this.d == 3 && (g1bVar = (g1b) map.get("PhotometricInterpretation")) != null && (((i = g1bVar.i(this.h)) == 1 && Arrays.equals(iArr, x)) || (i == 6 && Arrays.equals(iArr, iArr2))))) {
                g1b g1bVar4 = (g1b) map.get("StripOffsets");
                g1b g1bVar5 = (g1b) map.get("StripByteCounts");
                if (g1bVar4 == null || g1bVar5 == null) {
                    return;
                }
                long[] jArrF = nat.F(g1bVar4.k(this.h));
                long[] jArrF2 = nat.F(g1bVar5.k(this.h));
                if (jArrF == null || jArrF.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrF2 == null || jArrF2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrF.length != jArrF2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : jArrF2) {
                    j += j2;
                }
                int i4 = (int) j;
                byte[] bArr = new byte[i4];
                this.k = true;
                this.j = true;
                this.i = true;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (i5 < jArrF.length) {
                    int i8 = (int) jArrF[i5];
                    int i9 = (int) jArrF2[i5];
                    if (i5 < jArrF.length - i3) {
                        str = str2;
                        if (i8 + i9 != jArrF[i5 + 1]) {
                            this.k = false;
                        }
                    } else {
                        str = str2;
                    }
                    int i10 = i8 - i6;
                    if (i10 < 0) {
                        Log.d(str, "Invalid strip offset value");
                        return;
                    }
                    String str3 = str;
                    try {
                        e1bVar.a(i10);
                        int i11 = i6 + i10;
                        byte[] bArr2 = new byte[i9];
                        try {
                            e1bVar.readFully(bArr2);
                            i6 = i11 + i9;
                            System.arraycopy(bArr2, 0, bArr, i7, i9);
                            i7 += i9;
                            i5++;
                            str2 = str3;
                            i3 = 1;
                        } catch (EOFException unused) {
                            Log.d(str3, "Failed to read " + i9 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d(str3, "Failed to skip " + i10 + " bytes.");
                        return;
                    }
                }
                this.n = bArr;
                if (this.k) {
                    this.l = (int) jArrF[0];
                    this.m = i4;
                    return;
                }
                return;
            }
        }
        if (v) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void O(int i, int i2) throws Throwable {
        HashMap[] mapArr = this.f;
        boolean zIsEmpty = mapArr[i].isEmpty();
        boolean z2 = v;
        if (zIsEmpty || mapArr[i2].isEmpty()) {
            if (z2) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        g1b g1bVar = (g1b) mapArr[i].get("ImageLength");
        g1b g1bVar2 = (g1b) mapArr[i].get("ImageWidth");
        g1b g1bVar3 = (g1b) mapArr[i2].get("ImageLength");
        g1b g1bVar4 = (g1b) mapArr[i2].get("ImageWidth");
        if (g1bVar == null || g1bVar2 == null) {
            if (z2) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (g1bVar3 == null || g1bVar4 == null) {
            if (z2) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int i3 = g1bVar.i(this.h);
        int i4 = g1bVar2.i(this.h);
        int i5 = g1bVar3.i(this.h);
        int i6 = g1bVar4.i(this.h);
        if (i3 >= i5 || i4 >= i6) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void P(j1b j1bVar, int i) throws Throwable {
        g1b g1bVarF;
        g1b g1bVarF2;
        HashMap[] mapArr = this.f;
        g1b g1bVar = (g1b) mapArr[i].get("DefaultCropSize");
        g1b g1bVar2 = (g1b) mapArr[i].get("SensorTopBorder");
        g1b g1bVar3 = (g1b) mapArr[i].get("SensorLeftBorder");
        g1b g1bVar4 = (g1b) mapArr[i].get("SensorBottomBorder");
        g1b g1bVar5 = (g1b) mapArr[i].get("SensorRightBorder");
        if (g1bVar != null) {
            int i2 = g1bVar.a;
            ByteOrder byteOrder = this.h;
            if (i2 == 5) {
                i1b[] i1bVarArr = (i1b[]) g1bVar.k(byteOrder);
                if (i1bVarArr == null || i1bVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(i1bVarArr));
                    return;
                } else {
                    g1bVarF = g1b.e(new i1b[]{i1bVarArr[0]}, this.h);
                    g1bVarF2 = g1b.e(new i1b[]{i1bVarArr[1]}, this.h);
                }
            } else {
                int[] iArr = (int[]) g1bVar.k(byteOrder);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                g1bVarF = g1b.f(iArr[0], this.h);
                g1bVarF2 = g1b.f(iArr[1], this.h);
            }
            mapArr[i].put("ImageWidth", g1bVarF);
            mapArr[i].put("ImageLength", g1bVarF2);
            return;
        }
        if (g1bVar2 != null && g1bVar3 != null && g1bVar4 != null && g1bVar5 != null) {
            int i3 = g1bVar2.i(this.h);
            int i4 = g1bVar4.i(this.h);
            int i5 = g1bVar5.i(this.h);
            int i6 = g1bVar3.i(this.h);
            if (i4 <= i3 || i5 <= i6) {
                return;
            }
            g1b g1bVarF3 = g1b.f(i4 - i3, this.h);
            g1b g1bVarF4 = g1b.f(i5 - i6, this.h);
            mapArr[i].put("ImageLength", g1bVarF3);
            mapArr[i].put("ImageWidth", g1bVarF4);
            return;
        }
        g1b g1bVar6 = (g1b) mapArr[i].get("ImageLength");
        g1b g1bVar7 = (g1b) mapArr[i].get("ImageWidth");
        if (g1bVar6 == null || g1bVar7 == null) {
            g1b g1bVar8 = (g1b) mapArr[i].get("JPEGInterchangeFormat");
            g1b g1bVar9 = (g1b) mapArr[i].get("JPEGInterchangeFormatLength");
            if (g1bVar8 == null || g1bVar9 == null) {
                return;
            }
            int i7 = g1bVar8.i(this.h);
            int i8 = g1bVar8.i(this.h);
            j1bVar.b(i7);
            byte[] bArr = new byte[i8];
            j1bVar.readFully(bArr);
            i(new e1b(bArr), i7, i);
        }
    }

    public final void Q() throws Throwable {
        O(0, 5);
        O(0, 4);
        O(5, 4);
        HashMap[] mapArr = this.f;
        g1b g1bVar = (g1b) mapArr[1].get("PixelXDimension");
        g1b g1bVar2 = (g1b) mapArr[1].get("PixelYDimension");
        if (g1bVar != null && g1bVar2 != null) {
            mapArr[0].put("ImageWidth", g1bVar);
            mapArr[0].put("ImageLength", g1bVar2);
        }
        if (mapArr[4].isEmpty() && w(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!w(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        E(0, "ThumbnailOrientation", "Orientation");
        E(0, "ThumbnailImageLength", "ImageLength");
        E(0, "ThumbnailImageWidth", "ImageWidth");
        E(5, "ThumbnailOrientation", "Orientation");
        E(5, "ThumbnailImageLength", "ImageLength");
        E(5, "ThumbnailImageWidth", "ImageWidth");
        E(4, "Orientation", "ThumbnailOrientation");
        E(4, "ImageLength", "ThumbnailImageLength");
        E(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final int R(f1b f1bVar) throws IOException {
        HashMap[] mapArr;
        int i;
        int[] iArr;
        int i2;
        h1b[][] h1bVarArr = X;
        int[] iArr2 = new int[h1bVarArr.length];
        int[] iArr3 = new int[h1bVarArr.length];
        h1b[] h1bVarArr2 = Y;
        for (h1b h1bVar : h1bVarArr2) {
            D(h1bVar.b);
        }
        if (this.i) {
            if (this.j) {
                D("StripOffsets");
                D("StripByteCounts");
            } else {
                D("JPEGInterchangeFormat");
                D("JPEGInterchangeFormatLength");
            }
        }
        int i3 = 0;
        while (true) {
            int length = h1bVarArr.length;
            mapArr = this.f;
            if (i3 >= length) {
                break;
            }
            Iterator it = mapArr[i3].entrySet().iterator();
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    it.remove();
                }
            }
            i3++;
        }
        if (mapArr[1].isEmpty()) {
            i = 1;
        } else {
            i = 1;
            mapArr[0].put(h1bVarArr2[1].b, g1b.c(0L, this.h));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[r7].put(h1bVarArr2[2].b, g1b.c(0L, this.h));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[i].put(h1bVarArr2[3].b, g1b.c(0L, this.h));
        }
        int i4 = 4;
        if (this.i) {
            if (this.j) {
                mapArr[4].put("StripOffsets", g1b.f(0, this.h));
                mapArr[4].put("StripByteCounts", g1b.f(this.m, this.h));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", g1b.c(0L, this.h));
                mapArr[4].put("JPEGInterchangeFormatLength", g1b.c(this.m, this.h));
            }
        }
        int i5 = 0;
        while (true) {
            int length2 = h1bVarArr.length;
            iArr = U;
            if (i5 >= length2) {
                break;
            }
            Iterator it2 = mapArr[i5].entrySet().iterator();
            int i6 = 0;
            while (it2.hasNext()) {
                g1b g1bVar = (g1b) ((Map.Entry) it2.next()).getValue();
                g1bVar.getClass();
                int i7 = iArr[g1bVar.a] * g1bVar.b;
                if (i7 > 4) {
                    i6 += i7;
                }
            }
            iArr3[i5] = iArr3[i5] + i6;
            i5++;
        }
        int size = 8;
        for (int i8 = 0; i8 < h1bVarArr.length; i8++) {
            if (!mapArr[i8].isEmpty()) {
                iArr2[i8] = size;
                size = (mapArr[i8].size() * 12) + 6 + iArr3[i8] + size;
            }
        }
        if (this.i) {
            if (this.j) {
                mapArr[4].put("StripOffsets", g1b.f(size, this.h));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", g1b.c(size, this.h));
            }
            this.l = size;
            size += this.m;
        }
        if (this.d == 4) {
            size += 8;
        }
        if (v) {
            for (int i9 = 0; i9 < h1bVarArr.length; i9++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i9), Integer.valueOf(iArr2[i9]), Integer.valueOf(mapArr[i9].size()), Integer.valueOf(iArr3[i9]), Integer.valueOf(size)));
            }
        }
        if (!mapArr[i].isEmpty()) {
            mapArr[0].put(h1bVarArr2[i].b, g1b.c(iArr2[i], this.h));
        }
        if (!mapArr[r6].isEmpty()) {
            mapArr[0].put(h1bVarArr2[r6].b, g1b.c(iArr2[2], this.h));
        }
        if (!mapArr[r6].isEmpty()) {
            mapArr[i].put(h1bVarArr2[r6].b, g1b.c(iArr2[3], this.h));
        }
        int i10 = this.d;
        if (i10 == 4) {
            if (size > 65535) {
                k530.f(d6e.h(size, "Size of exif data (", " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)"));
                return 0;
            }
            f1bVar.e(size);
            f1bVar.write(e0);
        } else if (i10 == 13) {
            f1bVar.writeInt(size);
            f1bVar.writeInt(1700284774);
        } else if (i10 == 14) {
            f1bVar.write(K);
            f1bVar.writeInt(size);
        }
        int size2 = f1bVar.b.size();
        f1bVar.s0(this.h == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        f1bVar.a(this.h);
        f1bVar.e(42);
        f1bVar.c(8L);
        int i11 = 0;
        while (i11 < h1bVarArr.length) {
            if (mapArr[i11].isEmpty()) {
                i2 = i4;
            } else {
                f1bVar.e(mapArr[i11].size());
                int size3 = (mapArr[i11].size() * 12) + iArr2[i11] + 2 + i4;
                for (Map.Entry entry : mapArr[i11].entrySet()) {
                    char c = ((h1b) a0[i11].get(entry.getKey())).a;
                    g1b g1bVar2 = (g1b) entry.getValue();
                    g1bVar2.getClass();
                    int i12 = g1bVar2.b;
                    int i13 = g1bVar2.a;
                    int i14 = iArr[i13] * i12;
                    f1bVar.e(c);
                    f1bVar.e(i13);
                    f1bVar.writeInt(i12);
                    if (i14 > 4) {
                        f1bVar.c(size3);
                        size3 += i14;
                    } else {
                        f1bVar.write(g1bVar2.d);
                        if (i14 < 4) {
                            while (i14 < 4) {
                                f1bVar.b(0);
                                i14++;
                            }
                        }
                    }
                    i4 = 4;
                }
                int i15 = i4;
                if (i11 != 0 || mapArr[i15].isEmpty()) {
                    f1bVar.c(0L);
                } else {
                    f1bVar.c(iArr2[i15]);
                }
                Iterator it3 = mapArr[i11].entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = ((g1b) ((Map.Entry) it3.next()).getValue()).d;
                    if (bArr.length > 4) {
                        f1bVar.write(bArr, 0, bArr.length);
                    }
                }
                i2 = 4;
            }
            i11++;
            i4 = i2;
        }
        if (this.i) {
            f1bVar.write(r());
        }
        if (this.d == 14 && size % 2 == i) {
            f1bVar.b(0);
        }
        f1bVar.a(ByteOrder.BIG_ENDIAN);
        return size2;
    }

    public final void S(f1b f1bVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.p = f1bVar.b.size() + R(new f1b(byteArrayOutputStream, ByteOrder.BIG_ENDIAN));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        f1bVar.write(byteArray);
        CRC32 crc32 = new CRC32();
        crc32.update(byteArray, 4, byteArray.length - 4);
        f1bVar.writeInt((int) crc32.getValue());
    }

    public final void T(f1b f1bVar) throws IOException {
        f1bVar.writeInt(this.t.d.length + 22);
        CRC32 crc32 = new CRC32();
        f1bVar.writeInt(1767135348);
        crc32.update(105);
        crc32.update(26964);
        crc32.update(6902872);
        crc32.update(1767135348);
        byte[] bArr = H;
        f1bVar.write(bArr);
        crc32.update(bArr);
        f1bVar.write(this.t.d);
        crc32.update(this.t.d);
        f1bVar.writeInt((int) crc32.getValue());
        this.u = true;
    }

    public final void a() {
        String strE = e("DateTimeOriginal");
        HashMap[] mapArr = this.f;
        if (strE != null && e("DateTime") == null) {
            mapArr[0].put("DateTime", g1b.b(strE));
        }
        if (e("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", g1b.c(0L, this.h));
        }
        if (e("ImageLength") == null) {
            mapArr[0].put("ImageLength", g1b.c(0L, this.h));
        }
        if (e("Orientation") == null) {
            mapArr[0].put("Orientation", g1b.c(0L, this.h));
        }
        if (e("LightSource") == null) {
            mapArr[1].put("LightSource", g1b.c(0L, this.h));
        }
    }

    public final double d(double d) {
        double dH;
        g1b g1bVarG = g("GPSAltitude");
        if (g1bVarG == null) {
            dH = -1.0d;
        } else {
            try {
                dH = g1bVarG.h(this.h);
            } catch (NumberFormatException unused) {
                dH = -1.0d;
            }
        }
        int iF = f(-1, "GPSAltitudeRef");
        if (dH < 0.0d || iF < 0) {
            return d;
        }
        return dH * ((double) (iF != 1 ? 1 : -1));
    }

    public final String e(String str) {
        if (str == null) {
            k530.j("tag shouldn't be null");
            return null;
        }
        g1b g1bVarG = g(str);
        if (g1bVarG != null) {
            int i = g1bVarG.a;
            if (str.equals("GPSTimeStamp")) {
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i);
                    return null;
                }
                i1b[] i1bVarArr = (i1b[]) g1bVarG.k(this.h);
                if (i1bVarArr == null || i1bVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(i1bVarArr));
                    return null;
                }
                i1b i1bVar = i1bVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (i1bVar.a / i1bVar.b));
                i1b i1bVar2 = i1bVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (i1bVar2.a / i1bVar2.b));
                i1b i1bVar3 = i1bVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (i1bVar3.a / i1bVar3.b)));
            }
            boolean zContains = b0.contains(str);
            ByteOrder byteOrder = this.h;
            if (!zContains) {
                return g1bVarG.j(byteOrder);
            }
            try {
                return Double.toString(g1bVarG.h(byteOrder));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int f(int i, String str) {
        g1b g1bVarG = g(str);
        if (g1bVarG != null) {
            try {
                return g1bVarG.i(this.h);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    public final g1b g(String str) {
        g1b g1bVar;
        int i;
        g1b g1bVar2;
        if (str == null) {
            k530.j("tag shouldn't be null");
            return null;
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (v) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && (i = this.d) != 4 && ((i == 9 || i == 15 || i == 12 || i == 13) && (g1bVar2 = this.t) != null)) {
            return g1bVar2;
        }
        for (int i2 = 0; i2 < X.length; i2++) {
            g1b g1bVar3 = (g1b) this.f[i2].get(str);
            if (g1bVar3 != null) {
                return g1bVar3;
            }
        }
        if (!"Xmp".equals(str) || (g1bVar = this.t) == null) {
            return null;
        }
        return g1bVar;
    }

    public final void h(j1b j1bVar, int i) {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i2;
        if (i == 15 && Build.VERSION.SDK_INT < 31) {
            k530.o("Reading EXIF from AVIF files is supported from SDK 31 and above");
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                fos.P(mediaMetadataRetriever, new d1b(j1bVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", g1b.f(Integer.parseInt(strExtractMetadata), this.h));
                }
                if (strExtractMetadata3 != null) {
                    mapArr[0].put("ImageLength", g1b.f(Integer.parseInt(strExtractMetadata3), this.h));
                }
                if (strExtractMetadata2 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata2);
                    if (i3 == 90) {
                        i2 = 6;
                    } else if (i3 != 180) {
                        i2 = i3 != 270 ? 1 : 8;
                    } else {
                        i2 = 3;
                    }
                    mapArr[0].put("Orientation", g1b.f(i2, this.h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i4 = Integer.parseInt(strExtractMetadata4);
                    int i5 = Integer.parseInt(strExtractMetadata5);
                    if (i5 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    j1bVar.b(i4);
                    byte[] bArr = new byte[6];
                    j1bVar.readFully(bArr);
                    int i6 = i4 + 6;
                    int i7 = i5 - 6;
                    if (!Arrays.equals(bArr, e0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i7];
                    j1bVar.readFully(bArr2);
                    this.p = i6;
                    B(0, bArr2);
                }
                String strExtractMetadata8 = mediaMetadataRetriever.extractMetadata(41);
                String strExtractMetadata9 = mediaMetadataRetriever.extractMetadata(42);
                if (strExtractMetadata8 != null && strExtractMetadata9 != null) {
                    int i8 = Integer.parseInt(strExtractMetadata8);
                    int i9 = Integer.parseInt(strExtractMetadata9);
                    long j = i8;
                    j1bVar.b(j);
                    byte[] bArr3 = new byte[i9];
                    j1bVar.readFully(bArr3);
                    this.t = new g1b(1, j, i9, bArr3);
                    this.u = true;
                }
                if (v) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata3 + ", rotation " + strExtractMetadata2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (RuntimeException e) {
            throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e);
        }
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void i(defpackage.e1b r22, int r23, int r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k1b.i(e1b, int, int):void");
    }

    public final double[] j() {
        String strE = e("GPSLatitude");
        String strE2 = e("GPSLatitudeRef");
        String strE3 = e("GPSLongitude");
        String strE4 = e("GPSLongitudeRef");
        if (strE == null || strE2 == null || strE3 == null || strE4 == null) {
            return null;
        }
        try {
            return new double[]{c(strE, strE2), c(strE3, strE4)};
        } catch (IllegalArgumentException unused) {
            StringBuilder sbW = rr4.w("latValue=", strE, ", latRef=", strE2, ", lngValue=");
            sbW.append(strE3);
            sbW.append(", lngRef=");
            sbW.append(strE4);
            Log.w("ExifInterface", "Latitude/longitude values are not parsable. ".concat(sbW.toString()));
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x01a5  */
    public final int k(BufferedInputStream bufferedInputStream) throws Throwable {
        int i;
        e1b e1bVar;
        int i2;
        e1b e1bVar2;
        int i3;
        int i4;
        long j;
        bufferedInputStream.mark(Level.TRACE_INT);
        byte[] bArr = new byte[Level.TRACE_INT];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i5 = 0;
        while (true) {
            byte[] bArr2 = y;
            if (i5 >= bArr2.length) {
                return 4;
            }
            if (bArr[i5] != bArr2[i5]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i6 = 0; i6 < bytes.length; i6++) {
                    if (bArr[i6] != bytes[i6]) {
                        e1b e1bVar3 = null;
                        try {
                            e1bVar = new e1b(bArr);
                            try {
                                try {
                                    long j2 = e1bVar.readInt();
                                    byte[] bArr3 = new byte[4];
                                    e1bVar.readFully(bArr3);
                                    if (Arrays.equals(bArr3, z)) {
                                        if (j2 == 1) {
                                            j2 = e1bVar.readLong();
                                            j = 16;
                                            if (j2 < 16) {
                                            }
                                            e1bVar.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            j = 8;
                                        }
                                        if (j2 > 5000) {
                                            j2 = 5000;
                                        }
                                        long j3 = j2 - j;
                                        if (j3 < 8) {
                                            e1bVar.close();
                                            i = 0;
                                            i2 = 0;
                                        } else {
                                            byte[] bArr4 = new byte[4];
                                            long j4 = 0;
                                            boolean z2 = false;
                                            boolean z3 = false;
                                            boolean z4 = false;
                                            while (true) {
                                                if (j4 < j3 / 4) {
                                                    try {
                                                        e1bVar.readFully(bArr4);
                                                        if (j4 != 1) {
                                                            i = 0;
                                                            try {
                                                                if (Arrays.equals(bArr4, A)) {
                                                                    z2 = true;
                                                                } else if (Arrays.equals(bArr4, B)) {
                                                                    z3 = true;
                                                                } else if (Arrays.equals(bArr4, C) || Arrays.equals(bArr4, D)) {
                                                                    z4 = true;
                                                                }
                                                                if (!z2) {
                                                                    continue;
                                                                } else if (z3) {
                                                                    e1bVar.close();
                                                                    i2 = 12;
                                                                } else if (z4) {
                                                                    e1bVar.close();
                                                                    i2 = 15;
                                                                }
                                                            } catch (Exception e) {
                                                                e = e;
                                                                if (v) {
                                                                    Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                                }
                                                                if (e1bVar != null) {
                                                                    e1bVar.close();
                                                                }
                                                                i2 = i;
                                                            }
                                                        }
                                                        j4++;
                                                    } catch (EOFException unused) {
                                                        i = 0;
                                                        e1bVar.close();
                                                        i2 = i;
                                                    }
                                                } else {
                                                    i = 0;
                                                }
                                                e1bVar.close();
                                                i2 = i;
                                            }
                                        }
                                    } else {
                                        e1bVar.close();
                                        i = 0;
                                        i2 = 0;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    i = 0;
                                }
                            } catch (Throwable th) {
                                th = th;
                                e1bVar3 = e1bVar;
                                if (e1bVar3 != null) {
                                    e1bVar3.close();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            i = 0;
                            e1bVar = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (e1bVar3 != null) {
                                e1bVar3.close();
                            }
                            throw th;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        try {
                            e1bVar2 = new e1b(bArr);
                            try {
                                ByteOrder byteOrderA = A(e1bVar2);
                                this.h = byteOrderA;
                                e1bVar2.d = byteOrderA;
                                short s = e1bVar2.readShort();
                                i3 = (s == 20306 || s == 21330) ? 1 : i;
                                e1bVar2.close();
                            } catch (Exception unused2) {
                                if (e1bVar2 != null) {
                                    e1bVar2.close();
                                }
                                i3 = i;
                            } catch (Throwable th3) {
                                th = th3;
                                e1bVar3 = e1bVar2;
                                if (e1bVar3 != null) {
                                    e1bVar3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused3) {
                            e1bVar2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        if (i3 != 0) {
                            return 7;
                        }
                        try {
                            e1b e1bVar4 = new e1b(bArr);
                            try {
                                ByteOrder byteOrderA2 = A(e1bVar4);
                                this.h = byteOrderA2;
                                e1bVar4.d = byteOrderA2;
                                i4 = e1bVar4.readShort() != 85 ? i : 1;
                                e1bVar4.close();
                            } catch (Exception unused4) {
                                e1bVar3 = e1bVar4;
                                if (e1bVar3 != null) {
                                    e1bVar3.close();
                                }
                                i4 = i;
                            } catch (Throwable th5) {
                                th = th5;
                                e1bVar3 = e1bVar4;
                                if (e1bVar3 != null) {
                                    e1bVar3.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused5) {
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i4 != 0) {
                            return 10;
                        }
                        int i7 = i;
                        while (true) {
                            byte[] bArr5 = G;
                            if (i7 >= bArr5.length) {
                                return 13;
                            }
                            if (bArr[i7] != bArr5[i7]) {
                                int i8 = i;
                                while (true) {
                                    byte[] bArr6 = I;
                                    if (i8 >= bArr6.length) {
                                        int i9 = i;
                                        while (true) {
                                            byte[] bArr7 = J;
                                            if (i9 >= bArr7.length) {
                                                return 14;
                                            }
                                            if (bArr[bArr6.length + i9 + 4] != bArr7[i9]) {
                                                break;
                                            }
                                            i9++;
                                        }
                                    } else {
                                        if (bArr[i8] != bArr6[i8]) {
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                                return i;
                            }
                            i7++;
                        }
                    }
                }
                return 9;
            }
            i5++;
        }
    }

    public final void l(j1b j1bVar) throws Throwable {
        int i;
        int i2;
        o(j1bVar);
        HashMap[] mapArr = this.f;
        g1b g1bVar = (g1b) mapArr[1].get("MakerNote");
        if (g1bVar != null) {
            j1b j1bVar2 = new j1b(g1bVar.d);
            j1bVar2.d = this.h;
            byte[] bArr = E;
            byte[] bArr2 = new byte[bArr.length];
            j1bVar2.readFully(bArr2);
            j1bVar2.b(0L);
            byte[] bArr3 = F;
            byte[] bArr4 = new byte[bArr3.length];
            j1bVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                j1bVar2.b(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                j1bVar2.b(12L);
            }
            C(j1bVar2, 6);
            g1b g1bVar2 = (g1b) mapArr[7].get("PreviewImageStart");
            g1b g1bVar3 = (g1b) mapArr[7].get("PreviewImageLength");
            if (g1bVar2 != null && g1bVar3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", g1bVar2);
                mapArr[5].put("JPEGInterchangeFormatLength", g1bVar3);
            }
            g1b g1bVar4 = (g1b) mapArr[8].get("AspectFrame");
            if (g1bVar4 != null) {
                int[] iArr = (int[]) g1bVar4.k(this.h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                g1b g1bVarF = g1b.f(i5, this.h);
                g1b g1bVarF2 = g1b.f(i6, this.h);
                mapArr[0].put("ImageWidth", g1bVarF);
                mapArr[0].put("ImageLength", g1bVarF2);
            }
        }
    }

    public final void m(e1b e1bVar) throws Throwable {
        if (v) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + e1bVar);
        }
        e1bVar.d = ByteOrder.BIG_ENDIAN;
        int i = e1bVar.c;
        e1bVar.a(G.length);
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (z2 && z3) {
                break;
            }
            try {
                int i2 = e1bVar.readInt();
                int i3 = e1bVar.readInt();
                int i4 = e1bVar.c;
                int i5 = i4 + i2 + 4;
                int i6 = i4 - i;
                if (i6 == 16 && i3 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (i3 == 1229278788) {
                    break;
                }
                if (i3 == 1700284774 && !z2) {
                    this.p = i6;
                    byte[] bArr = new byte[i2];
                    e1bVar.readFully(bArr);
                    int i7 = e1bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(i3 >>> 24);
                    crc32.update(i3 >>> 16);
                    crc32.update(i3 >>> 8);
                    crc32.update(i3);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != i7) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i7 + ", calculated CRC value: " + crc32.getValue());
                    }
                    B(0, bArr);
                    Q();
                    N(new e1b(bArr));
                    z2 = true;
                } else if (i3 == 1767135348 && !z3) {
                    byte[] bArr2 = H;
                    if (i2 >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        e1bVar.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int i8 = e1bVar.c - i;
                            int i9 = i2 - length;
                            byte[] bArr4 = new byte[i9];
                            e1bVar.readFully(bArr4);
                            this.t = new g1b(1, i8, i9, bArr4);
                            z3 = true;
                        }
                    }
                }
                e1bVar.a(i5 - e1bVar.c);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt PNG file.", e);
            }
        }
        this.u = z3;
    }

    public final void n(e1b e1bVar) throws Throwable {
        boolean z2 = v;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + e1bVar);
        }
        e1bVar.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        e1bVar.readFully(bArr);
        e1bVar.readFully(bArr2);
        e1bVar.readFully(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        e1bVar.a(i - e1bVar.c);
        e1bVar.readFully(bArr4);
        i(new e1b(bArr4), i, 5);
        e1bVar.a(i3 - e1bVar.c);
        e1bVar.d = ByteOrder.BIG_ENDIAN;
        int i4 = e1bVar.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = e1bVar.readUnsignedShort();
            int unsignedShort2 = e1bVar.readUnsignedShort();
            if (unsignedShort == W.a) {
                short s = e1bVar.readShort();
                short s2 = e1bVar.readShort();
                g1b g1bVarF = g1b.f(s, this.h);
                g1b g1bVarF2 = g1b.f(s2, this.h);
                HashMap[] mapArr = this.f;
                mapArr[0].put("ImageLength", g1bVarF);
                mapArr[0].put("ImageWidth", g1bVarF2);
                if (z2) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s) + ", width: " + ((int) s2));
                    return;
                }
                return;
            }
            e1bVar.a(unsignedShort2);
        }
    }

    public final void o(j1b j1bVar) throws Throwable {
        y(j1bVar);
        C(j1bVar, 0);
        P(j1bVar, 0);
        P(j1bVar, 5);
        P(j1bVar, 4);
        Q();
        if (this.d == 8) {
            HashMap[] mapArr = this.f;
            g1b g1bVar = (g1b) mapArr[1].get("MakerNote");
            if (g1bVar != null) {
                j1b j1bVar2 = new j1b(g1bVar.d);
                j1bVar2.d = this.h;
                j1bVar2.a(6);
                C(j1bVar2, 9);
                g1b g1bVar2 = (g1b) mapArr[9].get("ColorSpace");
                if (g1bVar2 != null) {
                    mapArr[1].put("ColorSpace", g1bVar2);
                }
            }
        }
    }

    public final void p(j1b j1bVar) throws Throwable {
        if (v) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + j1bVar);
        }
        o(j1bVar);
        HashMap[] mapArr = this.f;
        g1b g1bVar = (g1b) mapArr[0].get("JpgFromRaw");
        if (g1bVar != null) {
            i(new e1b(g1bVar.d), (int) g1bVar.c, 5);
        }
        g1b g1bVar2 = (g1b) mapArr[0].get("ISO");
        g1b g1bVar3 = (g1b) mapArr[1].get("PhotographicSensitivity");
        if (g1bVar2 == null || g1bVar3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", g1bVar2);
    }

    public final boolean q(j1b j1bVar) throws IOException {
        byte[] bArr = e0;
        byte[] bArr2 = new byte[bArr.length];
        j1bVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] bArrCopyOf = new byte[1024];
        int i = 0;
        while (true) {
            if (i == bArrCopyOf.length) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length * 2);
            }
            int i2 = j1bVar.b.read(bArrCopyOf, i, bArrCopyOf.length - i);
            if (i2 == -1) {
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i);
                this.p = bArr.length;
                B(0, bArrCopyOf2);
                return true;
            }
            i += i2;
            j1bVar.c += i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0071  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.content.res.AssetManager$AssetInputStream, java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public final byte[] r() throws Throwable {
        FileDescriptor fileDescriptor;
        ?? fileInputStream;
        ?? r2 = 0;
        r2 = 0;
        if (this.i) {
            ?? fileInputStream2 = this.n;
            try {
                if (fileInputStream2 != 0) {
                    return fileInputStream2;
                }
                try {
                    fileInputStream2 = this.c;
                    if (fileInputStream2 != 0) {
                        try {
                            if (!fileInputStream2.markSupported()) {
                                Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                                nat.E(fileInputStream2);
                                return null;
                            }
                            fileInputStream2.reset();
                            fileInputStream = fileInputStream2;
                            fileDescriptor = null;
                            fileInputStream2 = fileInputStream;
                            try {
                                e1b e1bVar = new e1b((InputStream) fileInputStream2);
                                e1bVar.a(this.l + this.p);
                                byte[] bArr = new byte[this.m];
                                e1bVar.readFully(bArr);
                                this.n = bArr;
                                nat.E(fileInputStream2);
                                if (fileDescriptor != null) {
                                    nat.D(fileDescriptor);
                                }
                                return bArr;
                            } catch (Exception e) {
                                e = e;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileDescriptor = null;
                        } catch (Throwable th) {
                            th = th;
                            fileDescriptor = null;
                        }
                    } else {
                        if (this.a != null) {
                            fileInputStream = new FileInputStream(this.a);
                            fileDescriptor = null;
                            fileInputStream2 = fileInputStream;
                            e1b e1bVar2 = new e1b((InputStream) fileInputStream2);
                            e1bVar2.a(this.l + this.p);
                            byte[] bArr2 = new byte[this.m];
                            e1bVar2.readFully(bArr2);
                            this.n = bArr2;
                            nat.E(fileInputStream2);
                            if (fileDescriptor != null) {
                                nat.D(fileDescriptor);
                            }
                            return bArr2;
                        }
                        FileDescriptor fileDescriptorDup = Os.dup(this.b);
                        try {
                            Os.lseek(fileDescriptorDup, 0L, OsConstants.SEEK_SET);
                            fileDescriptor = fileDescriptorDup;
                            fileInputStream2 = new FileInputStream(fileDescriptorDup);
                            e1b e1bVar3 = new e1b((InputStream) fileInputStream2);
                            e1bVar3.a(this.l + this.p);
                            byte[] bArr3 = new byte[this.m];
                            e1bVar3.readFully(bArr3);
                            this.n = bArr3;
                            nat.E(fileInputStream2);
                            if (fileDescriptor != null) {
                                nat.D(fileDescriptor);
                            }
                            return bArr3;
                        } catch (Exception e3) {
                            e = e3;
                            fileDescriptor = fileDescriptorDup;
                            fileInputStream2 = 0;
                        } catch (Throwable th2) {
                            th = th2;
                            fileDescriptor = fileDescriptorDup;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    fileInputStream2 = 0;
                    fileDescriptor = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileDescriptor = null;
                }
                Log.d("ExifInterface", "Encountered exception while getting thumbnail", e);
                nat.E(fileInputStream2);
                if (fileDescriptor != null) {
                    nat.D(fileDescriptor);
                }
            } catch (Throwable th4) {
                th = th4;
            }
            r2 = fileInputStream2;
            nat.E(r2);
            if (fileDescriptor != null) {
                nat.D(fileDescriptor);
            }
            throw th;
        }
        return null;
    }

    public final void s(e1b e1bVar) throws Throwable {
        if (v) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + e1bVar);
        }
        e1bVar.d = ByteOrder.LITTLE_ENDIAN;
        e1bVar.a(I.length);
        int i = e1bVar.readInt() + 8;
        byte[] bArr = J;
        e1bVar.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                e1bVar.readFully(bArr2);
                int i2 = e1bVar.readInt();
                int i3 = length + 8;
                if (Arrays.equals(K, bArr2)) {
                    byte[] bArrCopyOfRange = new byte[i2];
                    e1bVar.readFully(bArrCopyOfRange);
                    byte[] bArr3 = e0;
                    if (nat.T(bArrCopyOfRange, bArr3)) {
                        bArrCopyOfRange = Arrays.copyOfRange(bArrCopyOfRange, bArr3.length, i2);
                    }
                    this.p = i3;
                    B(0, bArrCopyOfRange);
                    N(new e1b(bArrCopyOfRange));
                    return;
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                e1bVar.a(i2);
            } catch (EOFException e) {
                throw new IOException("Encountered corrupt WebP file.", e);
            }
        }
    }

    public final void u(e1b e1bVar, HashMap map) throws Throwable {
        g1b g1bVar = (g1b) map.get("JPEGInterchangeFormat");
        g1b g1bVar2 = (g1b) map.get("JPEGInterchangeFormatLength");
        if (g1bVar == null || g1bVar2 == null) {
            return;
        }
        int i = g1bVar.i(this.h);
        int i2 = g1bVar2.i(this.h);
        if (this.d == 7) {
            i += this.q;
        }
        if (i > 0 && i2 > 0) {
            this.i = true;
            if (this.a == null && this.c == null && this.b == null) {
                byte[] bArr = new byte[i2];
                e1bVar.a(i);
                e1bVar.readFully(bArr);
                this.n = bArr;
            }
            this.l = i;
            this.m = i2;
        }
        if (v) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + i + ", length: " + i2);
        }
    }

    public final void v(String str) throws Throwable {
        boolean z2;
        if (str == null) {
            k530.j("filename cannot be null");
            return;
        }
        FileInputStream fileInputStream = null;
        this.c = null;
        this.a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                try {
                    Os.lseek(fileInputStream2.getFD(), 0L, OsConstants.SEEK_CUR);
                    z2 = true;
                } catch (Exception unused) {
                    if (v) {
                        Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                    }
                    z2 = false;
                }
                if (z2) {
                    this.b = fileInputStream2.getFD();
                } else {
                    this.b = null;
                }
                x(fileInputStream2);
                nat.E(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                nat.E(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean w(HashMap map) {
        g1b g1bVar = (g1b) map.get("ImageLength");
        g1b g1bVar2 = (g1b) map.get("ImageWidth");
        if (g1bVar == null || g1bVar2 == null) {
            return false;
        }
        return g1bVar.i(this.h) <= 512 && g1bVar2.i(this.h) <= 512;
    }

    public final void x(InputStream inputStream) {
        boolean z2 = v;
        for (int i = 0; i < X.length; i++) {
            try {
                try {
                    this.f[i] = new HashMap();
                } catch (Throwable th) {
                    a();
                    if (z2) {
                        z();
                    }
                    throw th;
                }
            } catch (IOException | UnsupportedOperationException e) {
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (z2) {
                    z();
                    return;
                }
                return;
            }
        }
        boolean z3 = this.e;
        if (!z3) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, Level.TRACE_INT);
            this.d = k(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        int i2 = this.d;
        if (i2 == 4 || i2 == 9 || i2 == 13 || i2 == 14) {
            e1b e1bVar = new e1b(inputStream);
            int i3 = this.d;
            if (i3 == 4) {
                i(e1bVar, 0, 0);
            } else if (i3 == 13) {
                m(e1bVar);
            } else if (i3 == 9) {
                n(e1bVar);
            } else if (i3 == 14) {
                s(e1bVar);
            }
        } else {
            j1b j1bVar = new j1b(inputStream);
            if (!z3) {
                int i4 = this.d;
                if (i4 == 12 || i4 == 15) {
                    h(j1bVar, i4);
                } else if (i4 == 7) {
                    l(j1bVar);
                } else if (i4 == 10) {
                    p(j1bVar);
                } else {
                    o(j1bVar);
                }
            } else if (!q(j1bVar)) {
                a();
                if (z2) {
                    z();
                    return;
                }
                return;
            }
            j1bVar.b(this.p);
            N(j1bVar);
        }
        a();
        if (z2) {
            z();
        }
    }

    public final void y(j1b j1bVar) throws IOException {
        ByteOrder byteOrderA = A(j1bVar);
        this.h = byteOrderA;
        j1bVar.d = byteOrderA;
        int unsignedShort = j1bVar.readUnsignedShort();
        int i = this.d;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            i1f.t(Integer.toHexString(unsignedShort), "Invalid start code: ");
            return;
        }
        int i2 = j1bVar.readInt();
        if (i2 < 8) {
            k530.n(fbu.f(i2, "Invalid first Ifd offset: "));
            return;
        }
        int i3 = i2 - 8;
        if (i3 > 0) {
            j1bVar.a(i3);
        }
    }

    public final void z() {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.f;
            if (i >= mapArr.length) {
                return;
            }
            StringBuilder sbO = fbu.o(i, "The size of tag group[", "]: ");
            sbO.append(mapArr[i].size());
            Log.d("ExifInterface", sbO.toString());
            for (Map.Entry entry : mapArr[i].entrySet()) {
                g1b g1bVar = (g1b) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + g1bVar.toString() + ", tagValue: '" + g1bVar.j(this.h) + "'");
            }
            i++;
        }
    }

    public k1b(String str) throws Throwable {
        h1b[][] h1bVarArr = X;
        this.f = new HashMap[h1bVarArr.length];
        this.g = new HashSet(h1bVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            v(str);
        } else {
            k530.j("filename cannot be null");
            throw null;
        }
    }

    public k1b(File file) throws Throwable {
        h1b[][] h1bVarArr = X;
        this.f = new HashMap[h1bVarArr.length];
        this.g = new HashSet(h1bVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        v(file.getAbsolutePath());
    }
}
