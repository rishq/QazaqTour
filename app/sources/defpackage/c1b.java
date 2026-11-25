package defpackage;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c1b {
    public static final q1b[] b;
    public static final q1b[][] c;
    public static final HashSet d;
    public static final String e;
    public final ArrayList a;

    static {
        q1b[] q1bVarArr = {new q1b("ImageWidth", 256, 3, 4), new q1b("ImageLength", 257, 3, 4), new q1b("Make", 271, 2), new q1b("Model", 272, 2), new q1b("Orientation", 274, 3), new q1b("XResolution", 282, 5), new q1b("YResolution", 283, 5), new q1b("ResolutionUnit", 296, 3), new q1b("Software", 305, 2), new q1b("DateTime", 306, 2), new q1b("YCbCrPositioning", 531, 3), new q1b("SubIFDPointer", 330, 4), new q1b("ExifIFDPointer", 34665, 4), new q1b("GPSInfoIFDPointer", 34853, 4)};
        q1b[] q1bVarArr2 = {new q1b("ExposureTime", 33434, 5), new q1b("FNumber", 33437, 5), new q1b("ExposureProgram", 34850, 3), new q1b("PhotographicSensitivity", 34855, 3), new q1b("SensitivityType", 34864, 3), new q1b("ExifVersion", 36864, 2), new q1b("DateTimeOriginal", 36867, 2), new q1b("DateTimeDigitized", 36868, 2), new q1b("ComponentsConfiguration", 37121, 7), new q1b("ShutterSpeedValue", 37377, 10), new q1b("ApertureValue", 37378, 5), new q1b("BrightnessValue", 37379, 10), new q1b("ExposureBiasValue", 37380, 10), new q1b("MaxApertureValue", 37381, 5), new q1b("MeteringMode", 37383, 3), new q1b("LightSource", 37384, 3), new q1b("Flash", 37385, 3), new q1b("FocalLength", 37386, 5), new q1b("SubSecTime", 37520, 2), new q1b("SubSecTimeOriginal", 37521, 2), new q1b("SubSecTimeDigitized", 37522, 2), new q1b("FlashpixVersion", 40960, 7), new q1b("ColorSpace", 40961, 3), new q1b("PixelXDimension", 40962, 3, 4), new q1b("PixelYDimension", 40963, 3, 4), new q1b("InteroperabilityIFDPointer", 40965, 4), new q1b("FocalPlaneResolutionUnit", 41488, 3), new q1b("SensingMethod", 41495, 3), new q1b("FileSource", 41728, 7), new q1b("SceneType", 41729, 7), new q1b("CustomRendered", 41985, 3), new q1b("ExposureMode", 41986, 3), new q1b("WhiteBalance", 41987, 3), new q1b("SceneCaptureType", 41990, 3), new q1b("Contrast", 41992, 3), new q1b("Saturation", 41993, 3), new q1b("Sharpness", 41994, 3)};
        q1b[] q1bVarArr3 = {new q1b("GPSVersionID", 0, 1), new q1b("GPSLatitudeRef", 1, 2), new q1b("GPSLatitude", 2, 5, 10), new q1b("GPSLongitudeRef", 3, 2), new q1b("GPSLongitude", 4, 5, 10), new q1b("GPSAltitudeRef", 5, 1), new q1b("GPSAltitude", 6, 5), new q1b("GPSTimeStamp", 7, 5), new q1b("GPSSpeedRef", 12, 2), new q1b("GPSTrackRef", 14, 2), new q1b("GPSImgDirectionRef", 16, 2), new q1b("GPSDestBearingRef", 23, 2), new q1b("GPSDestDistanceRef", 25, 2)};
        b = new q1b[]{new q1b("SubIFDPointer", 330, 4), new q1b("ExifIFDPointer", 34665, 4), new q1b("GPSInfoIFDPointer", 34853, 4), new q1b("InteroperabilityIFDPointer", 40965, 4)};
        c = new q1b[][]{q1bVarArr, q1bVarArr2, q1bVarArr3, new q1b[]{new q1b("InteroperabilityIndex", 1, 2)}};
        d = new HashSet(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
        e = new String(new byte[]{1, 2, 3, 0}, StandardCharsets.UTF_8);
    }

    public c1b(ArrayList arrayList) {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        oo3.D("Malformed attributes list. Number of IFDs mismatch.", arrayList.size() == 4);
        this.a = arrayList;
    }

    public final Map a(int i) {
        oo3.y(i, 0, 4, d6e.h(i, "Invalid IFD index: ", ". Index should be between [0, EXIF_TAGS.length] "));
        return (Map) this.a.get(i);
    }
}
