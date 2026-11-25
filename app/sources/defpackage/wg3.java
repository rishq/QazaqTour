package defpackage;

import android.util.Base64;
import android.util.JsonReader;
import android.view.contentcapture.ContentCaptureSession;
import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wg3 implements ll9, fr6 {
    public final /* synthetic */ byte b;

    public /* synthetic */ wg3(byte b) {
        this.b = b;
    }

    public static /* bridge */ /* synthetic */ ContentCaptureSession d(Object obj) {
        return (ContentCaptureSession) obj;
    }

    public static /* synthetic */ void h(int i, int i2, Object obj) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(obj);
        sb.append(i2);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void i(int i, String str, Object obj) {
        throw new IllegalArgumentException(str + i + obj);
    }

    public static /* synthetic */ void j(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public static /* synthetic */ void l(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void m(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void n(String str, Object obj, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void o(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException(str + obj + obj2 + obj3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void p(String str, Object obj, Object obj2, Object obj3, int i) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + ((char) i));
    }

    public static /* synthetic */ void q(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void r(String str) {
        throw new NoSuchElementException(str);
    }

    @Override // defpackage.fr6
    public Object a(JsonReader jsonReader) throws IOException {
        switch (this.b) {
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                jsonReader.beginObject();
                byte b = 0;
                int iNextInt = 0;
                String strNextString = null;
                List listB = null;
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    switch (strNextName) {
                        case "frames":
                            listB = gr6.b(jsonReader, new wg3((byte) 28));
                            if (listB == null) {
                                k530.j("Null frames");
                                return null;
                            }
                            continue;
                            break;
                            break;
                        case "name":
                            strNextString = jsonReader.nextString();
                            if (strNextString == null) {
                                k530.j("Null name");
                                return null;
                            }
                            break;
                        case "importance":
                            iNextInt = jsonReader.nextInt();
                            b = (byte) (b | 1);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                if (b == 1 && strNextString != null && listB != null) {
                    return new ds2(strNextString, iNextInt, listB);
                }
                StringBuilder sb = new StringBuilder();
                if (strNextString == null) {
                    sb.append(" name");
                }
                if ((b & 1) == 0) {
                    sb.append(" importance");
                }
                if (listB == null) {
                    sb.append(" frames");
                }
                k530.f(rr4.o("Missing required properties:", sb));
                return null;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                jsonReader.beginObject();
                byte b2 = 0;
                String strNextString2 = null;
                String str = null;
                long jNextLong = 0;
                long jNextLong2 = 0;
                while (true) {
                    if (!jsonReader.hasNext()) {
                        jsonReader.endObject();
                        if (b2 == 3 && strNextString2 != null) {
                            return new as2(jNextLong, jNextLong2, strNextString2, str);
                        }
                        StringBuilder sb2 = new StringBuilder();
                        if ((b2 & 1) == 0) {
                            sb2.append(" baseAddress");
                        }
                        if ((b2 & 2) == 0) {
                            sb2.append(" size");
                        }
                        if (strNextString2 == null) {
                            sb2.append(" name");
                        }
                        k530.f(rr4.o("Missing required properties:", sb2));
                        return null;
                    }
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    switch (strNextName2) {
                        case "name":
                            strNextString2 = jsonReader.nextString();
                            if (strNextString2 == null) {
                                k530.j("Null name");
                                return null;
                            }
                            break;
                            break;
                        case "size":
                            b2 = (byte) (b2 | 2);
                            jNextLong2 = jsonReader.nextLong();
                            break;
                        case "uuid":
                            str = new String(Base64.decode(jsonReader.nextString(), 2), dr6.a);
                            break;
                        case "baseAddress":
                            b2 = (byte) (b2 | 1);
                            jNextLong = jsonReader.nextLong();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                break;
            default:
                return gr6.f(jsonReader);
        }
    }

    @Override // defpackage.ll9
    public double c(double d) {
        switch (this.b) {
            case 10:
                double d2 = d < 0.0d ? -d : d;
                return Math.copySign(d2 >= 0.0031308049535603718d ? (Math.pow(d2, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d2 / 0.07739938080495357d, d);
            case 11:
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
            case 12:
                float[] fArr = j05.a;
                return j05.b(j05.c, d);
            case 13:
                float[] fArr2 = j05.a;
                return j05.a(j05.c, d);
            case 14:
                float[] fArr3 = j05.a;
                return j05.d(j05.d, d);
            default:
                float[] fArr4 = j05.a;
                return j05.c(j05.d, d);
        }
    }
}
