package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Base64;
import android.util.JsonReader;
import android.view.View;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.ui.list.createactivity.CreateListActivity;
import io.ktor.http.ContentDisposition;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oa6 implements fr6, x3o, t3e, vpi {
    public final /* synthetic */ byte b;

    public /* synthetic */ oa6(byte b) {
        this.b = b;
    }

    public static /* synthetic */ void h(String str, Object obj, Object obj2, Object obj3) {
        throw new zo6(str + obj + obj2 + obj3 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        int i = CreateListActivity.q;
        view.getClass();
        f530 f530Var = i530Var.a;
        view.setPadding(view.getPaddingLeft(), f530Var.i(1).b, view.getPaddingRight(), f530Var.i(2).d);
        return i530Var;
    }

    @Override // defpackage.fr6
    public Object a(JsonReader jsonReader) throws IOException {
        switch (this.b) {
            case 12:
                kr2 kr2Var = new kr2();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    switch (strNextName) {
                        case "libraryName":
                            kr2Var.d(jsonReader.nextString());
                            break;
                        case "arch":
                            kr2Var.b(jsonReader.nextString());
                            break;
                        case "buildId":
                            kr2Var.c(jsonReader.nextString());
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return kr2Var.a();
            case 13:
                jsonReader.beginObject();
                String strNextString = null;
                byte[] bArrDecode = null;
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    if (strNextName2.equals(ContentDisposition.Parameters.FileName)) {
                        strNextString = jsonReader.nextString();
                        if (strNextString == null) {
                            k530.j("Null filename");
                            return null;
                        }
                    } else if (strNextName2.equals("contents")) {
                        bArrDecode = Base64.decode(jsonReader.nextString(), 2);
                        if (bArrDecode == null) {
                            k530.j("Null contents");
                            return null;
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (strNextString != null && bArrDecode != null) {
                    return new pr2(strNextString, bArrDecode);
                }
                StringBuilder sb = new StringBuilder();
                if (strNextString == null) {
                    sb.append(" filename");
                }
                if (bArrDecode == null) {
                    sb.append(" contents");
                }
                k530.f(rr4.o("Missing required properties:", sb));
                return null;
            default:
                ls2 ls2Var = new ls2();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName3 = jsonReader.nextName();
                    strNextName3.getClass();
                    switch (strNextName3) {
                        case "parameterKey":
                            ls2Var.b(jsonReader.nextString());
                            break;
                        case "templateVersion":
                            ls2Var.c(jsonReader.nextLong());
                            break;
                        case "rolloutVariant":
                            jsonReader.beginObject();
                            String strNextString2 = null;
                            String strNextString3 = null;
                            while (jsonReader.hasNext()) {
                                String strNextName4 = jsonReader.nextName();
                                strNextName4.getClass();
                                if (strNextName4.equals("variantId")) {
                                    strNextString3 = jsonReader.nextString();
                                    if (strNextString3 == null) {
                                        k530.j("Null variantId");
                                        return null;
                                    }
                                } else if (strNextName4.equals("rolloutId")) {
                                    strNextString2 = jsonReader.nextString();
                                    if (strNextString2 == null) {
                                        k530.j("Null rolloutId");
                                        return null;
                                    }
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                            jsonReader.endObject();
                            if (strNextString2 != null && strNextString3 != null) {
                                ls2Var.a = new ns2(strNextString2, strNextString3);
                                break;
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                if (strNextString2 == null) {
                                    sb2.append(" rolloutId");
                                }
                                if (strNextString3 == null) {
                                    sb2.append(" variantId");
                                }
                                k530.f(rr4.o("Missing required properties:", sb2));
                                return null;
                            }
                            break;
                        case "parameterValue":
                            String strNextString4 = jsonReader.nextString();
                            if (strNextString4 == null) {
                                k530.j("Null parameterValue");
                                break;
                            } else {
                                ls2Var.c = strNextString4;
                                break;
                            }
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return ls2Var.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0313  */
    /* JADX WARN: Code duplicated, block: B:103:0x0321  */
    /* JADX WARN: Code duplicated, block: B:105:0x0328  */
    /* JADX WARN: Code duplicated, block: B:108:0x0334  */
    /* JADX WARN: Code duplicated, block: B:109:0x0337  */
    /* JADX WARN: Code duplicated, block: B:112:0x0341  */
    /* JADX WARN: Code duplicated, block: B:115:0x034f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0356  */
    /* JADX WARN: Code duplicated, block: B:120:0x0360  */
    /* JADX WARN: Code duplicated, block: B:72:0x028d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0295  */
    /* JADX WARN: Code duplicated, block: B:75:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:78:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:79:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:82:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:83:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:86:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:87:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:90:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:92:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:93:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:96:0x0302  */
    /* JADX WARN: Code duplicated, block: B:97:0x0309  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v31, types: [android.text.Spannable, android.text.SpannableString] */
    @Override // defpackage.t3e
    public Object apply(Object obj) {
        ?? r13;
        Bitmap bitmapDecodeByteArray;
        String str;
        boolean zContainsKey;
        int i;
        float f;
        int i2;
        String str2;
        int i3;
        String str3;
        float f2;
        String str4;
        int i4;
        String str5;
        float f3;
        int i5;
        String str6;
        float f4;
        String str7;
        int i6;
        boolean z;
        String str8;
        String str9;
        float f5;
        String str10;
        String str11;
        int i7 = 3;
        boolean z2 = true;
        switch (this.b) {
            case 19:
                Bundle bundle = (Bundle) obj;
                ?? charSequence = bundle.getCharSequence(yz6.s);
                if (charSequence != 0) {
                    ArrayList<Bundle> parcelableArrayList = bundle.getParcelableArrayList(yz6.t);
                    if (parcelableArrayList != null) {
                        charSequence = SpannableString.valueOf(charSequence);
                        for (Bundle bundle2 : parcelableArrayList) {
                            int i8 = bundle2.getInt(sv7.a);
                            int i9 = bundle2.getInt(sv7.b);
                            int i10 = bundle2.getInt(sv7.c);
                            int i11 = bundle2.getInt(sv7.d, -1);
                            Bundle bundle3 = bundle2.getBundle(sv7.e);
                            if (i11 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(odu.c);
                                string.getClass();
                                charSequence.setSpan(new odu(string, bundle3.getInt(odu.d)), i8, i9, i10);
                            } else if (i11 == 2) {
                                bundle3.getClass();
                                charSequence.setSpan(new eky(bundle3.getInt(eky.d), bundle3.getInt(eky.e), bundle3.getInt(eky.f)), i8, i9, i10);
                            } else if (i11 == i7) {
                                charSequence.setSpan(new w0g(), i8, i9, i10);
                            } else if (i11 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(bq20.b);
                                string2.getClass();
                                charSequence.setSpan(new bq20(string2), i8, i9, i10);
                            }
                            i7 = 3;
                        }
                    }
                } else {
                    charSequence = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(yz6.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(yz6.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap = (Bitmap) bundle.getParcelable(yz6.w);
                if (bitmap == null) {
                    byte[] byteArray = bundle.getByteArray(yz6.x);
                    if (byteArray != null) {
                        bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                    } else {
                        r13 = charSequence;
                        bitmapDecodeByteArray = null;
                    }
                    str = yz6.y;
                    zContainsKey = bundle.containsKey(str);
                    i = Level.ALL_INT;
                    if (zContainsKey) {
                        str11 = yz6.z;
                        if (bundle.containsKey(str11)) {
                            f = bundle.getFloat(str);
                            i2 = bundle.getInt(str11);
                        } else {
                            f = -3.4028235E38f;
                            i2 = Integer.MIN_VALUE;
                        }
                    } else {
                        f = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                    }
                    str2 = yz6.A;
                    if (bundle.containsKey(str2)) {
                        i3 = bundle.getInt(str2);
                    } else {
                        i3 = Integer.MIN_VALUE;
                    }
                    str3 = yz6.B;
                    if (bundle.containsKey(str3)) {
                        f2 = bundle.getFloat(str3);
                    } else {
                        f2 = -3.4028235E38f;
                    }
                    str4 = yz6.C;
                    if (bundle.containsKey(str4)) {
                        i4 = bundle.getInt(str4);
                    } else {
                        i4 = Integer.MIN_VALUE;
                    }
                    str5 = yz6.E;
                    if (bundle.containsKey(str5)) {
                        str10 = yz6.D;
                        if (bundle.containsKey(str10)) {
                            f3 = bundle.getFloat(str5);
                            i5 = bundle.getInt(str10);
                        } else {
                            f3 = -3.4028235E38f;
                            i5 = Integer.MIN_VALUE;
                        }
                    } else {
                        f3 = -3.4028235E38f;
                        i5 = Integer.MIN_VALUE;
                    }
                    str6 = yz6.F;
                    if (bundle.containsKey(str6)) {
                        f4 = bundle.getFloat(str6);
                    } else {
                        f4 = -3.4028235E38f;
                    }
                    String str12 = yz6.G;
                    float f6 = bundle.containsKey(str12) ? bundle.getFloat(str12) : -3.4028235E38f;
                    str7 = yz6.H;
                    if (bundle.containsKey(str7)) {
                        i6 = bundle.getInt(str7);
                    } else {
                        i6 = -16777216;
                        z2 = false;
                    }
                    int i12 = i6;
                    if (bundle.getBoolean(yz6.I, false)) {
                        z = z2;
                    } else {
                        z = false;
                    }
                    str8 = yz6.J;
                    if (bundle.containsKey(str8)) {
                        i = bundle.getInt(str8);
                    }
                    int i13 = i;
                    str9 = yz6.K;
                    if (bundle.containsKey(str9)) {
                        f5 = bundle.getFloat(str9);
                    } else {
                        f5 = 0.0f;
                    }
                    float f7 = f5;
                    String str13 = yz6.L;
                    return new yz6(r13, alignment2, alignment4, bitmapDecodeByteArray, f, i2, i3, f2, i4, i5, f3, f4, f6, z, i12, i13, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                }
                bitmapDecodeByteArray = bitmap;
                r13 = 0;
                str = yz6.y;
                zContainsKey = bundle.containsKey(str);
                i = Level.ALL_INT;
                if (zContainsKey) {
                    str11 = yz6.z;
                    if (bundle.containsKey(str11)) {
                        f = bundle.getFloat(str);
                        i2 = bundle.getInt(str11);
                    } else {
                        f = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                    }
                } else {
                    f = -3.4028235E38f;
                    i2 = Integer.MIN_VALUE;
                }
                str2 = yz6.A;
                if (bundle.containsKey(str2)) {
                    i3 = bundle.getInt(str2);
                } else {
                    i3 = Integer.MIN_VALUE;
                }
                str3 = yz6.B;
                if (bundle.containsKey(str3)) {
                    f2 = bundle.getFloat(str3);
                } else {
                    f2 = -3.4028235E38f;
                }
                str4 = yz6.C;
                if (bundle.containsKey(str4)) {
                    i4 = bundle.getInt(str4);
                } else {
                    i4 = Integer.MIN_VALUE;
                }
                str5 = yz6.E;
                if (bundle.containsKey(str5)) {
                    str10 = yz6.D;
                    if (bundle.containsKey(str10)) {
                        f3 = bundle.getFloat(str5);
                        i5 = bundle.getInt(str10);
                    } else {
                        f3 = -3.4028235E38f;
                        i5 = Integer.MIN_VALUE;
                    }
                } else {
                    f3 = -3.4028235E38f;
                    i5 = Integer.MIN_VALUE;
                }
                str6 = yz6.F;
                if (bundle.containsKey(str6)) {
                    f4 = bundle.getFloat(str6);
                } else {
                    f4 = -3.4028235E38f;
                }
                String str14 = yz6.G;
                float f8 = bundle.containsKey(str14) ? bundle.getFloat(str14) : -3.4028235E38f;
                str7 = yz6.H;
                if (bundle.containsKey(str7)) {
                    i6 = bundle.getInt(str7);
                } else {
                    i6 = -16777216;
                    z2 = false;
                }
                int i14 = i6;
                if (bundle.getBoolean(yz6.I, false)) {
                    z = false;
                } else {
                    z = z2;
                }
                str8 = yz6.J;
                if (bundle.containsKey(str8)) {
                    i = bundle.getInt(str8);
                }
                int i15 = i;
                str9 = yz6.K;
                if (bundle.containsKey(str9)) {
                    f5 = bundle.getFloat(str9);
                } else {
                    f5 = 0.0f;
                }
                float f9 = f5;
                String str15 = yz6.L;
                return new yz6(r13, alignment2, alignment4, bitmapDecodeByteArray, f, i2, i3, f2, i4, i5, f3, f4, f8, z, i14, i15, f9, bundle.containsKey(str15) ? bundle.getInt(str15) : 0);
            case 20:
                yz6 yz6Var = (yz6) obj;
                Bitmap bitmap2 = yz6Var.d;
                Bundle bundle4 = new Bundle();
                CharSequence charSequence2 = yz6Var.a;
                if (charSequence2 != null) {
                    bundle4.putCharSequence(yz6.s, charSequence2);
                    if (charSequence2 instanceof Spanned) {
                        Spanned spanned = (Spanned) charSequence2;
                        String str16 = sv7.a;
                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                        for (odu oduVar : (odu[]) spanned.getSpans(0, spanned.length(), odu.class)) {
                            oduVar.getClass();
                            Bundle bundle5 = new Bundle();
                            bundle5.putString(odu.c, oduVar.a);
                            bundle5.putInt(odu.d, oduVar.b);
                            arrayList.add(sv7.a(spanned, oduVar, 1, bundle5));
                        }
                        for (eky ekyVar : (eky[]) spanned.getSpans(0, spanned.length(), eky.class)) {
                            ekyVar.getClass();
                            Bundle bundle6 = new Bundle();
                            bundle6.putInt(eky.d, ekyVar.a);
                            bundle6.putInt(eky.e, ekyVar.b);
                            bundle6.putInt(eky.f, ekyVar.c);
                            arrayList.add(sv7.a(spanned, ekyVar, 2, bundle6));
                        }
                        for (w0g w0gVar : (w0g[]) spanned.getSpans(0, spanned.length(), w0g.class)) {
                            arrayList.add(sv7.a(spanned, w0gVar, 3, null));
                        }
                        for (bq20 bq20Var : (bq20[]) spanned.getSpans(0, spanned.length(), bq20.class)) {
                            bq20Var.getClass();
                            Bundle bundle7 = new Bundle();
                            bundle7.putString(bq20.b, bq20Var.a);
                            arrayList.add(sv7.a(spanned, bq20Var, 4, bundle7));
                        }
                        if (!arrayList.isEmpty()) {
                            bundle4.putParcelableArrayList(yz6.t, arrayList);
                        }
                    }
                }
                bundle4.putSerializable(yz6.u, yz6Var.b);
                bundle4.putSerializable(yz6.v, yz6Var.c);
                bundle4.putFloat(yz6.y, yz6Var.e);
                bundle4.putInt(yz6.z, yz6Var.f);
                bundle4.putInt(yz6.A, yz6Var.g);
                bundle4.putFloat(yz6.B, yz6Var.h);
                bundle4.putInt(yz6.C, yz6Var.i);
                bundle4.putInt(yz6.D, yz6Var.n);
                bundle4.putFloat(yz6.E, yz6Var.o);
                bundle4.putFloat(yz6.F, yz6Var.j);
                bundle4.putFloat(yz6.G, yz6Var.k);
                bundle4.putBoolean(yz6.I, yz6Var.l);
                bundle4.putInt(yz6.H, yz6Var.m);
                bundle4.putInt(yz6.J, yz6Var.p);
                bundle4.putFloat(yz6.K, yz6Var.q);
                bundle4.putInt(yz6.L, yz6Var.r);
                if (bitmap2 != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ln1.F(bitmap2.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                    bundle4.putByteArray(yz6.x, byteArrayOutputStream.toByteArray());
                }
                return bundle4;
            case 21:
                return Integer.valueOf(((yz6) obj).r);
            default:
                long j = ((u17) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
        }
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        gz0 gz0Var = (gz0) obj;
        switch (this.b) {
            case 23:
                gz0Var.getClass();
                break;
            case 24:
                gz0Var.getClass();
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                gz0Var.getClass();
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                gz0Var.getClass();
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                gz0Var.getClass();
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                gz0Var.getClass();
                break;
            default:
                gz0Var.getClass();
                break;
        }
    }
}
