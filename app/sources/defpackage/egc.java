package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.util.Patterns;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.passport.StampBookActivity;
import com.alltrails.alltrails.ui.user.stats.v2.UserStatsV2Activity;
import com.alltrails.feature.yearinreview.ui.YearInReviewActivity;
import com.mapbox.common.MapboxServices;
import com.mapbox.maps.MapboxMap;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class egc implements x300, cje, ga3, bfq, tl6, nfy, p620, ji60, e0l, qcg {
    public static nj30 B;
    public static Map c;
    public static Map d;
    public static Map e;
    public static JSONObject f;
    public static boolean g;
    public static final egc b = new egc();
    public static final egc h = new egc();
    public static final egc i = new egc();
    public static final egc j = new egc();
    public static final egc k = new egc();
    public static final ri9 l = new ri9(2000);
    public static final egc m = new egc();
    public static final egc n = new egc();
    public static final egc o = new egc();
    public static final egc p = new egc();
    public static final egc q = new egc();
    public static final egc r = new egc();
    public static final egc s = new egc();
    public static final egc t = new egc();
    public static final egc u = new egc();
    public static final egc v = new egc();
    public static final egc w = new egc();
    public static final egc x = new egc();
    public static final egc y = new egc();
    public static final egc z = new egc();
    public static final egc A = new egc();
    public static final egc C = new egc();

    public egc(w5u w5uVar) {
    }

    public static void E(uyd uydVar) {
        View viewFindViewById = uydVar.v.findViewById(R.id.text_input_end_icon);
        ViewGroup.LayoutParams layoutParams = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.gravity = 80;
            viewFindViewById.setLayoutParams(layoutParams2);
        }
    }

    public static final float[] G(String str, JSONObject jSONObject) {
        if (!qp6.a.contains(egc.class)) {
            try {
                str.getClass();
                if (g) {
                    float[] fArr = new float[30];
                    for (int i2 = 0; i2 < 30; i2++) {
                        fArr[i2] = 0.0f;
                    }
                    try {
                        String lowerCase = str.toLowerCase();
                        lowerCase.getClass();
                        JSONObject jSONObject2 = new JSONObject(jSONObject.optJSONObject("view").toString());
                        String strOptString = jSONObject.optString("screenname");
                        JSONArray jSONArray = new JSONArray();
                        egc egcVar = b;
                        egcVar.S(jSONObject2, jSONArray);
                        egcVar.V(fArr, egcVar.R(jSONObject2));
                        JSONObject jSONObjectH = egcVar.H(jSONObject2);
                        if (jSONObjectH != null) {
                            strOptString.getClass();
                            String string = jSONObject2.toString();
                            string.getClass();
                            egcVar.V(fArr, egcVar.P(jSONObjectH, jSONArray, strOptString, string, lowerCase));
                            return fArr;
                        }
                    } catch (JSONException unused) {
                    }
                }
            } catch (Throwable th) {
                qp6.a(egc.class, th);
                return null;
            }
        }
        return null;
    }

    public static final String I(String str, String str2, String str3) {
        if (qp6.a.contains(egc.class)) {
            return null;
        }
        try {
            str.getClass();
            str2.getClass();
            str3.getClass();
            String lowerCase = (str3 + " | " + str2 + ", " + str).toLowerCase();
            lowerCase.getClass();
            return lowerCase;
        } catch (Throwable th) {
            qp6.a(egc.class, th);
            return null;
        }
    }

    public static final void J(File file) {
        if (qp6.a.contains(egc.class)) {
            return;
        }
        try {
            try {
                f = new JSONObject();
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[fileInputStream.available()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                f = new JSONObject(new String(bArr, Charsets.UTF_8));
                c = sjk.e(new Pair("ENGLISH", "1"), new Pair("GERMAN", "2"), new Pair("SPANISH", "3"), new Pair("JAPANESE", "4"));
                d = sjk.e(new Pair("VIEW_CONTENT", "0"), new Pair("SEARCH", "1"), new Pair("ADD_TO_CART", "2"), new Pair("ADD_TO_WISHLIST", "3"), new Pair("INITIATE_CHECKOUT", "4"), new Pair("ADD_PAYMENT_INFO", "5"), new Pair("PURCHASE", "6"), new Pair("LEAD", "7"), new Pair("COMPLETE_REGISTRATION", "8"));
                e = sjk.e(new Pair("BUTTON_TEXT", "1"), new Pair("PAGE_TITLE", "2"), new Pair("RESOLVED_DOCUMENT_LINK", "3"), new Pair("BUTTON_ID", "4"));
                g = true;
            } catch (Throwable th) {
                qp6.a(egc.class, th);
            }
        } catch (Exception unused) {
        }
    }

    public static cci W(List list) {
        double[][] dArrM0 = x2j.m0(list);
        List listJ = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
        Double dValueOf = Double.valueOf(100000.0d);
        return new cci(new cuq(dArrM0, new guq(listJ, iz4.j(dValueOf, dValueOf))), false, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f A[PHI: r11
  0x006f: PHI (r11v16 int) = (r11v0 int), (r11v6 int), (r11v7 int) binds: [B:38:0x006d, B:48:0x0087, B:47:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:72:0x0103  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public void A(tfg tfgVar, o7l o7lVar, jl4 jl4Var, Function1 function1, e9g e9gVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        int i6;
        int i7;
        boolean zJ;
        boolean z2;
        o7l o7lVar3;
        e9g e9gVar2;
        f6s f6sVarE;
        boolean z3;
        Object objO0;
        int i8;
        int i9;
        e9g e9gVar3 = e9gVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-359874041);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(tfgVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 == 0) {
            if ((i2 & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i5 = i4 | 384;
            if ((i2 & 3072) != 0) {
                if (wceVar.h(jl4Var)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            if ((i2 & 24576) != 0) {
                if (wceVar.j(function1)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i5 |= i8;
            }
            i6 = i3 & 32;
            i7 = 196608;
            if (i6 == 0) {
                i5 |= i7;
            } else if ((196608 & i2) == 0) {
                if ((262144 & i2) == 0) {
                    zJ = wceVar.h(e9gVar3);
                } else {
                    zJ = wceVar.j(e9gVar3);
                }
                if (zJ) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i5 |= i7;
            }
            if ((74899 & i5) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i5 & 1, z2)) {
                if (i10 != 0) {
                    o7lVar2 = l7l.b;
                }
                if (i6 != 0) {
                    e9gVar3 = a9g.b;
                }
                z3 = (i5 & 14) == 4;
                objO0 = wceVar.o0();
                if (z3 || objO0 == qk5.a) {
                    objO0 = new wl(tfgVar, b2);
                    wceVar.R0(objO0);
                }
                e9g e9gVar4 = e9gVar3;
                c5q.g(yhv.c(o7lVar2, false, (Function1) objO0), new j42(8.0f, false, null), new j42(8.0f, false, null), null, 0, 0, szr.K(-758399700, wceVar, new kzh((Object) tfgVar, (Object) jl4Var, (Object) e9gVar4, (Object) function1, (byte) 3)), wceVar, 1573296, 56);
                o7l o7lVar4 = o7lVar2;
                e9gVar2 = e9gVar4;
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                e9gVar2 = e9gVar3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(this, tfgVar, o7lVar3, jl4Var, function1, e9gVar2, i2, i3, (byte) 2);
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        i5 = i4 | 384;
        if ((i2 & 3072) != 0) {
            if (wceVar.h(jl4Var)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i5 |= i9;
        }
        if ((i2 & 24576) != 0) {
            if (wceVar.j(function1)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i5 |= i8;
        }
        i6 = i3 & 32;
        i7 = 196608;
        if (i6 == 0) {
            i5 |= i7;
        } else if ((196608 & i2) == 0) {
            if ((262144 & i2) == 0) {
                zJ = wceVar.h(e9gVar3);
            } else {
                zJ = wceVar.j(e9gVar3);
            }
            if (zJ) {
                i7 = 131072;
            } else {
                i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i5 |= i7;
        }
        if ((74899 & i5) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i5 & 1, z2)) {
            if (i10 != 0) {
                o7lVar2 = l7l.b;
            }
            if (i6 != 0) {
                e9gVar3 = a9g.b;
            }
            if ((i5 & 14) == 4) {
            }
            objO0 = wceVar.o0();
            if (z3) {
                objO0 = new wl(tfgVar, b2);
                wceVar.R0(objO0);
            } else {
                objO0 = new wl(tfgVar, b2);
                wceVar.R0(objO0);
            }
            e9g e9gVar5 = e9gVar3;
            c5q.g(yhv.c(o7lVar2, false, (Function1) objO0), new j42(8.0f, false, null), new j42(8.0f, false, null), null, 0, 0, szr.K(-758399700, wceVar, new kzh((Object) tfgVar, (Object) jl4Var, (Object) e9gVar5, (Object) function1, (byte) 3)), wceVar, 1573296, 56);
            o7l o7lVar5 = o7lVar2;
            e9gVar2 = e9gVar5;
            o7lVar3 = o7lVar5;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            e9gVar2 = e9gVar3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr(this, tfgVar, o7lVar3, jl4Var, function1, e9gVar2, i2, i3, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    public void B(cpy cpyVar, ufx ufxVar, o7l o7lVar, uiy uiyVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        int iOrdinal;
        int i6;
        boolean z2;
        uiy uiyVar2;
        o7l o7lVar3;
        f6s f6sVarE;
        int i7;
        o7l o7lVar4;
        cpyVar.getClass();
        ufxVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1756942190);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(cpyVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(ufxVar) ? 32 : 16;
        }
        int i8 = i3 & 4;
        if (i8 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if (uiyVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = uiyVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i4 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i8 != 0) {
                    o7lVar4 = l7l.b;
                    i7 = i5;
                } else {
                    i7 = i5;
                    o7lVar4 = o7lVar2;
                }
                if (i7 != 0) {
                    uiyVar2 = uiy.Size100;
                } else {
                    uiyVar2 = uiyVar;
                }
                vlf.u.I(cpyVar, o7lVar4, null, ufxVar, uiyVar2, 0, 0, null, null, null, wceVar, (i4 & 14) | ((i4 >> 3) & SyslogConstants.LOG_ALERT) | ((i4 << 6) & 7168) | ((i4 << 3) & 57344), 0, 996);
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                uiyVar2 = uiyVar;
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi((byte) 4, i2, i3, (Object) this, (Object) cpyVar, (Object) ufxVar, (Object) o7lVar3, (Object) uiyVar2);
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            if (uiyVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = uiyVar.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i4 |= i6;
        }
        if ((i4 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i4 & 1, z2)) {
            if (i8 != 0) {
                o7lVar4 = l7l.b;
                i7 = i5;
            } else {
                i7 = i5;
                o7lVar4 = o7lVar2;
            }
            if (i7 != 0) {
                uiyVar2 = uiy.Size100;
            } else {
                uiyVar2 = uiyVar;
            }
            vlf.u.I(cpyVar, o7lVar4, null, ufxVar, uiyVar2, 0, 0, null, null, null, wceVar, (i4 & 14) | ((i4 >> 3) & SyslogConstants.LOG_ALERT) | ((i4 << 6) & 7168) | ((i4 << 3) & 57344), 0, 996);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            uiyVar2 = uiyVar;
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi((byte) 4, i2, i3, (Object) this, (Object) cpyVar, (Object) ufxVar, (Object) o7lVar3, (Object) uiyVar2);
        }
    }

    public void C(q9 q9Var, rk5 rk5Var, int i2) {
        int i3;
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(118505456);
        int i4 = i2 & 6;
        kdu kduVar = kdu.a;
        if (i4 == 0) {
            i3 = (wceVar.h(kduVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(q9Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(null) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarA = kduVar.a(1.0f, l7lVar, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarA);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.t(q9Var.a, q9Var.b, l7lVar, false, null, null, null, null, null, null, 2, 3, null, 0, wceVar, 384, 432, 26616);
            wceVar = wceVar;
            wceVar.F0(2004621509);
            wceVar.w(false);
            b2 = 1;
            wceVar.w(true);
        } else {
            b2 = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(this, q9Var, i2, b2);
        }
    }

    public void D(dvh dvhVar) {
        dvhVar.a();
    }

    @Override // defpackage.x300
    public tfg F(w100 w100Var) {
        vei veiVarB = a.b();
        boolean z2 = w100Var.a;
        boolean z3 = w100Var.b;
        hel helVar = w100Var.c;
        if (z2) {
            veiVarB.add(y000.a);
        } else {
            veiVarB.add(z000.a);
        }
        veiVarB.add(g100.a);
        y29 y29Var = zfx.b;
        y29Var.getClass();
        float f2 = y29.G;
        veiVarB.add(new o100(f2));
        veiVarB.add(q100.a);
        veiVarB.add(h100.a);
        veiVarB.add(b100.a);
        if (helVar instanceof ydl) {
            veiVarB.add(u000.a);
        }
        s000 s000Var = s000.AboutTheRoute;
        vei veiVarB2 = a.b();
        veiVarB2.add(p100.a);
        if (helVar instanceof gel) {
            veiVarB2.add(f100.a);
        }
        veiVarB2.add(new k100(s000Var));
        boolean z4 = w100Var.e && !z3;
        vei veiVarB3 = a.b();
        if (!z3) {
            veiVarB3.add(l000.a);
        }
        veiVarB3.add(o000.a);
        tfg tfgVarC0 = isg.c0(a.a(veiVarB3));
        y29Var.getClass();
        veiVarB2.add(new r000(tfgVarC0, 0.0f, y29.C, z4 ? 0.0f : f2));
        if (z4) {
            veiVarB2.add(new o100(y29.E));
            veiVarB2.add(j000.a);
        }
        vei veiVarA = a.a(veiVarB2);
        if (!veiVarA.isEmpty()) {
            veiVarB.add(new t000(s000Var));
            veiVarB.addAll(veiVarA);
        }
        veiVarB.add(new i000(0));
        s000 s000Var2 = s000.WeatherAndTrailConditions;
        vei veiVarB4 = a.b();
        if (!z3) {
            veiVarB4.add(v000.a);
            veiVarB4.add(new k100(s000Var2));
        }
        vei veiVarA2 = a.a(veiVarB4);
        boolean zIsEmpty = veiVarA2.isEmpty();
        x000 x000Var = x000.a;
        if (!zIsEmpty) {
            veiVarB.add(x000Var);
            if (s000Var2 != null) {
                veiVarB.add(new t000(s000Var2));
            }
            veiVarB.addAll(veiVarA2);
        }
        s000 s000Var3 = s000.PlanYourVisit;
        vei veiVarB5 = a.b();
        veiVarB5.add(e100.a);
        v30 v30Var = w100Var.f;
        if (v30Var != null) {
            veiVarB5.add(new i100(v30Var.a, f2));
        }
        veiVarB5.add(new k100(s000Var3));
        vei veiVarA3 = a.a(veiVarB5);
        if (!veiVarA3.isEmpty()) {
            veiVarB.add(x000Var);
            veiVarB.add(new t000(s000Var3));
            veiVarB.addAll(veiVarA3);
        }
        veiVarB.add(new i000(1));
        vei veiVarB6 = a.b();
        veiVarB6.add(n100.a);
        vei veiVarA4 = a.a(veiVarB6);
        if (!veiVarA4.isEmpty()) {
            veiVarB.add(x000Var);
            veiVarB.addAll(veiVarA4);
        }
        return isg.c0(a.a(veiVarB));
    }

    public JSONObject H(JSONObject jSONObject) {
        int length;
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return jSONObject;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    jSONObject2.getClass();
                    JSONObject jSONObjectH = H(jSONObject2);
                    if (jSONObjectH != null) {
                        return jSONObjectH;
                    }
                    if (i3 >= length) {
                        break;
                    }
                    i2 = i3;
                }
            }
        } catch (JSONException unused) {
        } catch (Throwable th) {
            qp6.a(this, th);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0169  */
    /* JADX WARN: Code duplicated, block: B:63:0x016c  */
    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList K(List list) {
        int i2;
        int i3;
        List listM0;
        List list2;
        List listC;
        int i4;
        boolean z2;
        int i5 = 1;
        int size = list.size() - 1;
        List list3 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
        Iterator it = list3.iterator();
        int i6 = 0;
        int i7 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i8 = i7 + 1;
            if (i7 < 0) {
                iz4.p();
                throw null;
            }
            List list4 = (List) next;
            long j2 = -(((long) i7) + 1);
            int i9 = 2;
            if (list4.size() < 2) {
                listC = a.c(W(list4));
                i3 = i5;
                it = it;
                i7 = i7;
            } else {
                double[] dArrG = w5u.g(list4);
                double dI = w52.I(dArrG);
                if (dI > 40233.61244731408d) {
                    i2 = 7;
                } else {
                    i2 = dI > 1609.3444978925634d ? 5 : 3;
                }
                int i10 = i2 - 2;
                if (i10 < 0) {
                    i10 = i6;
                }
                int length = dArrG.length - i5;
                if (length < i5) {
                    listM0 = CollectionsKt.M0(new IntRange(i6, length, i5));
                    i3 = i5;
                    it = it;
                } else {
                    Integer[] numArr = {Integer.valueOf(i6), Integer.valueOf(length)};
                    TreeSet treeSet = new TreeSet();
                    w52.S(numArr, treeSet);
                    int length2 = dArrG.length - 2;
                    if (length2 < 0) {
                        length2 = i6;
                    }
                    int iD = ixr.d(i10, i6, length2);
                    double dI2 = w52.I(dArrG);
                    if (iD == 0 || dI2 <= 0.0d) {
                        i3 = i5;
                        it = it;
                        listM0 = CollectionsKt.M0(treeSet);
                    } else {
                        double d2 = dI2 / ((double) (iD + 1));
                        if (i5 <= iD) {
                            int i11 = i5;
                            int i12 = i11;
                            while (true) {
                                double d3 = ((double) i11) * d2;
                                int length3 = dArrG.length / i9;
                                i3 = i12;
                                int length4 = dArrG.length - 1;
                                double d4 = Double.MAX_VALUE;
                                int i13 = i3;
                                while (i13 < length4) {
                                    double d5 = d3;
                                    if (!treeSet.contains(Integer.valueOf(i13))) {
                                        double dAbs = Math.abs(dArrG[i13] - d5);
                                        if (dAbs < d4) {
                                            d4 = dAbs;
                                            length3 = i13;
                                        }
                                    }
                                    i13++;
                                    d3 = d5;
                                }
                                treeSet.add(Integer.valueOf(length3));
                                if (i11 == iD) {
                                    break;
                                }
                                i11++;
                                i12 = i3;
                                i9 = 2;
                            }
                        } else {
                            i3 = i5;
                        }
                        listM0 = CollectionsKt.M0(treeSet);
                    }
                }
                if (listM0.size() < 2) {
                    listC = a.c(W(list4));
                } else {
                    Iterator it2 = listM0.iterator();
                    if (it2.hasNext()) {
                        ArrayList arrayList2 = new ArrayList();
                        Object next2 = it2.next();
                        while (it2.hasNext()) {
                            Object next3 = it2.next();
                            arrayList2.add(W(list4.subList(((Number) next2).intValue(), ((Number) next3).intValue() + 1)));
                            next2 = next3;
                        }
                        list2 = arrayList2;
                    } else {
                        listC = y9a.b;
                    }
                    i4 = i7;
                    wbv wbvVarB = vbv.b(wbv.Companion, i4);
                    if (i4 < size) {
                        z2 = i3;
                    } else {
                        z2 = 0;
                    }
                    arrayList.add(new r0u(j2, null, null, list2, wbvVarB, z2, false, 416));
                    i7 = i8;
                    it = it;
                    i5 = i3;
                    i6 = 0;
                }
            }
            list2 = listC;
            i4 = i7;
            wbv wbvVarB2 = vbv.b(wbv.Companion, i4);
            if (i4 < size) {
                z2 = i3;
            } else {
                z2 = 0;
            }
            arrayList.add(new r0u(j2, null, null, list2, wbvVarB2, z2, false, 416));
            i7 = i8;
            it = it;
            i5 = i3;
            i6 = 0;
        }
        return arrayList;
    }

    public void L(aa3 aa3Var, Function1 function1, rk5 rk5Var, int i2) {
        aa3 aa3Var2;
        Function1 function2 = function1;
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2120577819);
        int i3 = i2 | (wceVar.h(aa3Var) ? 4 : 2) | (wceVar.j(function2) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            i1r i1rVarZ = chj.Z(aa3Var.h());
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(new fp9(0.0f), vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Unit unit = Unit.a;
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z2 = i4 == 32;
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (z2 || objO1 == pk5Var) {
                objO1 = new hv1((byte) 5, continuation, function2);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit, (Function2) objO1);
            boolean z3 = i4 == 32;
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new kp5(function2, (byte) 15);
                wceVar.R0(objO2);
            }
            yg8.b(0, 1, wceVar, (Function0) objO2, false);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarV = szr.V(phw.d(l7lVar, 1.0f), szr.L(wceVar), 14);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarV, py8.d.d(wceVar), bb20.k);
            float f2 = ((fp9) uhlVar.getValue()).b;
            zfx.b.getClass();
            float f3 = y29.G;
            o7l o7lVarO = o41.O(o41.Y(ut3.J0(o7lVarN, f3, 0.0f, f3, f2, 2)));
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarO);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.j;
            o7l o7lVarN2 = yg8.n(l7lVar, wy8.d.d(wceVar), pwt.a);
            mx8 mx8Var2 = mx8.a;
            bx8 bx8Var = bx8.D;
            a8g a8gVar = a8g.SMALL;
            String strD0 = uq50.d0(wceVar, R.string.subscription_retention_close_content_desc);
            String strD1 = uq50.d0(wceVar, R.string.subscription_retention_close_on_click_label);
            boolean z4 = i4 == 32;
            Object objO3 = wceVar.o0();
            if (z4 || objO3 == pk5Var) {
                objO3 = new kp5(function2, (byte) 16);
                wceVar.R0(objO3);
            }
            vlfVar.r(bx8Var, strD0, strD1, o7lVarN2, false, a8gVar, null, null, (Function0) objO3, wceVar, 196608, 208);
            e78.d(wceVar, phw.g(l7lVar, 28.0f));
            aa3Var2 = aa3Var;
            hj30.c(i1rVarZ, aa3Var2 instanceof w54 ? ((w54) aa3Var2).d() : null, wceVar, 0);
            e78.d(wceVar, phw.g(l7lVar, y29.D));
            hj30.s(aa3Var2, wceVar, i3 & 14);
            e78.d(wceVar, phw.g(l7lVar, f3));
            x05 x05VarA2 = v05.a(new j42(y29.I, true, new b31((byte) 25)), ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            wceVar.F0(-479008035);
            for (nhc nhcVar : aa3Var2.g()) {
                sm30.h(nhcVar.a, nhcVar.b, wceVar, 0);
            }
            byte b2 = 0;
            jwo.r(wceVar, false, true, true);
            gfc gfcVarC = aa3Var2 instanceof kjf ? ((kjf) aa3Var2).c() : null;
            if (gfcVarC == null) {
                wceVar.F0(1713780324);
                wceVar.w(false);
                function2 = function1;
            } else {
                wceVar.F0(1713780325);
                Object objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    objO4 = new edc(uhlVar, b2);
                    wceVar.R0(objO4);
                }
                function2 = function1;
                hj30.D(gfcVarC, function2, (Function1) objO4, wceVar, ((i3 << 3) & 896) | 3078);
                Unit unit2 = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            aa3Var2 = aa3Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(this, aa3Var2, function2, i2, (byte) 26);
        }
    }

    /* JADX WARN: Type inference failed for: r15v4, types: [drx] */
    /* JADX WARN: Type inference failed for: r4v9, types: [crx] */
    /* JADX WARN: Type inference failed for: r7v7, types: [drx] */
    /* JADX WARN: Type inference failed for: r8v1, types: [crx] */
    /* JADX WARN: Type inference failed for: r9v8, types: [crx] */
    public void M(jk8 jk8Var, final tnt tntVar, o7l o7lVar, hrx hrxVar, rk5 rk5Var, int i2) {
        hrx hrxVar2;
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(846420025);
        int i4 = (wceVar.h(jk8Var) ? 4 : 2) | i2 | (wceVar.j(tntVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i4 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        int i5 = i4 | 1024;
        if (wceVar.t0(i5 & 1, (i5 & 1171) != 1170)) {
            wceVar.y0();
            Continuation continuation = null;
            if ((i2 & 1) == 0 || wceVar.R()) {
                el20 el20Var = (el20) tntVar.b;
                ol20 ol20VarA = r7j.a(wceVar);
                if (ol20VarA == null) {
                    k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    hrxVar2 = (hrx) s9j.A(ol20VarA, tos.a.b(hrx.class), null, el20Var, ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b);
                    i3 = i5 & (-7169);
                }
            } else {
                wceVar.w0();
                i3 = i5 & (-7169);
                hrxVar2 = hrxVar;
            }
            wceVar.x();
            uhl uhlVarU = hvo.u(hrxVar2.i, wceVar, 0);
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            int i6 = i3 & 14;
            wv7.H(jk8Var, e1iVarA, wceVar, i6);
            wv7.I(jk8Var, e1iVarA, wceVar, i6);
            Boolean boolValueOf = Boolean.valueOf(jk8Var.a());
            boolean zJ = (i6 == 4) | wceVar.j(hrxVar2);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new h7x(jk8Var, hrxVar2, continuation, (byte) 5);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, boolValueOf, (Function2) objO0);
            Boolean boolValueOf2 = Boolean.valueOf(jk8Var.a());
            boolean zJ2 = (i6 == 4) | wceVar.j(hrxVar2);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new mdw(jk8Var, hrxVar2, HttpConstants.CR);
                wceVar.R0(objO1);
            }
            d0f.i(boolValueOf2, null, (Function1) objO1, wceVar, 0);
            final Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            boolean zH = wceVar.h(hrxVar2) | wceVar.h(context);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                final byte b2 = 0;
                final byte b3 = 1;
                final byte b4 = 2;
                objO2 = new brx(new Function0() { // from class: crx
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b5 = b2;
                        Context context2 = context;
                        tnt tntVar2 = tntVar;
                        switch (b5) {
                            case 0:
                                phm phmVar = (phm) tntVar2.c;
                                context2.getClass();
                                ws10 ws10Var = ((s9) phmVar.d).a.k;
                                ws10Var.getClass();
                                int i7 = UserStatsV2Activity.q;
                                context2.startActivity(mbj.c0(context2, ws10Var.p(), ws10Var.q(), null));
                                Unit unit = Unit.a;
                                break;
                            case 1:
                                phm phmVar2 = (phm) tntVar2.c;
                                context2.getClass();
                                ((in) ((hn) phmVar2.c)).getClass();
                                int i8 = StampBookActivity.s;
                                context2.startActivity(new Intent(context2, (Class<?>) StampBookActivity.class));
                                break;
                            default:
                                phm phmVar3 = (phm) tntVar2.c;
                                context2.getClass();
                                ((in) ((hn) phmVar3.c)).getClass();
                                int i9 = YearInReviewActivity.g;
                                context2.startActivity(new Intent(context2, (Class<?>) YearInReviewActivity.class));
                                break;
                        }
                        return Unit.a;
                    }
                }, new Function0() { // from class: crx
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b5 = b3;
                        Context context2 = context;
                        tnt tntVar2 = tntVar;
                        switch (b5) {
                            case 0:
                                phm phmVar = (phm) tntVar2.c;
                                context2.getClass();
                                ws10 ws10Var = ((s9) phmVar.d).a.k;
                                ws10Var.getClass();
                                int i7 = UserStatsV2Activity.q;
                                context2.startActivity(mbj.c0(context2, ws10Var.p(), ws10Var.q(), null));
                                Unit unit = Unit.a;
                                break;
                            case 1:
                                phm phmVar2 = (phm) tntVar2.c;
                                context2.getClass();
                                ((in) ((hn) phmVar2.c)).getClass();
                                int i8 = StampBookActivity.s;
                                context2.startActivity(new Intent(context2, (Class<?>) StampBookActivity.class));
                                break;
                            default:
                                phm phmVar3 = (phm) tntVar2.c;
                                context2.getClass();
                                ((in) ((hn) phmVar3.c)).getClass();
                                int i9 = YearInReviewActivity.g;
                                context2.startActivity(new Intent(context2, (Class<?>) YearInReviewActivity.class));
                                break;
                        }
                        return Unit.a;
                    }
                }, new zs4((byte) 12, context, tntVar), new Function1() { // from class: drx
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        byte b5 = b2;
                        Context context2 = context;
                        tnt tntVar2 = tntVar;
                        q30 q30Var = (q30) obj;
                        switch (b5) {
                            case 0:
                                phm phmVar = (phm) tntVar2.c;
                                long j2 = q30Var.a;
                                context2.getClass();
                                ((in) ((hn) phmVar.c)).getClass();
                                v2y v2yVar = gn.a;
                                gn.e(context2, bi6.ChallengeUi, String.valueOf(j2), bpg.ChallengeActivityCard, false);
                                break;
                            default:
                                phm phmVar2 = (phm) tntVar2.c;
                                long j3 = q30Var.a;
                                context2.getClass();
                                ((in) ((hn) phmVar2.c)).getClass();
                                v2y v2yVar2 = gn.a;
                                gn.e(context2, bi6.ChallengeUi, String.valueOf(j3), bpg.ChallengeActivityCard, true);
                                break;
                        }
                        return Unit.a;
                    }
                }, new Function1() { // from class: drx
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        byte b5 = b3;
                        Context context2 = context;
                        tnt tntVar2 = tntVar;
                        q30 q30Var = (q30) obj;
                        switch (b5) {
                            case 0:
                                phm phmVar = (phm) tntVar2.c;
                                long j2 = q30Var.a;
                                context2.getClass();
                                ((in) ((hn) phmVar.c)).getClass();
                                v2y v2yVar = gn.a;
                                gn.e(context2, bi6.ChallengeUi, String.valueOf(j2), bpg.ChallengeActivityCard, false);
                                break;
                            default:
                                phm phmVar2 = (phm) tntVar2.c;
                                long j3 = q30Var.a;
                                context2.getClass();
                                ((in) ((hn) phmVar2.c)).getClass();
                                v2y v2yVar2 = gn.a;
                                gn.e(context2, bi6.ChallengeUi, String.valueOf(j3), bpg.ChallengeActivityCard, true);
                                break;
                        }
                        return Unit.a;
                    }
                }, new Function0() { // from class: crx
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b5 = b4;
                        Context context2 = context;
                        tnt tntVar2 = tntVar;
                        switch (b5) {
                            case 0:
                                phm phmVar = (phm) tntVar2.c;
                                context2.getClass();
                                ws10 ws10Var = ((s9) phmVar.d).a.k;
                                ws10Var.getClass();
                                int i7 = UserStatsV2Activity.q;
                                context2.startActivity(mbj.c0(context2, ws10Var.p(), ws10Var.q(), null));
                                Unit unit = Unit.a;
                                break;
                            case 1:
                                phm phmVar2 = (phm) tntVar2.c;
                                context2.getClass();
                                ((in) ((hn) phmVar2.c)).getClass();
                                int i8 = StampBookActivity.s;
                                context2.startActivity(new Intent(context2, (Class<?>) StampBookActivity.class));
                                break;
                            default:
                                phm phmVar3 = (phm) tntVar2.c;
                                context2.getClass();
                                ((in) ((hn) phmVar3.c)).getClass();
                                int i9 = YearInReviewActivity.g;
                                context2.startActivity(new Intent(context2, (Class<?>) YearInReviewActivity.class));
                                break;
                        }
                        return Unit.a;
                    }
                });
                wceVar.R0(objO2);
            }
            r2j.r((frx) uhlVarU.getValue(), e1iVarA, (brx) objO2, (onu) tntVar.d, o7lVar, wceVar, 57344 & (i3 << 6));
        } else {
            wceVar.w0();
            hrxVar2 = hrxVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mr7(this, jk8Var, tntVar, o7lVar, hrxVar2, i2);
        }
    }

    public void N(fvs fvsVar, Function0 function0, Function2 function2, Function1 function1, Function0 function3, rk5 rk5Var, int i2) {
        dol dolVar;
        function0.getClass();
        function2.getClass();
        function1.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1516730363);
        int i3 = i2 | (wceVar.j(fvsVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            dol dolVarP = ghj.P(new vwl[0], wceVar);
            uhl uhlVarD0 = ut3.d0(fvsVar.n, wceVar, 0);
            nus nusVar = nus.INSTANCE;
            boolean zJ = ((i3 & 14) == 4 || wceVar.j(fvsVar)) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 896) == 256) | wceVar.j(dolVarP) | ((i3 & 7168) == 2048) | ((i3 & 57344) == 16384) | wceVar.h(uhlVarD0);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                dolVar = dolVarP;
                tx4 tx4Var = new tx4(fvsVar, function0, function2, dolVar, function1, function3, uhlVarD0);
                wceVar.R0(tx4Var);
                objO0 = tx4Var;
            } else {
                dolVar = dolVarP;
            }
            p45.h(dolVar, nusVar, null, null, null, null, null, null, null, (Function1) objO0, wceVar, 48, 2044);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(this, fvsVar, function0, function2, function1, function3, i2, (byte) 26);
        }
    }

    public boolean O(String[] strArr, String[] strArr2) {
        if (!qp6.a.contains(this)) {
            try {
                int length = strArr.length;
                int i2 = 0;
                while (i2 < length) {
                    String str = strArr[i2];
                    i2++;
                    int length2 = strArr2.length;
                    int i3 = 0;
                    while (i3 < length2) {
                        String str2 = strArr2[i3];
                        i3++;
                        if (StringsKt.L(str2, str, false)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                qp6.a(this, th);
                return false;
            }
        }
        return false;
    }

    public float[] P(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float[] fArr;
        float[] fArr2 = null;
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            float[] fArr3 = new float[30];
            int i2 = 0;
            while (true) {
                if (i2 >= 30) {
                    break;
                }
                fArr3[i2] = 0.0f;
                i2++;
                qp6.a(this, th);
                return fArr;
            }
            int length = jSONArray.length();
            boolean z2 = true;
            fArr3[3] = length > 1 ? length - 1.0f : 0.0f;
            try {
                int length2 = jSONArray.length();
                if (length2 > 0) {
                    int i3 = 0;
                    while (true) {
                        int i4 = i3 + 1;
                        fArr = fArr2;
                        try {
                            try {
                                JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                                jSONObject2.getClass();
                                boolean z3 = z2;
                                if (!qp6.a.contains(this)) {
                                    try {
                                        if (((jSONObject2.optInt("classtypebitmask") & 1) << 5) > 0) {
                                            fArr3[9] = fArr3[9] + 1.0f;
                                        }
                                    } catch (Throwable th) {
                                        qp6.a(this, th);
                                    }
                                }
                                if (i4 >= length2) {
                                    break;
                                }
                                i3 = i4;
                                fArr2 = fArr;
                                z2 = z3;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (JSONException unused) {
                        }
                    }
                } else {
                    fArr = null;
                }
            } catch (JSONException unused2) {
            }
            fArr3[13] = -1.0f;
            fArr3[14] = -1.0f;
            String str4 = str + '|' + str3;
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            X(jSONObject, sb2, sb);
            String string = sb.toString();
            String string2 = sb2.toString();
            fArr3[15] = U("COMPLETE_REGISTRATION", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
            fArr3[16] = U("COMPLETE_REGISTRATION", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
            fArr3[17] = U("COMPLETE_REGISTRATION", "BUTTON_ID", string) ? 1.0f : 0.0f;
            fArr3[18] = StringsKt.L(str2, "password", false) ? 1.0f : 0.0f;
            fArr3[19] = T("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2) ? 1.0f : 0.0f;
            fArr3[20] = T("(?i)(sign in)|login|signIn", str2) ? 1.0f : 0.0f;
            fArr3[21] = T("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2) ? 1.0f : 0.0f;
            fArr3[22] = U("PURCHASE", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
            fArr3[24] = U("PURCHASE", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
            fArr3[25] = T("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2) ? 1.0f : 0.0f;
            fArr3[27] = T("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4) ? 1.0f : 0.0f;
            fArr3[28] = U("LEAD", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
            fArr3[29] = U("LEAD", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
            return fArr3;
        } catch (Throwable th3) {
            th = th3;
            fArr = null;
        }
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) {
        return Integer.valueOf(((pbt) obj).string());
    }

    public float[] R(JSONObject jSONObject) {
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            int i2 = 0;
            for (int i3 = 0; i3 < 30; i3++) {
                fArr[i3] = 0.0f;
            }
            String strOptString = jSONObject.optString(ContentType.Text.TYPE);
            strOptString.getClass();
            String lowerCase = strOptString.toLowerCase();
            lowerCase.getClass();
            String strOptString2 = jSONObject.optString("hint");
            strOptString2.getClass();
            String lowerCase2 = strOptString2.toLowerCase();
            lowerCase2.getClass();
            String strOptString3 = jSONObject.optString("classname");
            strOptString3.getClass();
            String lowerCase3 = strOptString3.toLowerCase();
            lowerCase3.getClass();
            int iOptInt = jSONObject.optInt("inputtype", -1);
            String[] strArr = {lowerCase, lowerCase2};
            if (O(new String[]{"$", "amount", "price", "total"}, strArr)) {
                fArr[0] = fArr[0] + 1.0f;
            }
            if (O(new String[]{"password", "pwd"}, strArr)) {
                fArr[1] = fArr[1] + 1.0f;
            }
            if (O(new String[]{"tel", "phone"}, strArr)) {
                fArr[2] = fArr[2] + 1.0f;
            }
            if (O(new String[]{MapboxServices.SEARCH}, strArr)) {
                fArr[4] = fArr[4] + 1.0f;
            }
            if (iOptInt >= 0) {
                fArr[5] = fArr[5] + 1.0f;
            }
            if (iOptInt == 3 || iOptInt == 2) {
                fArr[6] = fArr[6] + 1.0f;
            }
            if (iOptInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                fArr[7] = fArr[7] + 1.0f;
            }
            if (StringsKt.L(lowerCase3, "checkbox", false)) {
                fArr[8] = fArr[8] + 1.0f;
            }
            if (O(new String[]{"complete", "confirm", "done", "submit"}, new String[]{lowerCase})) {
                fArr[10] = fArr[10] + 1.0f;
            }
            if (StringsKt.L(lowerCase3, "radio", false) && StringsKt.L(lowerCase3, "button", false)) {
                fArr[12] = fArr[12] + 1.0f;
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                int length = jSONArrayOptJSONArray.length();
                if (length > 0) {
                    while (true) {
                        int i4 = i2 + 1;
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                        jSONObject2.getClass();
                        V(fArr, R(jSONObject2));
                        if (i4 >= length) {
                            break;
                        }
                        i2 = i4;
                    }
                }
            } catch (JSONException unused) {
            }
            return fArr;
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }

    public boolean S(JSONObject jSONObject, JSONArray jSONArray) {
        boolean z2;
        if (!qp6.a.contains(this)) {
            try {
                if (jSONObject.optBoolean("is_interacted")) {
                    return true;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
                int length = jSONArrayOptJSONArray.length();
                if (length <= 0) {
                    z2 = false;
                    break;
                }
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    if (jSONArrayOptJSONArray.getJSONObject(i2).optBoolean("is_interacted")) {
                        z2 = true;
                        break;
                    }
                    if (i3 >= length) {
                        z2 = false;
                        break;
                    }
                    i2 = i3;
                }
                boolean z3 = z2;
                JSONArray jSONArray2 = new JSONArray();
                if (z2) {
                    int length2 = jSONArrayOptJSONArray.length();
                    if (length2 > 0) {
                        int i4 = 0;
                        while (true) {
                            int i5 = i4 + 1;
                            jSONArray.put(jSONArrayOptJSONArray.getJSONObject(i4));
                            if (i5 >= length2) {
                                break;
                            }
                            i4 = i5;
                        }
                    }
                    return z3;
                }
                int length3 = jSONArrayOptJSONArray.length();
                if (length3 > 0) {
                    int i6 = 0;
                    while (true) {
                        int i7 = i6 + 1;
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i6);
                        jSONObject2.getClass();
                        if (S(jSONObject2, jSONArray)) {
                            jSONArray2.put(jSONObject2);
                            z3 = true;
                        }
                        if (i7 >= length3) {
                            break;
                        }
                        i6 = i7;
                    }
                }
                jSONObject.put("childviews", jSONArray2);
                return z3;
            } catch (JSONException unused) {
            } catch (Throwable th) {
                qp6.a(this, th);
            }
        }
        return false;
    }

    public boolean T(String str, String str2) {
        if (qp6.a.contains(this)) {
            return false;
        }
        try {
            return Pattern.compile(str).matcher(str2).find();
        } catch (Throwable th) {
            qp6.a(this, th);
            return false;
        }
    }

    public boolean U(String str, String str2, String str3) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        if (!qp6.a.contains(this)) {
            try {
                JSONObject jSONObject = f;
                String strOptString = null;
                if (jSONObject == null) {
                    Intrinsics.l("rules");
                    throw null;
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rulesForLanguage");
                if (jSONObjectOptJSONObject5 == null) {
                    jSONObjectOptJSONObject = null;
                } else {
                    Map map = c;
                    if (map == null) {
                        Intrinsics.l("languageInfo");
                        throw null;
                    }
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject((String) map.get("ENGLISH"));
                }
                if (jSONObjectOptJSONObject == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rulesForEvent")) == null) {
                    jSONObjectOptJSONObject3 = null;
                } else {
                    Map map2 = d;
                    if (map2 == null) {
                        Intrinsics.l("eventInfo");
                        throw null;
                    }
                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject((String) map2.get(str));
                }
                if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("positiveRules")) != null) {
                    Map map3 = e;
                    if (map3 == null) {
                        Intrinsics.l("textTypeInfo");
                        throw null;
                    }
                    strOptString = jSONObjectOptJSONObject4.optString((String) map3.get(str2));
                }
                if (strOptString != null) {
                    return T(strOptString, str3);
                }
            } catch (Throwable th) {
                qp6.a(this, th);
                return false;
            }
        }
        return false;
    }

    public void V(float[] fArr, float[] fArr2) {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            int length = fArr.length - 1;
            if (length < 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                fArr[i2] = fArr[i2] + fArr2[i2];
                if (i3 > length) {
                    return;
                } else {
                    i2 = i3;
                }
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public void X(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2) {
        int length;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            String strOptString = jSONObject.optString(ContentType.Text.TYPE, "");
            strOptString.getClass();
            String lowerCase = strOptString.toLowerCase();
            lowerCase.getClass();
            String strOptString2 = jSONObject.optString("hint", "");
            strOptString2.getClass();
            String lowerCase2 = strOptString2.toLowerCase();
            lowerCase2.getClass();
            if (lowerCase.length() > 0) {
                sb.append(lowerCase);
                sb.append(ServerSentEventKt.SPACE);
            }
            if (lowerCase2.length() > 0) {
                sb2.append(lowerCase2);
                sb2.append(ServerSentEventKt.SPACE);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                try {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
                    jSONObject2.getClass();
                    X(jSONObject2, sb, sb2);
                } catch (JSONException unused) {
                }
                if (i3 >= length) {
                    return;
                } else {
                    i2 = i3;
                }
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0291  */
    /* JADX WARN: Code duplicated, block: B:104:0x029a  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:108:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:112:0x02fd A[LOOP:0: B:110:0x02f7->B:112:0x02fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x0326  */
    /* JADX WARN: Code duplicated, block: B:117:0x032f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0333  */
    /* JADX WARN: Code duplicated, block: B:122:0x033f  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:51:0x0109  */
    /* JADX WARN: Code duplicated, block: B:54:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0110  */
    /* JADX WARN: Code duplicated, block: B:59:0x011a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0142  */
    /* JADX WARN: Code duplicated, block: B:63:0x014c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0150  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:68:0x0156  */
    /* JADX WARN: Code duplicated, block: B:71:0x0185  */
    /* JADX WARN: Code duplicated, block: B:72:0x0189  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x0204  */
    /* JADX WARN: Code duplicated, block: B:90:0x0210  */
    /* JADX WARN: Code duplicated, block: B:93:0x0247  */
    /* JADX WARN: Code duplicated, block: B:95:0x0271  */
    /* JADX WARN: Code duplicated, block: B:97:0x0279  */
    /* JADX WARN: Code duplicated, block: B:99:0x028f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void a(final gng gngVar, o7l o7lVar, Function1 function1, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        Function1 function2;
        boolean z2;
        o7l o7lVar3;
        Function1 function3;
        wce wceVar;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar4;
        Object obj;
        Object objO0;
        lgl lglVar;
        float f2;
        float f3;
        wce wceVar2;
        Function1 function4;
        boolean z3;
        int i5;
        boolean z4;
        boolean z5;
        Object objO1;
        boolean z6;
        String string;
        ka3 ka3Var;
        Function0 function0;
        wa1 wa1Var;
        wa1 wa1Var2;
        wa1 wa1Var3;
        qa0 qa0Var;
        wa1 wa1Var4;
        boolean z7;
        fk3 fk3Var;
        Function1 function5;
        final byte b2;
        boolean z8;
        Object objO2;
        wce wceVar3;
        Object objO3;
        uhl uhlVar;
        Object objO4;
        boolean z9;
        wce wceVar4;
        boolean z10;
        Object objO5;
        boolean z11;
        Object objO6;
        ofj ofjVar = ofj.p;
        gngVar.getClass();
        wce wceVar5 = (wce) rk5Var;
        wceVar5.H0(2126876409);
        int i6 = (wceVar5.h(gngVar) ? 4 : 2) | i2;
        int i7 = i3 & 2;
        if (i7 != 0) {
            i4 = i6 | 48;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i6 | (wceVar5.h(o7lVar2) ? 32 : 16);
        }
        int i8 = i3 & 4;
        if (i8 == 0) {
            if ((i2 & 384) == 0) {
                function2 = function1;
                i4 |= wceVar5.j(function2) ? 256 : 128;
            }
            if ((i4 & 147) != 146) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar5.t0(i4 & 1, z2)) {
                l7lVar = l7l.b;
                if (i7 != 0) {
                    o7lVar4 = l7lVar;
                } else {
                    o7lVar4 = o7lVar2;
                }
                obj = qk5.a;
                if (i8 != 0) {
                    objO6 = wceVar5.o0();
                    if (objO6 == obj) {
                        objO6 = new hyf((byte) 28);
                        wceVar5.R0(objO6);
                    }
                    function2 = (Function1) objO6;
                }
                objO0 = wceVar5.o0();
                if (objO0 == obj) {
                    objO0 = u.d(wceVar5);
                }
                lglVar = (lgl) objO0;
                if (((Boolean) e78.o(lglVar, wceVar5).getValue()).booleanValue()) {
                    f2 = 1.0f;
                    f3 = 0.0f;
                } else {
                    f2 = 0.0f;
                    f3 = 0.0f;
                }
                wceVar2 = wceVar5;
                function4 = function2;
                w5x w5xVarB = ub1.b(f2, null, null, wceVar2, 0, 30);
                mx8 mx8Var = zfx.a;
                o7l o7lVar5 = o7lVar4;
                o7l o7lVarN = yg8.n(hzg.i(hzg.H(ut3.H0(phw.q(o7lVar4, 48.0f, 48.0f, 0.0f, 0.0f, 12), 2.0f, f3, 2), fgw.Item), pwt.b(8.0f)), vz4.c(ry8.d.d(wceVar2), ((Number) w5xVarB.getValue()).floatValue()), bb20.k);
                if ((i4 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i5 = i4 & 14;
                if (i5 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z3 | z4;
                objO1 = wceVar2.o0();
                if (z5 || objO1 == obj) {
                    objO1 = new y2e((byte) 15, (Object) gngVar, function4);
                    wceVar2.R0(objO1);
                }
                o7l o7lVarW = e78.w(androidx.compose.foundation.b.b(o7lVarN, lglVar, null, true, null, null, (Function0) objO1, 24));
                z6 = gngVar instanceof fng;
                if (z6) {
                    string = ((fng) gngVar).a.toString();
                } else if (gngVar instanceof dng) {
                    string = null;
                } else {
                    if (gngVar instanceof eng) {
                        k530.a();
                        return;
                    }
                    string = ((eng) gngVar).b;
                }
                o7l o7lVarB = u2j.B(o7lVarW, new ing(string), wceVar2, 0);
                ka3Var = jy9.g;
                mok mokVarC = rj3.c(ka3Var, false);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                o7l o7lVarF = e78.F(wceVar2, o7lVarB);
                jk5.j0.getClass();
                function0 = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(function0);
                } else {
                    wceVar2.U0();
                }
                wa1Var = ik5.g;
                h7z.f(wceVar2, mokVarC, wa1Var);
                wa1Var2 = ik5.f;
                h7z.f(wceVar2, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1Var3 = ik5.j;
                h7z.b(wceVar2, numValueOf, wa1Var3);
                qa0Var = ik5.k;
                h7z.e(wceVar2, qa0Var);
                wa1Var4 = ik5.d;
                h7z.f(wceVar2, o7lVarF, wa1Var4);
                z7 = gngVar instanceof dng;
                fk3Var = fk3.a;
                if (z7) {
                    wceVar2.F0(1569068173);
                    z9 = true;
                    o7l o7lVarA = fk3Var.a(ut3.H0(l7lVar, 0.0f, 12.0f, 1), ka3Var);
                    if (i5 == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar2.o0();
                    if (!z10 || objO5 == obj) {
                        z11 = false;
                        final boolean z12 = false ? 1 : 0;
                        objO5 = new Function1() { // from class: hng
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                byte b3 = z12;
                                gng gngVar2 = gngVar;
                                miv mivVar = (miv) obj2;
                                switch (b3) {
                                    case 0:
                                        mivVar.getClass();
                                        ((dng) gngVar2).getClass();
                                        jiv.g(mivVar, null);
                                        break;
                                    default:
                                        mivVar.getClass();
                                        jiv.g(mivVar, ((eng) gngVar2).b);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO5);
                    } else {
                        z11 = false;
                    }
                    ofjVar.o(null, null, yhv.c(o7lVarA, z11, (Function1) objO5), null, l29.d, wceVar2, 48, 8);
                    wce wceVar6 = wceVar2;
                    wceVar6.w(z11);
                    function5 = function4;
                    wceVar4 = wceVar6;
                } else if (z6) {
                    wceVar2.F0(1569604659);
                    objO3 = wceVar2.o0();
                    if (objO3 == obj) {
                        objO3 = b.d(new fp9(2.0f), vlf.t);
                        wceVar2.R0(objO3);
                    }
                    uhlVar = (uhl) objO3;
                    vlf vlfVar = vlf.u;
                    o7l o7lVarG0 = ut3.G0(l7lVar, 8.0f, ((fp9) uhlVar.getValue()).b);
                    tiy tiyVar = tiy.Size100;
                    cpy cpyVar = ((fng) gngVar).a;
                    l29 l29Var = l29.d;
                    uhy uhyVar = new uhy(3);
                    objO4 = wceVar2.o0();
                    if (objO4 == obj) {
                        objO4 = new edc(uhlVar, (byte) 7);
                        wceVar2.R0(objO4);
                    }
                    Function1 function6 = (Function1) objO4;
                    z9 = true;
                    function5 = function4;
                    vlfVar.C(cpyVar, tiyVar, o7lVarG0, null, uhyVar, l29Var, 0, 0, function6, wceVar2, 100663344, 0, 712);
                    wce wceVar7 = wceVar2;
                    wceVar7.w(false);
                    wceVar4 = wceVar7;
                } else {
                    function5 = function4;
                    b2 = 1;
                    if (gngVar instanceof eng) {
                        throw yjx.p(wceVar2, -1334860189, false);
                    }
                    wceVar2.F0(1570519283);
                    o7l o7lVarA2 = fk3Var.a(ut3.H0(l7lVar, 0.0f, 12.0f, 1), ka3Var);
                    if (i5 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO2 = wceVar2.o0();
                    if (z8 || objO2 == obj) {
                        objO2 = new Function1() { // from class: hng
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                byte b3 = b2;
                                gng gngVar2 = gngVar;
                                miv mivVar = (miv) obj2;
                                switch (b3) {
                                    case 0:
                                        mivVar.getClass();
                                        ((dng) gngVar2).getClass();
                                        jiv.g(mivVar, null);
                                        break;
                                    default:
                                        mivVar.getClass();
                                        jiv.g(mivVar, ((eng) gngVar2).b);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO2);
                    }
                    o7l o7lVarC = yhv.c(o7lVarA2, false, (Function1) objO2);
                    idu iduVarA = hdu.a(new j42(2.0f, true, new b31((byte) 25)), jy9.l, wceVar2, 6);
                    int iHashCode2 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarC);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(function0);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA, wa1Var);
                    h7z.f(wceVar2, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                    h7z.f(wceVar2, o7lVarF2, wa1Var4);
                    wceVar2.F0(95889810);
                    wceVar3 = wceVar2;
                    for (x8g x8gVar : ((eng) gngVar).a.b) {
                        mx8 mx8Var2 = zfx.a;
                        wce wceVar8 = wceVar3;
                        ofjVar.o(x8gVar, null, null, null, l29.d, wceVar8, 48, 12);
                        b2 = b2;
                        wceVar3 = wceVar8;
                    }
                    boolean z13 = b2;
                    jwo.r(wceVar3, false, z13, false);
                    z9 = z13;
                    wceVar4 = wceVar3;
                }
                wceVar4.w(z9);
                function3 = function5;
                o7lVar3 = o7lVar5;
                wceVar = wceVar4;
            } else {
                wce wceVar9 = wceVar5;
                wceVar9.w0();
                o7lVar3 = o7lVar2;
                function3 = function2;
                wceVar = wceVar9;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gq5((Object) this, (Object) gngVar, (Object) o7lVar3, function3, i2, i3, (byte) 1);
            }
        }
        i4 |= 384;
        function2 = function1;
        if ((i4 & 147) != 146) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar5.t0(i4 & 1, z2)) {
            l7lVar = l7l.b;
            if (i7 != 0) {
                o7lVar4 = l7lVar;
            } else {
                o7lVar4 = o7lVar2;
            }
            obj = qk5.a;
            if (i8 != 0) {
                objO6 = wceVar5.o0();
                if (objO6 == obj) {
                    objO6 = new hyf((byte) 28);
                    wceVar5.R0(objO6);
                }
                function2 = (Function1) objO6;
            }
            objO0 = wceVar5.o0();
            if (objO0 == obj) {
                objO0 = u.d(wceVar5);
            }
            lglVar = (lgl) objO0;
            if (((Boolean) e78.o(lglVar, wceVar5).getValue()).booleanValue()) {
                f2 = 1.0f;
                f3 = 0.0f;
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
            }
            wceVar2 = wceVar5;
            function4 = function2;
            w5x w5xVarB2 = ub1.b(f2, null, null, wceVar2, 0, 30);
            mx8 mx8Var3 = zfx.a;
            o7l o7lVar6 = o7lVar4;
            o7l o7lVarN2 = yg8.n(hzg.i(hzg.H(ut3.H0(phw.q(o7lVar4, 48.0f, 48.0f, 0.0f, 0.0f, 12), 2.0f, f3, 2), fgw.Item), pwt.b(8.0f)), vz4.c(ry8.d.d(wceVar2), ((Number) w5xVarB2.getValue()).floatValue()), bb20.k);
            if ((i4 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            i5 = i4 & 14;
            if (i5 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z3 | z4;
            objO1 = wceVar2.o0();
            if (z5) {
                objO1 = new y2e((byte) 15, (Object) gngVar, function4);
                wceVar2.R0(objO1);
            } else {
                objO1 = new y2e((byte) 15, (Object) gngVar, function4);
                wceVar2.R0(objO1);
            }
            o7l o7lVarW2 = e78.w(androidx.compose.foundation.b.b(o7lVarN2, lglVar, null, true, null, null, (Function0) objO1, 24));
            z6 = gngVar instanceof fng;
            if (z6) {
                string = ((fng) gngVar).a.toString();
            } else if (gngVar instanceof dng) {
                string = null;
            } else {
                if (gngVar instanceof eng) {
                    k530.a();
                    return;
                }
                string = ((eng) gngVar).b;
            }
            o7l o7lVarB2 = u2j.B(o7lVarW2, new ing(string), wceVar2, 0);
            ka3Var = jy9.g;
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, o7lVarB2);
            jk5.j0.getClass();
            function0 = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(function0);
            } else {
                wceVar2.U0();
            }
            wa1Var = ik5.g;
            h7z.f(wceVar2, mokVarC2, wa1Var);
            wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP3, wa1Var2);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf2, wa1Var3);
            qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF3, wa1Var4);
            z7 = gngVar instanceof dng;
            fk3Var = fk3.a;
            if (z7) {
                wceVar2.F0(1569068173);
                z9 = true;
                o7l o7lVarA3 = fk3Var.a(ut3.H0(l7lVar, 0.0f, 12.0f, 1), ka3Var);
                if (i5 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO5 = wceVar2.o0();
                if (z10) {
                    z11 = false;
                    final byte z14 = false ? 1 : 0;
                    objO5 = new Function1() { // from class: hng
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            byte b3 = z14;
                            gng gngVar2 = gngVar;
                            miv mivVar = (miv) obj2;
                            switch (b3) {
                                case 0:
                                    mivVar.getClass();
                                    ((dng) gngVar2).getClass();
                                    jiv.g(mivVar, null);
                                    break;
                                default:
                                    mivVar.getClass();
                                    jiv.g(mivVar, ((eng) gngVar2).b);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar2.R0(objO5);
                } else {
                    z11 = false;
                    final byte z15 = false ? 1 : 0;
                    objO5 = new Function1() { // from class: hng
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            byte b3 = z15;
                            gng gngVar2 = gngVar;
                            miv mivVar = (miv) obj2;
                            switch (b3) {
                                case 0:
                                    mivVar.getClass();
                                    ((dng) gngVar2).getClass();
                                    jiv.g(mivVar, null);
                                    break;
                                default:
                                    mivVar.getClass();
                                    jiv.g(mivVar, ((eng) gngVar2).b);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar2.R0(objO5);
                }
                ofjVar.o(null, null, yhv.c(o7lVarA3, z11, (Function1) objO5), null, l29.d, wceVar2, 48, 8);
                wce wceVar10 = wceVar2;
                wceVar10.w(z11);
                function5 = function4;
                wceVar4 = wceVar10;
            } else if (z6) {
                wceVar2.F0(1569604659);
                objO3 = wceVar2.o0();
                if (objO3 == obj) {
                    objO3 = b.d(new fp9(2.0f), vlf.t);
                    wceVar2.R0(objO3);
                }
                uhlVar = (uhl) objO3;
                vlf vlfVar2 = vlf.u;
                o7l o7lVarG1 = ut3.G0(l7lVar, 8.0f, ((fp9) uhlVar.getValue()).b);
                tiy tiyVar2 = tiy.Size100;
                cpy cpyVar2 = ((fng) gngVar).a;
                l29 l29Var2 = l29.d;
                uhy uhyVar2 = new uhy(3);
                objO4 = wceVar2.o0();
                if (objO4 == obj) {
                    objO4 = new edc(uhlVar, (byte) 7);
                    wceVar2.R0(objO4);
                }
                Function1 function7 = (Function1) objO4;
                z9 = true;
                function5 = function4;
                vlfVar2.C(cpyVar2, tiyVar2, o7lVarG1, null, uhyVar2, l29Var2, 0, 0, function7, wceVar2, 100663344, 0, 712);
                wce wceVar11 = wceVar2;
                wceVar11.w(false);
                wceVar4 = wceVar11;
            } else {
                function5 = function4;
                b2 = 1;
                if (gngVar instanceof eng) {
                    throw yjx.p(wceVar2, -1334860189, false);
                }
                wceVar2.F0(1570519283);
                o7l o7lVarA4 = fk3Var.a(ut3.H0(l7lVar, 0.0f, 12.0f, 1), ka3Var);
                if (i5 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO2 = wceVar2.o0();
                if (z8) {
                    objO2 = new Function1() { // from class: hng
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            byte b3 = b2;
                            gng gngVar2 = gngVar;
                            miv mivVar = (miv) obj2;
                            switch (b3) {
                                case 0:
                                    mivVar.getClass();
                                    ((dng) gngVar2).getClass();
                                    jiv.g(mivVar, null);
                                    break;
                                default:
                                    mivVar.getClass();
                                    jiv.g(mivVar, ((eng) gngVar2).b);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar2.R0(objO2);
                } else {
                    objO2 = new Function1() { // from class: hng
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            byte b3 = b2;
                            gng gngVar2 = gngVar;
                            miv mivVar = (miv) obj2;
                            switch (b3) {
                                case 0:
                                    mivVar.getClass();
                                    ((dng) gngVar2).getClass();
                                    jiv.g(mivVar, null);
                                    break;
                                default:
                                    mivVar.getClass();
                                    jiv.g(mivVar, ((eng) gngVar2).b);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar2.R0(objO2);
                }
                o7l o7lVarC2 = yhv.c(o7lVarA4, false, (Function1) objO2);
                idu iduVarA2 = hdu.a(new j42(2.0f, true, new b31((byte) 25)), jy9.l, wceVar2, 6);
                int iHashCode4 = Long.hashCode(wceVar2.T);
                q2q q2qVarP4 = wceVar2.p();
                o7l o7lVarF4 = e78.F(wceVar2, o7lVarC2);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(function0);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA2, wa1Var);
                h7z.f(wceVar2, q2qVarP4, wa1Var2);
                u.A(iHashCode4, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF4, wa1Var4);
                wceVar2.F0(95889810);
                wceVar3 = wceVar2;
                while (r0.hasNext()) {
                    mx8 mx8Var4 = zfx.a;
                    wce wceVar12 = wceVar3;
                    ofjVar.o(x8gVar, null, null, null, l29.d, wceVar12, 48, 12);
                    b2 = b2;
                    wceVar3 = wceVar12;
                }
                boolean z16 = b2;
                jwo.r(wceVar3, false, z16, false);
                z9 = z16;
                wceVar4 = wceVar3;
            }
            wceVar4.w(z9);
            function3 = function5;
            o7lVar3 = o7lVar6;
            wceVar = wceVar4;
        } else {
            wce wceVar13 = wceVar5;
            wceVar13.w0();
            o7lVar3 = o7lVar2;
            function3 = function2;
            wceVar = wceVar13;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gq5((Object) this, (Object) gngVar, (Object) o7lVar3, function3, i2, i3, (byte) 1);
        }
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        return new Pair(obj, obj2);
    }

    @Override // defpackage.bfq
    public boolean b(x9l x9lVar, a89 a89Var) {
        x9lVar.getClass();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0138  */
    /* JADX WARN: Code duplicated, block: B:101:0x013b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0140  */
    /* JADX WARN: Code duplicated, block: B:106:0x014a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0151  */
    /* JADX WARN: Code duplicated, block: B:110:0x0155  */
    /* JADX WARN: Code duplicated, block: B:112:0x015f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0162  */
    /* JADX WARN: Code duplicated, block: B:117:0x016a  */
    /* JADX WARN: Code duplicated, block: B:119:0x016e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0173  */
    /* JADX WARN: Code duplicated, block: B:122:0x0179  */
    /* JADX WARN: Code duplicated, block: B:126:0x0186  */
    /* JADX WARN: Code duplicated, block: B:127:0x0189  */
    /* JADX WARN: Code duplicated, block: B:129:0x018f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0193  */
    /* JADX WARN: Code duplicated, block: B:132:0x0198  */
    /* JADX WARN: Code duplicated, block: B:134:0x019e  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:141:0x01af  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:148:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:157:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:162:0x0204  */
    /* JADX WARN: Code duplicated, block: B:163:0x0206  */
    /* JADX WARN: Code duplicated, block: B:165:0x020c  */
    /* JADX WARN: Code duplicated, block: B:168:0x021b  */
    /* JADX WARN: Code duplicated, block: B:169:0x021e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0222  */
    /* JADX WARN: Code duplicated, block: B:172:0x0225  */
    /* JADX WARN: Code duplicated, block: B:174:0x0229  */
    /* JADX WARN: Code duplicated, block: B:175:0x022c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0230  */
    /* JADX WARN: Code duplicated, block: B:178:0x0233  */
    /* JADX WARN: Code duplicated, block: B:180:0x0237  */
    /* JADX WARN: Code duplicated, block: B:181:0x023a  */
    /* JADX WARN: Code duplicated, block: B:184:0x0240  */
    /* JADX WARN: Code duplicated, block: B:185:0x0251  */
    /* JADX WARN: Code duplicated, block: B:188:0x0265  */
    /* JADX WARN: Code duplicated, block: B:190:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:193:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:196:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:201:0x0308  */
    /* JADX WARN: Code duplicated, block: B:202:0x0341  */
    /* JADX WARN: Code duplicated, block: B:205:0x034f  */
    /* JADX WARN: Code duplicated, block: B:207:0x03a4 A[LOOP:0: B:194:0x02c3->B:207:0x03a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:208:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:210:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:212:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:215:0x03de  */
    /* JADX WARN: Code duplicated, block: B:217:0x02e6 A[EDGE_INSN: B:217:0x02e6->B:199:0x02e6 BREAK  A[LOOP:0: B:194:0x02c3->B:207:0x03a4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0121  */
    /* JADX WARN: Code duplicated, block: B:96:0x012a  */
    /* JADX WARN: Code duplicated, block: B:98:0x012e  */
    public void c(final Map map, final boolean z2, final gh5 gh5Var, final gh5 gh5Var2, final o7l o7lVar, Function0 function0, final f7w f7wVar, final Function1 function1, y3e y3eVar, y3e y3eVar2, y3e y3eVar3, boolean z3, final Function2 function2, final Map map2, jxs jxsVar, ufx ufxVar, rk5 rk5Var, final int i2, final int i3, final int i4) {
        int i5;
        gh5 gh5Var3;
        gh5 gh5Var4;
        Function0 function3;
        Function1 function4;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean zJ;
        boolean z4;
        wce wceVar;
        final y3e y3eVar4;
        final y3e y3eVar5;
        final boolean z5;
        final jxs jxsVar2;
        final ufx ufxVar2;
        final Function0 function5;
        final y3e y3eVar6;
        f6s f6sVarE;
        int i14;
        pk5 pk5Var;
        y3e y3eVar7;
        y3e y3eVar8;
        y3e y3eVar9;
        boolean z6;
        jxs jxsVar3;
        final y3e y3eVar10;
        boolean z7;
        final y3e y3eVar11;
        final y3e y3eVar12;
        jxs jxsVar4;
        ufx ufxVar3;
        Object objO0;
        final float fG0;
        final boolean z8;
        final float fX0;
        Iterator it;
        Object next;
        f7w f7wVar2;
        float fX1;
        Object objO1;
        Object objO2;
        float fA;
        Object next2;
        float fA2;
        boolean zJ2;
        o7l o7lVar2 = o7lVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1393220247);
        if ((i2 & 6) == 0) {
            i5 = ((i2 & 8) == 0 ? wceVar2.h(map) : wceVar2.j(map) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        final boolean z9 = z2;
        if ((i2 & 48) == 0) {
            i5 |= wceVar2.i(z9) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            gh5Var3 = gh5Var;
            i5 |= wceVar2.j(gh5Var3) ? 256 : 128;
        } else {
            gh5Var3 = gh5Var;
        }
        if ((i2 & 3072) == 0) {
            gh5Var4 = gh5Var2;
            i5 |= wceVar2.j(gh5Var4) ? 2048 : 1024;
        } else {
            gh5Var4 = gh5Var2;
        }
        if ((i2 & 24576) == 0) {
            i5 |= wceVar2.h(o7lVar2) ? 16384 : 8192;
        }
        int i15 = i4 & 32;
        int i16 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i15 != 0) {
            i5 |= 196608;
            function3 = function0;
        } else {
            function3 = function0;
            if ((i2 & 196608) == 0) {
                i5 |= wceVar2.j(function3) ? 131072 : 65536;
            }
        }
        if ((i2 & 1572864) == 0) {
            i5 |= wceVar2.f(f7wVar == null ? -1 : f7wVar.ordinal()) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            function4 = function1;
            i5 |= wceVar2.j(function4) ? 8388608 : 4194304;
        } else {
            function4 = function1;
        }
        int i17 = i4 & 256;
        if (i17 != 0) {
            i5 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            i5 |= wceVar2.j(y3eVar) ? 67108864 : 33554432;
        }
        int i18 = i4 & 512;
        if (i18 == 0) {
            if ((i2 & 805306368) == 0) {
                i5 |= wceVar2.j(y3eVar2) ? 536870912 : 268435456;
            }
            i6 = i4 & 1024;
            if (i6 != 0) {
                i7 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (wceVar2.j(y3eVar3)) {
                    i8 = 4;
                } else {
                    i8 = 2;
                }
                i7 = i3 | i8;
            } else {
                i7 = i3;
            }
            i9 = i4 & 2048;
            if (i9 != 0) {
                if ((i3 & 48) == 0) {
                    if (wceVar2.i(z3)) {
                        i10 = 32;
                    } else {
                        i10 = 16;
                    }
                    i7 |= i10;
                }
                if ((i3 & 3072) == 0) {
                    if ((i3 & 4096) == 0) {
                        zJ2 = wceVar2.h(map2);
                    } else {
                        zJ2 = wceVar2.j(map2);
                    }
                    i7 |= zJ2 ? 2048 : 1024;
                }
                i11 = i7;
                i12 = i4 & 16384;
                if (i12 != 0) {
                    i13 = i11 | 24576;
                } else if ((i3 & 24576) == 0) {
                    if ((i3 & 32768) == 0) {
                        zJ = wceVar2.h(jxsVar);
                    } else {
                        zJ = wceVar2.j(jxsVar);
                    }
                    i13 = i11 | (zJ ? 16384 : 8192);
                } else {
                    i13 = i11;
                }
                if ((i3 & 196608) != 0) {
                    if ((i4 & 32768) == 0 && wceVar2.h(ufxVar)) {
                        i16 = 131072;
                    }
                    i13 |= i16;
                }
                int i19 = i13;
                if ((i5 & 306783379) == 306783378 || (i19 & 74771) != 74770) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar2.t0(i5 & 1, z4)) {
                    wceVar2.y0();
                    i14 = i2 & 1;
                    pk5Var = qk5.a;
                    if (i14 != 0 || wceVar2.R()) {
                        if (i15 != 0) {
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new kqv((byte) 19);
                                wceVar2.R0(objO0);
                            }
                            function3 = (Function0) objO0;
                        }
                        if (i17 != 0) {
                            y3eVar7 = yqk.e;
                        } else {
                            y3eVar7 = y3eVar;
                        }
                        if (i18 != 0) {
                            y3eVar8 = yqk.f;
                        } else {
                            y3eVar8 = y3eVar2;
                        }
                        if (i6 != 0) {
                            y3eVar9 = yqk.g;
                        } else {
                            y3eVar9 = y3eVar3;
                        }
                        if (i9 != 0) {
                            z6 = false;
                        } else {
                            z6 = z3;
                        }
                        if (i12 != 0) {
                            jxsVar3 = null;
                        } else {
                            jxsVar3 = jxsVar;
                        }
                        if ((i4 & 32768) != 0) {
                            mx8 mx8Var = zfx.a;
                            boolean z10 = z6;
                            y3eVar10 = y3eVar7;
                            z7 = z10;
                            y3eVar11 = y3eVar8;
                            ufxVar3 = py8.d;
                            y3eVar12 = y3eVar9;
                            jxsVar4 = jxsVar3;
                        } else {
                            boolean z11 = z6;
                            y3eVar10 = y3eVar7;
                            z7 = z11;
                            y3eVar11 = y3eVar8;
                            y3eVar12 = y3eVar9;
                            jxsVar4 = jxsVar3;
                        }
                        wceVar2.x();
                        if (map.isEmpty()) {
                            k530.l("Failed requirement.");
                            return;
                        }
                        Map map3 = q6w.a;
                        fG0 = ln1.G0(24.0f, wceVar2);
                        wceVar2.F0(-1145101623);
                        z8 = z7;
                        fX0 = ((j39) wceVar2.n(lm5.h)).x0(((Configuration) wceVar2.n(AndroidCompositionLocals_androidKt.a)).screenHeightDp);
                        wceVar2.w(false);
                        wceVar2.F0(1128205774);
                        it = map.entrySet().iterator();
                        if (!it.hasNext()) {
                            ea20.f();
                            return;
                        }
                        next = it.next();
                        if (it.hasNext()) {
                            fA = ((p6w) ((Map.Entry) next).getValue()).a(fX0, wceVar2);
                            while (true) {
                                next2 = it.next();
                                fA2 = ((p6w) ((Map.Entry) next2).getValue()).a(fX0, wceVar2);
                                if (Float.compare(fA, fA2) < 0) {
                                    fA = fA2;
                                    next = next2;
                                }
                                if (!it.hasNext()) {
                                    break;
                                }
                                z9 = z2;
                                o7lVar2 = o7lVar;
                                gh5Var4 = gh5Var2;
                                function4 = function1;
                                y3eVar12 = y3eVar12;
                                gh5Var3 = gh5Var;
                            }
                        }
                        wceVar2.w(false);
                        f7wVar2 = (f7w) ((Map.Entry) next).getKey();
                        fX1 = ((j39) wceVar2.n(lm5.h)).x0(50.0f);
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            qhv qhvVar = new qhv((byte) 20);
                            fm9 fm9Var = new fm9(fX1, (byte) 2);
                            j210 j210VarO0 = uq50.o0(0, 0, null, 7);
                            ch8 ch8VarE = uq50.E();
                            qhv qhvVar2 = new qhv((byte) 21);
                            e21 e21Var = new e21(f7wVar2);
                            e21Var.a = qhvVar2;
                            e21Var.b = qhvVar;
                            e21Var.c = fm9Var;
                            e21Var.d = j210VarO0;
                            e21Var.e = ch8VarE;
                            wceVar2.R0(e21Var);
                            objO1 = e21Var;
                        }
                        final e21 e21Var2 = (e21) objO1;
                        objO2 = wceVar2.o0();
                        if (objO2 == pk5Var) {
                            objO2 = isg.y(h.b, wceVar2);
                            wceVar2.R0(objO2);
                        }
                        final to6 to6Var = (to6) objO2;
                        o7l o7lVarD = phw.d(o7lVar2, 1.0f);
                        final ufx ufxVar4 = ufxVar3;
                        final jxs jxsVar5 = jxsVar4;
                        final gh5 gh5Var5 = gh5Var3;
                        final Function0 function6 = function3;
                        final Function1 function7 = function4;
                        final gh5 gh5Var6 = gh5Var4;
                        y3e y3eVar13 = new y3e() { // from class: b6w
                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // defpackage.y3e
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                to6 to6Var2;
                                lgl lglVar;
                                Object objB;
                                e21 e21Var3;
                                fqw fqwVar;
                                fqw fqwVar2;
                                fqw fqwVar3;
                                fqw fqwVar4;
                                ik3 ik3Var = (ik3) obj;
                                rk5 rk5Var2 = (rk5) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                ik3Var.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                                }
                                wce wceVar3 = (wce) rk5Var2;
                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    Object objO3 = wceVar3.o0();
                                    pk5 pk5Var2 = qk5.a;
                                    if (objO3 == pk5Var2) {
                                        objO3 = b.a(0.0f);
                                        wceVar3.R0(objO3);
                                    }
                                    final fqw fqwVar5 = (fqw) objO3;
                                    Object objO4 = wceVar3.o0();
                                    if (objO4 == pk5Var2) {
                                        objO4 = b.a(0.0f);
                                        wceVar3.R0(objO4);
                                    }
                                    fqw fqwVar6 = (fqw) objO4;
                                    Object objO5 = wceVar3.o0();
                                    if (objO5 == pk5Var2) {
                                        objO5 = b.a(0.0f);
                                        wceVar3.R0(objO5);
                                    }
                                    fqw fqwVar7 = (fqw) objO5;
                                    Object objO6 = wceVar3.o0();
                                    if (objO6 == pk5Var2) {
                                        objO6 = b.a(0.0f);
                                        wceVar3.R0(objO6);
                                    }
                                    final fqw fqwVar8 = (fqw) objO6;
                                    Object objO7 = wceVar3.o0();
                                    if (objO7 == pk5Var2) {
                                        objO7 = b.a(0.0f);
                                        wceVar3.R0(objO7);
                                    }
                                    fqw fqwVar9 = (fqw) objO7;
                                    Object objO8 = wceVar3.o0();
                                    if (objO8 == pk5Var2) {
                                        objO8 = u.d(wceVar3);
                                    }
                                    lgl lglVar2 = (lgl) objO8;
                                    qv3 qv3Var = new qv3();
                                    to6 to6Var3 = to6Var;
                                    to6Var3.getClass();
                                    e21 e21Var4 = e21Var2;
                                    e21Var4.getClass();
                                    Function0 function8 = function6;
                                    function8.getClass();
                                    Function1 function9 = function7;
                                    function9.getClass();
                                    Object objO9 = wceVar3.o0();
                                    if (objO9 == pk5Var2) {
                                        to6Var2 = to6Var3;
                                        objO9 = new s6w(to6Var2, function8, e21Var4, qv3Var, function9);
                                        wceVar3.R0(objO9);
                                    } else {
                                        to6Var2 = to6Var3;
                                    }
                                    s6w s6wVar = (s6w) objO9;
                                    fqwVar9.h(((j39) wceVar3.n(lm5.h)).x0(ik3Var.b()));
                                    wceVar3.F0(1179648269);
                                    final Map map4 = map;
                                    final LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map4.size()));
                                    for (Map.Entry entry : map4.entrySet()) {
                                        linkedHashMap.put(entry.getKey(), Float.valueOf(((p6w) entry.getValue()).a(fqwVar9.g(), wceVar3)));
                                    }
                                    wceVar3.w(false);
                                    float fG = fqwVar9.g();
                                    Float f2 = (Float) linkedHashMap.get(s6wVar.g().b);
                                    float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
                                    Float f3 = (Float) linkedHashMap.get(s6wVar.g().a);
                                    float fMin = fG - Float.min(fFloatValue, f3 != null ? f3.floatValue() : 0.0f);
                                    boolean zH = wceVar3.h(map4);
                                    final Map map5 = map2;
                                    boolean zH2 = zH | wceVar3.h(map5);
                                    Object objO10 = wceVar3.o0();
                                    if (zH2 || objO10 == pk5Var2) {
                                        final float f4 = fG0;
                                        final boolean z12 = z9;
                                        lglVar = lglVar2;
                                        objB = pqw.b(new Function0() { // from class: x5w
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                Map map6 = map4;
                                                LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(map6.size()));
                                                for (Map.Entry entry2 : map6.entrySet()) {
                                                    Object key = entry2.getKey();
                                                    f7w f7wVar3 = (f7w) entry2.getKey();
                                                    p6w p6wVar = (p6w) entry2.getValue();
                                                    boolean z13 = f7wVar3 == f7w.Expanded && Intrinsics.f(p6wVar, k6w.b);
                                                    float fG2 = 0.0f;
                                                    float fFloatValue2 = ((Number) linkedHashMap.getOrDefault(f7wVar3, Float.valueOf(0.0f))).floatValue();
                                                    int[] iArr = h6w.a;
                                                    float f5 = (iArr[f7wVar3.ordinal()] != 1 && z13) ? 0.0f : f4;
                                                    float f6 = 1.0f;
                                                    if (iArr[f7wVar3.ordinal()] != 1 && z13) {
                                                        f6 = 0.01f;
                                                    }
                                                    Map map7 = map5;
                                                    if (map7 != null) {
                                                        Float f7 = (Float) map7.get(f7wVar3);
                                                        if (f7 != null) {
                                                            fG2 = f7.floatValue();
                                                        }
                                                    } else if (iArr[f7wVar3.ordinal()] != 1 && z13) {
                                                        fG2 = fqwVar5.g() + fqwVar8.g();
                                                    }
                                                    linkedHashMap2.put(key, new h7w(fFloatValue2, f5, p6wVar, f6, z12, fG2, z13));
                                                }
                                                return linkedHashMap2;
                                            }
                                        });
                                        wceVar3.R0(objB);
                                    } else {
                                        objB = objO10;
                                        lglVar = lglVar2;
                                    }
                                    w5x w5xVar = (w5x) objB;
                                    boolean zH3 = wceVar3.h(w5xVar);
                                    Object objO11 = wceVar3.o0();
                                    if (zH3 || objO11 == pk5Var2) {
                                        objO11 = new ycv((Object) r20, (Object) w5xVar, (byte) 6);
                                        wceVar3.R0(objO11);
                                    }
                                    wceVar3.l0((Function0) objO11);
                                    Object objO12 = wceVar3.o0();
                                    if (objO12 == pk5Var2) {
                                        objO12 = new c7w(e21Var4, lglVar, to6Var2, null);
                                        wceVar3.R0(objO12);
                                    }
                                    c7w c7wVar = (c7w) objO12;
                                    gh5Var5.invoke(s6wVar, wceVar3, 8);
                                    boolean zJ3 = wceVar3.j(linkedHashMap);
                                    Object objO13 = wceVar3.o0();
                                    if (zJ3 || objO13 == pk5Var2) {
                                        e21Var3 = r20;
                                        objO13 = new lb((Object) linkedHashMap, (Object) e21Var3, (Object) fqwVar6, (Object) fqwVar8, (Object) fqwVar9, (byte) 19);
                                        fqwVar = fqwVar8;
                                        fqwVar2 = fqwVar9;
                                        wceVar3.R0(objO13);
                                    } else {
                                        e21Var3 = r20;
                                        fqwVar = fqwVar8;
                                        fqwVar2 = fqwVar9;
                                    }
                                    l7l l7lVar = l7l.b;
                                    o7l o7lVarS = vbh.S(l7lVar, (y3e) objO13);
                                    ka3 ka3Var = jy9.c;
                                    mok mokVarC = rj3.c(ka3Var, false);
                                    fqw fqwVar10 = fqwVar;
                                    fqw fqwVar11 = fqwVar2;
                                    int iHashCode = Long.hashCode(wceVar3.T);
                                    q2q q2qVarP = wceVar3.p();
                                    o7l o7lVarF = e78.F(wceVar3, o7lVarS);
                                    jk5.j0.getClass();
                                    vuh vuhVar = ik5.b;
                                    wceVar3.J0();
                                    lgl lglVar3 = lglVar;
                                    if (wceVar3.S) {
                                        wceVar3.o(vuhVar);
                                    } else {
                                        wceVar3.U0();
                                    }
                                    wa1 wa1Var = ik5.g;
                                    h7z.f(wceVar3, mokVarC, wa1Var);
                                    wa1 wa1Var2 = ik5.f;
                                    h7z.f(wceVar3, q2qVarP, wa1Var2);
                                    Integer numValueOf = Integer.valueOf(iHashCode);
                                    wa1 wa1Var3 = ik5.j;
                                    h7z.b(wceVar3, numValueOf, wa1Var3);
                                    qa0 qa0Var = ik5.k;
                                    h7z.e(wceVar3, qa0Var);
                                    wa1 wa1Var4 = ik5.d;
                                    h7z.f(wceVar3, o7lVarF, wa1Var4);
                                    y3eVar11.invoke(s6wVar, wceVar3, 8);
                                    wceVar3.w(true);
                                    egc egcVar = egc.w;
                                    o7l o7lVarX = p45.X(l7lVar, c7wVar, null);
                                    Object objO14 = wceVar3.o0();
                                    if (objO14 == pk5Var2) {
                                        fqwVar3 = fqwVar11;
                                        fqwVar4 = fqwVar10;
                                        objO14 = new ggm(fqwVar7, fqwVar3, fqwVar4, (byte) 27);
                                        wceVar3.R0(objO14);
                                    } else {
                                        fqwVar3 = fqwVar11;
                                        fqwVar4 = fqwVar10;
                                    }
                                    egcVar.z(vbh.S(o7lVarX, (y3e) objO14), fMin, (Map) w5xVar.getValue(), e21Var3, lglVar3, s6wVar, s6wVar, ufxVar4, jxsVar5, gh5Var6, wceVar3, 2386944);
                                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                    Object objO15 = wceVar3.o0();
                                    byte b2 = 28;
                                    if (objO15 == pk5Var2) {
                                        objO15 = new xun(fqwVar4, fqwVar3, b2);
                                        wceVar3.R0(objO15);
                                    }
                                    o7l o7lVarS2 = vbh.S(o7lVarE, (y3e) objO15);
                                    if (z8) {
                                        owt owtVarB = pwt.b(0.0f);
                                        o7lVarS2.getClass();
                                        o7lVarS2 = isg.X(o7lVarS2, 8.0f, owtVarB, false, 28);
                                    }
                                    mx8 mx8Var2 = zfx.a;
                                    o7l o7lVarN = yg8.n(o7lVarS2, py8.d.d(wceVar3), bb20.k);
                                    o7lVarN.getClass();
                                    Object objO16 = wceVar3.o0();
                                    if (objO16 == pk5Var2) {
                                        objO16 = new te4((byte) 4);
                                        wceVar3.R0(objO16);
                                    }
                                    Function0 function10 = (Function0) objO16;
                                    Object objO17 = wceVar3.o0();
                                    if (objO17 == pk5Var2) {
                                        objO17 = u.d(wceVar3);
                                    }
                                    o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarN, (lgl) objO17, null, true, null, null, function10, 24);
                                    Object objO18 = wceVar3.o0();
                                    if (objO18 == pk5Var2) {
                                        objO18 = new xi4((byte) 2);
                                        wceVar3.R0(objO18);
                                    }
                                    o7l o7lVarC = yhv.c(o7lVarB, false, (Function1) objO18);
                                    mok mokVarC2 = rj3.c(ka3Var, false);
                                    int iHashCode2 = Long.hashCode(wceVar3.T);
                                    q2q q2qVarP2 = wceVar3.p();
                                    o7l o7lVarF2 = e78.F(wceVar3, o7lVarC);
                                    wceVar3.J0();
                                    if (wceVar3.S) {
                                        wceVar3.o(vuhVar);
                                    } else {
                                        wceVar3.U0();
                                    }
                                    h7z.f(wceVar3, mokVarC2, wa1Var);
                                    h7z.f(wceVar3, q2qVarP2, wa1Var2);
                                    u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
                                    h7z.f(wceVar3, o7lVarF2, wa1Var4);
                                    y3eVar12.invoke(s6wVar, wceVar3, 8);
                                    wceVar3.w(true);
                                    Object objO19 = wceVar3.o0();
                                    if (objO19 == pk5Var2) {
                                        objO19 = new x4u(fqwVar5, (byte) 9);
                                        wceVar3.R0(objO19);
                                    }
                                    o7l o7lVarS3 = vbh.S(l7lVar, (y3e) objO19);
                                    mok mokVarC3 = rj3.c(ka3Var, false);
                                    int iHashCode3 = Long.hashCode(wceVar3.T);
                                    q2q q2qVarP3 = wceVar3.p();
                                    o7l o7lVarF3 = e78.F(wceVar3, o7lVarS3);
                                    wceVar3.J0();
                                    if (wceVar3.S) {
                                        wceVar3.o(vuhVar);
                                    } else {
                                        wceVar3.U0();
                                    }
                                    h7z.f(wceVar3, mokVarC3, wa1Var);
                                    h7z.f(wceVar3, q2qVarP3, wa1Var2);
                                    u.A(iHashCode3, wceVar3, wa1Var3, wceVar3, qa0Var);
                                    h7z.f(wceVar3, o7lVarF3, wa1Var4);
                                    y3eVar10.invoke(s6wVar, wceVar3, 8);
                                    wceVar3.w(true);
                                    Map map6 = (Map) w5xVar.getValue();
                                    map6.getClass();
                                    s6wVar.f = map6;
                                    s6wVar.h.h(fqwVar5.g());
                                    s6wVar.i.h(fqwVar6.g());
                                    s6wVar.j.h(fqwVar4.g() + fX0);
                                    s6wVar.k.h(fqwVar4.g());
                                    s6wVar.l.h(fqwVar3.g());
                                    Unit unit = Unit.a;
                                    Map map7 = (Map) w5xVar.getValue();
                                    f7w f7wVar3 = f7wVar;
                                    boolean zF = wceVar3.f(f7wVar3 == null ? -1 : f7wVar3.ordinal()) | wceVar3.j(s6wVar);
                                    Object objO20 = wceVar3.o0();
                                    if (zF || objO20 == pk5Var2) {
                                        objO20 = new jit(f7wVar3, s6wVar, null, (byte) 21);
                                        wceVar3.R0(objO20);
                                    }
                                    isg.m(f7wVar3, map7, (Function2) objO20, wceVar3);
                                } else {
                                    wceVar3.w0();
                                }
                                return Unit.a;
                            }
                        };
                        wceVar = wceVar2;
                        e250.c(o7lVarD, null, false, szr.K(698433409, wceVar, y3eVar13), wceVar, 3072, 6);
                        y3eVar5 = y3eVar12;
                        y3eVar4 = y3eVar10;
                        function5 = function6;
                        y3eVar6 = y3eVar11;
                        z5 = z8;
                        ufxVar2 = ufxVar4;
                        jxsVar2 = jxsVar5;
                    } else {
                        wceVar2.w0();
                        y3eVar10 = y3eVar;
                        y3eVar11 = y3eVar2;
                        y3eVar12 = y3eVar3;
                        z7 = z3;
                        jxsVar4 = jxsVar;
                    }
                    ufxVar3 = ufxVar;
                    wceVar2.x();
                    if (map.isEmpty()) {
                        k530.l("Failed requirement.");
                        return;
                    }
                    Map map4 = q6w.a;
                    fG0 = ln1.G0(24.0f, wceVar2);
                    wceVar2.F0(-1145101623);
                    z8 = z7;
                    fX0 = ((j39) wceVar2.n(lm5.h)).x0(((Configuration) wceVar2.n(AndroidCompositionLocals_androidKt.a)).screenHeightDp);
                    wceVar2.w(false);
                    wceVar2.F0(1128205774);
                    it = map.entrySet().iterator();
                    if (!it.hasNext()) {
                        ea20.f();
                        return;
                    }
                    next = it.next();
                    if (it.hasNext()) {
                        fA = ((p6w) ((Map.Entry) next).getValue()).a(fX0, wceVar2);
                        while (true) {
                            next2 = it.next();
                            fA2 = ((p6w) ((Map.Entry) next2).getValue()).a(fX0, wceVar2);
                            if (Float.compare(fA, fA2) < 0) {
                                fA = fA2;
                                next = next2;
                            }
                            if (!it.hasNext()) {
                                break;
                                break;
                            }
                            z9 = z2;
                            o7lVar2 = o7lVar;
                            gh5Var4 = gh5Var2;
                            function4 = function1;
                            y3eVar12 = y3eVar12;
                            gh5Var3 = gh5Var;
                        }
                    }
                    wceVar2.w(false);
                    f7wVar2 = (f7w) ((Map.Entry) next).getKey();
                    fX1 = ((j39) wceVar2.n(lm5.h)).x0(50.0f);
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        qhv qhvVar3 = new qhv((byte) 20);
                        fm9 fm9Var2 = new fm9(fX1, (byte) 2);
                        j210 j210VarO1 = uq50.o0(0, 0, null, 7);
                        ch8 ch8VarE2 = uq50.E();
                        qhv qhvVar4 = new qhv((byte) 21);
                        e21 e21Var3 = new e21(f7wVar2);
                        e21Var3.a = qhvVar4;
                        e21Var3.b = qhvVar3;
                        e21Var3.c = fm9Var2;
                        e21Var3.d = j210VarO1;
                        e21Var3.e = ch8VarE2;
                        wceVar2.R0(e21Var3);
                        objO1 = e21Var3;
                    }
                    final e21 e21Var4 = (e21) objO1;
                    objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = isg.y(h.b, wceVar2);
                        wceVar2.R0(objO2);
                    }
                    final to6 to6Var2 = (to6) objO2;
                    o7l o7lVarD2 = phw.d(o7lVar2, 1.0f);
                    final ufx ufxVar5 = ufxVar3;
                    final jxs jxsVar6 = jxsVar4;
                    final gh5 gh5Var7 = gh5Var3;
                    final Function0 function8 = function3;
                    final Function1 function9 = function4;
                    final gh5 gh5Var8 = gh5Var4;
                    y3e y3eVar14 = new y3e() { // from class: b6w
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            to6 to6Var3;
                            lgl lglVar;
                            Object objB;
                            e21 e21Var5;
                            fqw fqwVar;
                            fqw fqwVar2;
                            fqw fqwVar3;
                            fqw fqwVar4;
                            ik3 ik3Var = (ik3) obj;
                            rk5 rk5Var2 = (rk5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ik3Var.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                            }
                            wce wceVar3 = (wce) rk5Var2;
                            if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                                Object objO3 = wceVar3.o0();
                                pk5 pk5Var2 = qk5.a;
                                if (objO3 == pk5Var2) {
                                    objO3 = b.a(0.0f);
                                    wceVar3.R0(objO3);
                                }
                                final fqw fqwVar5 = (fqw) objO3;
                                Object objO4 = wceVar3.o0();
                                if (objO4 == pk5Var2) {
                                    objO4 = b.a(0.0f);
                                    wceVar3.R0(objO4);
                                }
                                fqw fqwVar6 = (fqw) objO4;
                                Object objO5 = wceVar3.o0();
                                if (objO5 == pk5Var2) {
                                    objO5 = b.a(0.0f);
                                    wceVar3.R0(objO5);
                                }
                                fqw fqwVar7 = (fqw) objO5;
                                Object objO6 = wceVar3.o0();
                                if (objO6 == pk5Var2) {
                                    objO6 = b.a(0.0f);
                                    wceVar3.R0(objO6);
                                }
                                final fqw fqwVar8 = (fqw) objO6;
                                Object objO7 = wceVar3.o0();
                                if (objO7 == pk5Var2) {
                                    objO7 = b.a(0.0f);
                                    wceVar3.R0(objO7);
                                }
                                fqw fqwVar9 = (fqw) objO7;
                                Object objO8 = wceVar3.o0();
                                if (objO8 == pk5Var2) {
                                    objO8 = u.d(wceVar3);
                                }
                                lgl lglVar2 = (lgl) objO8;
                                qv3 qv3Var = new qv3();
                                to6 to6Var4 = to6Var2;
                                to6Var4.getClass();
                                e21 e21Var6 = e21Var4;
                                e21Var6.getClass();
                                Function0 function10 = function8;
                                function10.getClass();
                                Function1 function11 = function9;
                                function11.getClass();
                                Object objO9 = wceVar3.o0();
                                if (objO9 == pk5Var2) {
                                    to6Var3 = to6Var4;
                                    objO9 = new s6w(to6Var3, function10, e21Var6, qv3Var, function11);
                                    wceVar3.R0(objO9);
                                } else {
                                    to6Var3 = to6Var4;
                                }
                                s6w s6wVar = (s6w) objO9;
                                fqwVar9.h(((j39) wceVar3.n(lm5.h)).x0(ik3Var.b()));
                                wceVar3.F0(1179648269);
                                final Map map5 = map;
                                final LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map5.size()));
                                for (Map.Entry entry : map5.entrySet()) {
                                    linkedHashMap.put(entry.getKey(), Float.valueOf(((p6w) entry.getValue()).a(fqwVar9.g(), wceVar3)));
                                }
                                wceVar3.w(false);
                                float fG = fqwVar9.g();
                                Float f2 = (Float) linkedHashMap.get(s6wVar.g().b);
                                float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
                                Float f3 = (Float) linkedHashMap.get(s6wVar.g().a);
                                float fMin = fG - Float.min(fFloatValue, f3 != null ? f3.floatValue() : 0.0f);
                                boolean zH = wceVar3.h(map5);
                                final Map map6 = map2;
                                boolean zH2 = zH | wceVar3.h(map6);
                                Object objO10 = wceVar3.o0();
                                if (zH2 || objO10 == pk5Var2) {
                                    final float f4 = fG0;
                                    final boolean z12 = z9;
                                    lglVar = lglVar2;
                                    objB = pqw.b(new Function0() { // from class: x5w
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Map map7 = map5;
                                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(map7.size()));
                                            for (Map.Entry entry2 : map7.entrySet()) {
                                                Object key = entry2.getKey();
                                                f7w f7wVar3 = (f7w) entry2.getKey();
                                                p6w p6wVar = (p6w) entry2.getValue();
                                                boolean z13 = f7wVar3 == f7w.Expanded && Intrinsics.f(p6wVar, k6w.b);
                                                float fG2 = 0.0f;
                                                float fFloatValue2 = ((Number) linkedHashMap.getOrDefault(f7wVar3, Float.valueOf(0.0f))).floatValue();
                                                int[] iArr = h6w.a;
                                                float f5 = (iArr[f7wVar3.ordinal()] != 1 && z13) ? 0.0f : f4;
                                                float f6 = 1.0f;
                                                if (iArr[f7wVar3.ordinal()] != 1 && z13) {
                                                    f6 = 0.01f;
                                                }
                                                Map map8 = map6;
                                                if (map8 != null) {
                                                    Float f7 = (Float) map8.get(f7wVar3);
                                                    if (f7 != null) {
                                                        fG2 = f7.floatValue();
                                                    }
                                                } else if (iArr[f7wVar3.ordinal()] != 1 && z13) {
                                                    fG2 = fqwVar5.g() + fqwVar8.g();
                                                }
                                                linkedHashMap2.put(key, new h7w(fFloatValue2, f5, p6wVar, f6, z12, fG2, z13));
                                            }
                                            return linkedHashMap2;
                                        }
                                    });
                                    wceVar3.R0(objB);
                                } else {
                                    objB = objO10;
                                    lglVar = lglVar2;
                                }
                                w5x w5xVar = (w5x) objB;
                                boolean zH3 = wceVar3.h(w5xVar);
                                Object objO11 = wceVar3.o0();
                                if (zH3 || objO11 == pk5Var2) {
                                    objO11 = new ycv((Object) r20, (Object) w5xVar, (byte) 6);
                                    wceVar3.R0(objO11);
                                }
                                wceVar3.l0((Function0) objO11);
                                Object objO12 = wceVar3.o0();
                                if (objO12 == pk5Var2) {
                                    objO12 = new c7w(e21Var6, lglVar, to6Var3, null);
                                    wceVar3.R0(objO12);
                                }
                                c7w c7wVar = (c7w) objO12;
                                gh5Var7.invoke(s6wVar, wceVar3, 8);
                                boolean zJ3 = wceVar3.j(linkedHashMap);
                                Object objO13 = wceVar3.o0();
                                if (zJ3 || objO13 == pk5Var2) {
                                    e21Var5 = r20;
                                    objO13 = new lb((Object) linkedHashMap, (Object) e21Var5, (Object) fqwVar6, (Object) fqwVar8, (Object) fqwVar9, (byte) 19);
                                    fqwVar = fqwVar8;
                                    fqwVar2 = fqwVar9;
                                    wceVar3.R0(objO13);
                                } else {
                                    e21Var5 = r20;
                                    fqwVar = fqwVar8;
                                    fqwVar2 = fqwVar9;
                                }
                                l7l l7lVar = l7l.b;
                                o7l o7lVarS = vbh.S(l7lVar, (y3e) objO13);
                                ka3 ka3Var = jy9.c;
                                mok mokVarC = rj3.c(ka3Var, false);
                                fqw fqwVar10 = fqwVar;
                                fqw fqwVar11 = fqwVar2;
                                int iHashCode = Long.hashCode(wceVar3.T);
                                q2q q2qVarP = wceVar3.p();
                                o7l o7lVarF = e78.F(wceVar3, o7lVarS);
                                jk5.j0.getClass();
                                vuh vuhVar = ik5.b;
                                wceVar3.J0();
                                lgl lglVar3 = lglVar;
                                if (wceVar3.S) {
                                    wceVar3.o(vuhVar);
                                } else {
                                    wceVar3.U0();
                                }
                                wa1 wa1Var = ik5.g;
                                h7z.f(wceVar3, mokVarC, wa1Var);
                                wa1 wa1Var2 = ik5.f;
                                h7z.f(wceVar3, q2qVarP, wa1Var2);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                wa1 wa1Var3 = ik5.j;
                                h7z.b(wceVar3, numValueOf, wa1Var3);
                                qa0 qa0Var = ik5.k;
                                h7z.e(wceVar3, qa0Var);
                                wa1 wa1Var4 = ik5.d;
                                h7z.f(wceVar3, o7lVarF, wa1Var4);
                                y3eVar11.invoke(s6wVar, wceVar3, 8);
                                wceVar3.w(true);
                                egc egcVar = egc.w;
                                o7l o7lVarX = p45.X(l7lVar, c7wVar, null);
                                Object objO14 = wceVar3.o0();
                                if (objO14 == pk5Var2) {
                                    fqwVar3 = fqwVar11;
                                    fqwVar4 = fqwVar10;
                                    objO14 = new ggm(fqwVar7, fqwVar3, fqwVar4, (byte) 27);
                                    wceVar3.R0(objO14);
                                } else {
                                    fqwVar3 = fqwVar11;
                                    fqwVar4 = fqwVar10;
                                }
                                egcVar.z(vbh.S(o7lVarX, (y3e) objO14), fMin, (Map) w5xVar.getValue(), e21Var5, lglVar3, s6wVar, s6wVar, ufxVar5, jxsVar6, gh5Var8, wceVar3, 2386944);
                                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                                Object objO15 = wceVar3.o0();
                                byte b2 = 28;
                                if (objO15 == pk5Var2) {
                                    objO15 = new xun(fqwVar4, fqwVar3, b2);
                                    wceVar3.R0(objO15);
                                }
                                o7l o7lVarS2 = vbh.S(o7lVarE, (y3e) objO15);
                                if (z8) {
                                    owt owtVarB = pwt.b(0.0f);
                                    o7lVarS2.getClass();
                                    o7lVarS2 = isg.X(o7lVarS2, 8.0f, owtVarB, false, 28);
                                }
                                mx8 mx8Var2 = zfx.a;
                                o7l o7lVarN = yg8.n(o7lVarS2, py8.d.d(wceVar3), bb20.k);
                                o7lVarN.getClass();
                                Object objO16 = wceVar3.o0();
                                if (objO16 == pk5Var2) {
                                    objO16 = new te4((byte) 4);
                                    wceVar3.R0(objO16);
                                }
                                Function0 function12 = (Function0) objO16;
                                Object objO17 = wceVar3.o0();
                                if (objO17 == pk5Var2) {
                                    objO17 = u.d(wceVar3);
                                }
                                o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarN, (lgl) objO17, null, true, null, null, function12, 24);
                                Object objO18 = wceVar3.o0();
                                if (objO18 == pk5Var2) {
                                    objO18 = new xi4((byte) 2);
                                    wceVar3.R0(objO18);
                                }
                                o7l o7lVarC = yhv.c(o7lVarB, false, (Function1) objO18);
                                mok mokVarC2 = rj3.c(ka3Var, false);
                                int iHashCode2 = Long.hashCode(wceVar3.T);
                                q2q q2qVarP2 = wceVar3.p();
                                o7l o7lVarF2 = e78.F(wceVar3, o7lVarC);
                                wceVar3.J0();
                                if (wceVar3.S) {
                                    wceVar3.o(vuhVar);
                                } else {
                                    wceVar3.U0();
                                }
                                h7z.f(wceVar3, mokVarC2, wa1Var);
                                h7z.f(wceVar3, q2qVarP2, wa1Var2);
                                u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
                                h7z.f(wceVar3, o7lVarF2, wa1Var4);
                                y3eVar12.invoke(s6wVar, wceVar3, 8);
                                wceVar3.w(true);
                                Object objO19 = wceVar3.o0();
                                if (objO19 == pk5Var2) {
                                    objO19 = new x4u(fqwVar5, (byte) 9);
                                    wceVar3.R0(objO19);
                                }
                                o7l o7lVarS3 = vbh.S(l7lVar, (y3e) objO19);
                                mok mokVarC3 = rj3.c(ka3Var, false);
                                int iHashCode3 = Long.hashCode(wceVar3.T);
                                q2q q2qVarP3 = wceVar3.p();
                                o7l o7lVarF3 = e78.F(wceVar3, o7lVarS3);
                                wceVar3.J0();
                                if (wceVar3.S) {
                                    wceVar3.o(vuhVar);
                                } else {
                                    wceVar3.U0();
                                }
                                h7z.f(wceVar3, mokVarC3, wa1Var);
                                h7z.f(wceVar3, q2qVarP3, wa1Var2);
                                u.A(iHashCode3, wceVar3, wa1Var3, wceVar3, qa0Var);
                                h7z.f(wceVar3, o7lVarF3, wa1Var4);
                                y3eVar10.invoke(s6wVar, wceVar3, 8);
                                wceVar3.w(true);
                                Map map7 = (Map) w5xVar.getValue();
                                map7.getClass();
                                s6wVar.f = map7;
                                s6wVar.h.h(fqwVar5.g());
                                s6wVar.i.h(fqwVar6.g());
                                s6wVar.j.h(fqwVar4.g() + fX0);
                                s6wVar.k.h(fqwVar4.g());
                                s6wVar.l.h(fqwVar3.g());
                                Unit unit = Unit.a;
                                Map map8 = (Map) w5xVar.getValue();
                                f7w f7wVar3 = f7wVar;
                                boolean zF = wceVar3.f(f7wVar3 == null ? -1 : f7wVar3.ordinal()) | wceVar3.j(s6wVar);
                                Object objO20 = wceVar3.o0();
                                if (zF || objO20 == pk5Var2) {
                                    objO20 = new jit(f7wVar3, s6wVar, null, (byte) 21);
                                    wceVar3.R0(objO20);
                                }
                                isg.m(f7wVar3, map8, (Function2) objO20, wceVar3);
                            } else {
                                wceVar3.w0();
                            }
                            return Unit.a;
                        }
                    };
                    wceVar = wceVar2;
                    e250.c(o7lVarD2, null, false, szr.K(698433409, wceVar, y3eVar14), wceVar, 3072, 6);
                    y3eVar5 = y3eVar12;
                    y3eVar4 = y3eVar10;
                    function5 = function8;
                    y3eVar6 = y3eVar11;
                    z5 = z8;
                    ufxVar2 = ufxVar5;
                    jxsVar2 = jxsVar6;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    y3eVar4 = y3eVar;
                    y3eVar5 = y3eVar3;
                    z5 = z3;
                    jxsVar2 = jxsVar;
                    ufxVar2 = ufxVar;
                    function5 = function3;
                    y3eVar6 = y3eVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: c6w
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            int iI1 = p45.i0(i3);
                            this.b.c(map, z2, gh5Var, gh5Var2, o7lVar, function5, f7wVar, function1, y3eVar4, y3eVar6, y3eVar5, z5, function2, map2, jxsVar2, ufxVar2, (rk5) obj, iI0, iI1, i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 48;
            if ((i3 & 3072) == 0) {
                if ((i3 & 4096) == 0) {
                    zJ2 = wceVar2.h(map2);
                } else {
                    zJ2 = wceVar2.j(map2);
                }
                i7 |= zJ2 ? 2048 : 1024;
            }
            i11 = i7;
            i12 = i4 & 16384;
            if (i12 != 0) {
                i13 = i11 | 24576;
            } else if ((i3 & 24576) == 0) {
                if ((i3 & 32768) == 0) {
                    zJ = wceVar2.h(jxsVar);
                } else {
                    zJ = wceVar2.j(jxsVar);
                }
                i13 = i11 | (zJ ? 16384 : 8192);
            } else {
                i13 = i11;
            }
            if ((i3 & 196608) != 0) {
                if ((i4 & 32768) == 0) {
                    i16 = 131072;
                }
                i13 |= i16;
            }
            int i110 = i13;
            if ((i5 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (wceVar2.t0(i5 & 1, z4)) {
                wceVar2.y0();
                i14 = i2 & 1;
                pk5Var = qk5.a;
                if (i14 != 0) {
                    if (i15 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new kqv((byte) 19);
                            wceVar2.R0(objO0);
                        }
                        function3 = (Function0) objO0;
                    }
                    if (i17 != 0) {
                        y3eVar7 = yqk.e;
                    } else {
                        y3eVar7 = y3eVar;
                    }
                    if (i18 != 0) {
                        y3eVar8 = yqk.f;
                    } else {
                        y3eVar8 = y3eVar2;
                    }
                    if (i6 != 0) {
                        y3eVar9 = yqk.g;
                    } else {
                        y3eVar9 = y3eVar3;
                    }
                    if (i9 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i12 != 0) {
                        jxsVar3 = null;
                    } else {
                        jxsVar3 = jxsVar;
                    }
                    if ((i4 & 32768) != 0) {
                        mx8 mx8Var2 = zfx.a;
                        boolean z12 = z6;
                        y3eVar10 = y3eVar7;
                        z7 = z12;
                        y3eVar11 = y3eVar8;
                        ufxVar3 = py8.d;
                        y3eVar12 = y3eVar9;
                        jxsVar4 = jxsVar3;
                    } else {
                        boolean z13 = z6;
                        y3eVar10 = y3eVar7;
                        z7 = z13;
                        y3eVar11 = y3eVar8;
                        y3eVar12 = y3eVar9;
                        jxsVar4 = jxsVar3;
                        ufxVar3 = ufxVar;
                    }
                } else {
                    if (i15 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new kqv((byte) 19);
                            wceVar2.R0(objO0);
                        }
                        function3 = (Function0) objO0;
                    }
                    if (i17 != 0) {
                        y3eVar7 = yqk.e;
                    } else {
                        y3eVar7 = y3eVar;
                    }
                    if (i18 != 0) {
                        y3eVar8 = yqk.f;
                    } else {
                        y3eVar8 = y3eVar2;
                    }
                    if (i6 != 0) {
                        y3eVar9 = yqk.g;
                    } else {
                        y3eVar9 = y3eVar3;
                    }
                    if (i9 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i12 != 0) {
                        jxsVar3 = null;
                    } else {
                        jxsVar3 = jxsVar;
                    }
                    if ((i4 & 32768) != 0) {
                        mx8 mx8Var3 = zfx.a;
                        boolean z14 = z6;
                        y3eVar10 = y3eVar7;
                        z7 = z14;
                        y3eVar11 = y3eVar8;
                        ufxVar3 = py8.d;
                        y3eVar12 = y3eVar9;
                        jxsVar4 = jxsVar3;
                    } else {
                        boolean z15 = z6;
                        y3eVar10 = y3eVar7;
                        z7 = z15;
                        y3eVar11 = y3eVar8;
                        y3eVar12 = y3eVar9;
                        jxsVar4 = jxsVar3;
                        ufxVar3 = ufxVar;
                    }
                }
                wceVar2.x();
                if (map.isEmpty()) {
                    k530.l("Failed requirement.");
                    return;
                }
                Map map5 = q6w.a;
                fG0 = ln1.G0(24.0f, wceVar2);
                wceVar2.F0(-1145101623);
                z8 = z7;
                fX0 = ((j39) wceVar2.n(lm5.h)).x0(((Configuration) wceVar2.n(AndroidCompositionLocals_androidKt.a)).screenHeightDp);
                wceVar2.w(false);
                wceVar2.F0(1128205774);
                it = map.entrySet().iterator();
                if (!it.hasNext()) {
                    ea20.f();
                    return;
                }
                next = it.next();
                if (it.hasNext()) {
                    fA = ((p6w) ((Map.Entry) next).getValue()).a(fX0, wceVar2);
                    while (true) {
                        next2 = it.next();
                        fA2 = ((p6w) ((Map.Entry) next2).getValue()).a(fX0, wceVar2);
                        if (Float.compare(fA, fA2) < 0) {
                            fA = fA2;
                            next = next2;
                        }
                        if (!it.hasNext()) {
                            break;
                            break;
                        }
                        z9 = z2;
                        o7lVar2 = o7lVar;
                        gh5Var4 = gh5Var2;
                        function4 = function1;
                        y3eVar12 = y3eVar12;
                        gh5Var3 = gh5Var;
                    }
                }
                wceVar2.w(false);
                f7wVar2 = (f7w) ((Map.Entry) next).getKey();
                fX1 = ((j39) wceVar2.n(lm5.h)).x0(50.0f);
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    qhv qhvVar5 = new qhv((byte) 20);
                    fm9 fm9Var3 = new fm9(fX1, (byte) 2);
                    j210 j210VarO2 = uq50.o0(0, 0, null, 7);
                    ch8 ch8VarE3 = uq50.E();
                    qhv qhvVar6 = new qhv((byte) 21);
                    e21 e21Var5 = new e21(f7wVar2);
                    e21Var5.a = qhvVar6;
                    e21Var5.b = qhvVar5;
                    e21Var5.c = fm9Var3;
                    e21Var5.d = j210VarO2;
                    e21Var5.e = ch8VarE3;
                    wceVar2.R0(e21Var5);
                    objO1 = e21Var5;
                }
                final e21 e21Var6 = (e21) objO1;
                objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = isg.y(h.b, wceVar2);
                    wceVar2.R0(objO2);
                }
                final to6 to6Var3 = (to6) objO2;
                o7l o7lVarD3 = phw.d(o7lVar2, 1.0f);
                final ufx ufxVar6 = ufxVar3;
                final jxs jxsVar7 = jxsVar4;
                final gh5 gh5Var9 = gh5Var3;
                final Function0 function10 = function3;
                final Function1 function11 = function4;
                final gh5 gh5Var10 = gh5Var4;
                y3e y3eVar15 = new y3e() { // from class: b6w
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        to6 to6Var4;
                        lgl lglVar;
                        Object objB;
                        e21 e21Var7;
                        fqw fqwVar;
                        fqw fqwVar2;
                        fqw fqwVar3;
                        fqw fqwVar4;
                        ik3 ik3Var = (ik3) obj;
                        rk5 rk5Var2 = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ik3Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                        }
                        wce wceVar3 = (wce) rk5Var2;
                        if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                            Object objO3 = wceVar3.o0();
                            pk5 pk5Var2 = qk5.a;
                            if (objO3 == pk5Var2) {
                                objO3 = b.a(0.0f);
                                wceVar3.R0(objO3);
                            }
                            final fqw fqwVar5 = (fqw) objO3;
                            Object objO4 = wceVar3.o0();
                            if (objO4 == pk5Var2) {
                                objO4 = b.a(0.0f);
                                wceVar3.R0(objO4);
                            }
                            fqw fqwVar6 = (fqw) objO4;
                            Object objO5 = wceVar3.o0();
                            if (objO5 == pk5Var2) {
                                objO5 = b.a(0.0f);
                                wceVar3.R0(objO5);
                            }
                            fqw fqwVar7 = (fqw) objO5;
                            Object objO6 = wceVar3.o0();
                            if (objO6 == pk5Var2) {
                                objO6 = b.a(0.0f);
                                wceVar3.R0(objO6);
                            }
                            final fqw fqwVar8 = (fqw) objO6;
                            Object objO7 = wceVar3.o0();
                            if (objO7 == pk5Var2) {
                                objO7 = b.a(0.0f);
                                wceVar3.R0(objO7);
                            }
                            fqw fqwVar9 = (fqw) objO7;
                            Object objO8 = wceVar3.o0();
                            if (objO8 == pk5Var2) {
                                objO8 = u.d(wceVar3);
                            }
                            lgl lglVar2 = (lgl) objO8;
                            qv3 qv3Var = new qv3();
                            to6 to6Var5 = to6Var3;
                            to6Var5.getClass();
                            e21 e21Var8 = e21Var6;
                            e21Var8.getClass();
                            Function0 function12 = function10;
                            function12.getClass();
                            Function1 function13 = function11;
                            function13.getClass();
                            Object objO9 = wceVar3.o0();
                            if (objO9 == pk5Var2) {
                                to6Var4 = to6Var5;
                                objO9 = new s6w(to6Var4, function12, e21Var8, qv3Var, function13);
                                wceVar3.R0(objO9);
                            } else {
                                to6Var4 = to6Var5;
                            }
                            s6w s6wVar = (s6w) objO9;
                            fqwVar9.h(((j39) wceVar3.n(lm5.h)).x0(ik3Var.b()));
                            wceVar3.F0(1179648269);
                            final Map map6 = map;
                            final LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map6.size()));
                            for (Map.Entry entry : map6.entrySet()) {
                                linkedHashMap.put(entry.getKey(), Float.valueOf(((p6w) entry.getValue()).a(fqwVar9.g(), wceVar3)));
                            }
                            wceVar3.w(false);
                            float fG = fqwVar9.g();
                            Float f2 = (Float) linkedHashMap.get(s6wVar.g().b);
                            float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
                            Float f3 = (Float) linkedHashMap.get(s6wVar.g().a);
                            float fMin = fG - Float.min(fFloatValue, f3 != null ? f3.floatValue() : 0.0f);
                            boolean zH = wceVar3.h(map6);
                            final Map map7 = map2;
                            boolean zH2 = zH | wceVar3.h(map7);
                            Object objO10 = wceVar3.o0();
                            if (zH2 || objO10 == pk5Var2) {
                                final float f4 = fG0;
                                final boolean z16 = z9;
                                lglVar = lglVar2;
                                objB = pqw.b(new Function0() { // from class: x5w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Map map8 = map6;
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(map8.size()));
                                        for (Map.Entry entry2 : map8.entrySet()) {
                                            Object key = entry2.getKey();
                                            f7w f7wVar3 = (f7w) entry2.getKey();
                                            p6w p6wVar = (p6w) entry2.getValue();
                                            boolean z17 = f7wVar3 == f7w.Expanded && Intrinsics.f(p6wVar, k6w.b);
                                            float fG2 = 0.0f;
                                            float fFloatValue2 = ((Number) linkedHashMap.getOrDefault(f7wVar3, Float.valueOf(0.0f))).floatValue();
                                            int[] iArr = h6w.a;
                                            float f5 = (iArr[f7wVar3.ordinal()] != 1 && z17) ? 0.0f : f4;
                                            float f6 = 1.0f;
                                            if (iArr[f7wVar3.ordinal()] != 1 && z17) {
                                                f6 = 0.01f;
                                            }
                                            Map map9 = map7;
                                            if (map9 != null) {
                                                Float f7 = (Float) map9.get(f7wVar3);
                                                if (f7 != null) {
                                                    fG2 = f7.floatValue();
                                                }
                                            } else if (iArr[f7wVar3.ordinal()] != 1 && z17) {
                                                fG2 = fqwVar5.g() + fqwVar8.g();
                                            }
                                            linkedHashMap2.put(key, new h7w(fFloatValue2, f5, p6wVar, f6, z16, fG2, z17));
                                        }
                                        return linkedHashMap2;
                                    }
                                });
                                wceVar3.R0(objB);
                            } else {
                                objB = objO10;
                                lglVar = lglVar2;
                            }
                            w5x w5xVar = (w5x) objB;
                            boolean zH3 = wceVar3.h(w5xVar);
                            Object objO11 = wceVar3.o0();
                            if (zH3 || objO11 == pk5Var2) {
                                objO11 = new ycv((Object) r20, (Object) w5xVar, (byte) 6);
                                wceVar3.R0(objO11);
                            }
                            wceVar3.l0((Function0) objO11);
                            Object objO12 = wceVar3.o0();
                            if (objO12 == pk5Var2) {
                                objO12 = new c7w(e21Var8, lglVar, to6Var4, null);
                                wceVar3.R0(objO12);
                            }
                            c7w c7wVar = (c7w) objO12;
                            gh5Var9.invoke(s6wVar, wceVar3, 8);
                            boolean zJ3 = wceVar3.j(linkedHashMap);
                            Object objO13 = wceVar3.o0();
                            if (zJ3 || objO13 == pk5Var2) {
                                e21Var7 = r20;
                                objO13 = new lb((Object) linkedHashMap, (Object) e21Var7, (Object) fqwVar6, (Object) fqwVar8, (Object) fqwVar9, (byte) 19);
                                fqwVar = fqwVar8;
                                fqwVar2 = fqwVar9;
                                wceVar3.R0(objO13);
                            } else {
                                e21Var7 = r20;
                                fqwVar = fqwVar8;
                                fqwVar2 = fqwVar9;
                            }
                            l7l l7lVar = l7l.b;
                            o7l o7lVarS = vbh.S(l7lVar, (y3e) objO13);
                            ka3 ka3Var = jy9.c;
                            mok mokVarC = rj3.c(ka3Var, false);
                            fqw fqwVar10 = fqwVar;
                            fqw fqwVar11 = fqwVar2;
                            int iHashCode = Long.hashCode(wceVar3.T);
                            q2q q2qVarP = wceVar3.p();
                            o7l o7lVarF = e78.F(wceVar3, o7lVarS);
                            jk5.j0.getClass();
                            vuh vuhVar = ik5.b;
                            wceVar3.J0();
                            lgl lglVar3 = lglVar;
                            if (wceVar3.S) {
                                wceVar3.o(vuhVar);
                            } else {
                                wceVar3.U0();
                            }
                            wa1 wa1Var = ik5.g;
                            h7z.f(wceVar3, mokVarC, wa1Var);
                            wa1 wa1Var2 = ik5.f;
                            h7z.f(wceVar3, q2qVarP, wa1Var2);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            wa1 wa1Var3 = ik5.j;
                            h7z.b(wceVar3, numValueOf, wa1Var3);
                            qa0 qa0Var = ik5.k;
                            h7z.e(wceVar3, qa0Var);
                            wa1 wa1Var4 = ik5.d;
                            h7z.f(wceVar3, o7lVarF, wa1Var4);
                            y3eVar11.invoke(s6wVar, wceVar3, 8);
                            wceVar3.w(true);
                            egc egcVar = egc.w;
                            o7l o7lVarX = p45.X(l7lVar, c7wVar, null);
                            Object objO14 = wceVar3.o0();
                            if (objO14 == pk5Var2) {
                                fqwVar3 = fqwVar11;
                                fqwVar4 = fqwVar10;
                                objO14 = new ggm(fqwVar7, fqwVar3, fqwVar4, (byte) 27);
                                wceVar3.R0(objO14);
                            } else {
                                fqwVar3 = fqwVar11;
                                fqwVar4 = fqwVar10;
                            }
                            egcVar.z(vbh.S(o7lVarX, (y3e) objO14), fMin, (Map) w5xVar.getValue(), e21Var7, lglVar3, s6wVar, s6wVar, ufxVar6, jxsVar7, gh5Var10, wceVar3, 2386944);
                            o7l o7lVarE = phw.e(l7lVar, 1.0f);
                            Object objO15 = wceVar3.o0();
                            byte b2 = 28;
                            if (objO15 == pk5Var2) {
                                objO15 = new xun(fqwVar4, fqwVar3, b2);
                                wceVar3.R0(objO15);
                            }
                            o7l o7lVarS2 = vbh.S(o7lVarE, (y3e) objO15);
                            if (z8) {
                                owt owtVarB = pwt.b(0.0f);
                                o7lVarS2.getClass();
                                o7lVarS2 = isg.X(o7lVarS2, 8.0f, owtVarB, false, 28);
                            }
                            mx8 mx8Var4 = zfx.a;
                            o7l o7lVarN = yg8.n(o7lVarS2, py8.d.d(wceVar3), bb20.k);
                            o7lVarN.getClass();
                            Object objO16 = wceVar3.o0();
                            if (objO16 == pk5Var2) {
                                objO16 = new te4((byte) 4);
                                wceVar3.R0(objO16);
                            }
                            Function0 function14 = (Function0) objO16;
                            Object objO17 = wceVar3.o0();
                            if (objO17 == pk5Var2) {
                                objO17 = u.d(wceVar3);
                            }
                            o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarN, (lgl) objO17, null, true, null, null, function14, 24);
                            Object objO18 = wceVar3.o0();
                            if (objO18 == pk5Var2) {
                                objO18 = new xi4((byte) 2);
                                wceVar3.R0(objO18);
                            }
                            o7l o7lVarC = yhv.c(o7lVarB, false, (Function1) objO18);
                            mok mokVarC2 = rj3.c(ka3Var, false);
                            int iHashCode2 = Long.hashCode(wceVar3.T);
                            q2q q2qVarP2 = wceVar3.p();
                            o7l o7lVarF2 = e78.F(wceVar3, o7lVarC);
                            wceVar3.J0();
                            if (wceVar3.S) {
                                wceVar3.o(vuhVar);
                            } else {
                                wceVar3.U0();
                            }
                            h7z.f(wceVar3, mokVarC2, wa1Var);
                            h7z.f(wceVar3, q2qVarP2, wa1Var2);
                            u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
                            h7z.f(wceVar3, o7lVarF2, wa1Var4);
                            y3eVar12.invoke(s6wVar, wceVar3, 8);
                            wceVar3.w(true);
                            Object objO19 = wceVar3.o0();
                            if (objO19 == pk5Var2) {
                                objO19 = new x4u(fqwVar5, (byte) 9);
                                wceVar3.R0(objO19);
                            }
                            o7l o7lVarS3 = vbh.S(l7lVar, (y3e) objO19);
                            mok mokVarC3 = rj3.c(ka3Var, false);
                            int iHashCode3 = Long.hashCode(wceVar3.T);
                            q2q q2qVarP3 = wceVar3.p();
                            o7l o7lVarF3 = e78.F(wceVar3, o7lVarS3);
                            wceVar3.J0();
                            if (wceVar3.S) {
                                wceVar3.o(vuhVar);
                            } else {
                                wceVar3.U0();
                            }
                            h7z.f(wceVar3, mokVarC3, wa1Var);
                            h7z.f(wceVar3, q2qVarP3, wa1Var2);
                            u.A(iHashCode3, wceVar3, wa1Var3, wceVar3, qa0Var);
                            h7z.f(wceVar3, o7lVarF3, wa1Var4);
                            y3eVar10.invoke(s6wVar, wceVar3, 8);
                            wceVar3.w(true);
                            Map map8 = (Map) w5xVar.getValue();
                            map8.getClass();
                            s6wVar.f = map8;
                            s6wVar.h.h(fqwVar5.g());
                            s6wVar.i.h(fqwVar6.g());
                            s6wVar.j.h(fqwVar4.g() + fX0);
                            s6wVar.k.h(fqwVar4.g());
                            s6wVar.l.h(fqwVar3.g());
                            Unit unit = Unit.a;
                            Map map9 = (Map) w5xVar.getValue();
                            f7w f7wVar3 = f7wVar;
                            boolean zF = wceVar3.f(f7wVar3 == null ? -1 : f7wVar3.ordinal()) | wceVar3.j(s6wVar);
                            Object objO20 = wceVar3.o0();
                            if (zF || objO20 == pk5Var2) {
                                objO20 = new jit(f7wVar3, s6wVar, null, (byte) 21);
                                wceVar3.R0(objO20);
                            }
                            isg.m(f7wVar3, map9, (Function2) objO20, wceVar3);
                        } else {
                            wceVar3.w0();
                        }
                        return Unit.a;
                    }
                };
                wceVar = wceVar2;
                e250.c(o7lVarD3, null, false, szr.K(698433409, wceVar, y3eVar15), wceVar, 3072, 6);
                y3eVar5 = y3eVar12;
                y3eVar4 = y3eVar10;
                function5 = function10;
                y3eVar6 = y3eVar11;
                z5 = z8;
                ufxVar2 = ufxVar6;
                jxsVar2 = jxsVar7;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                y3eVar4 = y3eVar;
                y3eVar5 = y3eVar3;
                z5 = z3;
                jxsVar2 = jxsVar;
                ufxVar2 = ufxVar;
                function5 = function3;
                y3eVar6 = y3eVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: c6w
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        int iI1 = p45.i0(i3);
                        this.b.c(map, z2, gh5Var, gh5Var2, o7lVar, function5, f7wVar, function1, y3eVar4, y3eVar6, y3eVar5, z5, function2, map2, jxsVar2, ufxVar2, (rk5) obj, iI0, iI1, i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 805306368;
        i6 = i4 & 1024;
        if (i6 != 0) {
            i7 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            if (wceVar2.j(y3eVar3)) {
                i8 = 4;
            } else {
                i8 = 2;
            }
            i7 = i3 | i8;
        } else {
            i7 = i3;
        }
        i9 = i4 & 2048;
        if (i9 != 0) {
            if ((i3 & 48) == 0) {
                if (wceVar2.i(z3)) {
                    i10 = 32;
                } else {
                    i10 = 16;
                }
                i7 |= i10;
            }
            if ((i3 & 3072) == 0) {
                if ((i3 & 4096) == 0) {
                    zJ2 = wceVar2.h(map2);
                } else {
                    zJ2 = wceVar2.j(map2);
                }
                i7 |= zJ2 ? 2048 : 1024;
            }
            i11 = i7;
            i12 = i4 & 16384;
            if (i12 != 0) {
                i13 = i11 | 24576;
            } else if ((i3 & 24576) == 0) {
                if ((i3 & 32768) == 0) {
                    zJ = wceVar2.h(jxsVar);
                } else {
                    zJ = wceVar2.j(jxsVar);
                }
                i13 = i11 | (zJ ? 16384 : 8192);
            } else {
                i13 = i11;
            }
            if ((i3 & 196608) != 0) {
                if ((i4 & 32768) == 0) {
                    i16 = 131072;
                }
                i13 |= i16;
            }
            int i111 = i13;
            if ((i5 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (wceVar2.t0(i5 & 1, z4)) {
                wceVar2.y0();
                i14 = i2 & 1;
                pk5Var = qk5.a;
                if (i14 != 0) {
                    if (i15 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new kqv((byte) 19);
                            wceVar2.R0(objO0);
                        }
                        function3 = (Function0) objO0;
                    }
                    if (i17 != 0) {
                        y3eVar7 = yqk.e;
                    } else {
                        y3eVar7 = y3eVar;
                    }
                    if (i18 != 0) {
                        y3eVar8 = yqk.f;
                    } else {
                        y3eVar8 = y3eVar2;
                    }
                    if (i6 != 0) {
                        y3eVar9 = yqk.g;
                    } else {
                        y3eVar9 = y3eVar3;
                    }
                    if (i9 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i12 != 0) {
                        jxsVar3 = null;
                    } else {
                        jxsVar3 = jxsVar;
                    }
                    if ((i4 & 32768) != 0) {
                        mx8 mx8Var4 = zfx.a;
                        boolean z16 = z6;
                        y3eVar10 = y3eVar7;
                        z7 = z16;
                        y3eVar11 = y3eVar8;
                        ufxVar3 = py8.d;
                        y3eVar12 = y3eVar9;
                        jxsVar4 = jxsVar3;
                    } else {
                        boolean z17 = z6;
                        y3eVar10 = y3eVar7;
                        z7 = z17;
                        y3eVar11 = y3eVar8;
                        y3eVar12 = y3eVar9;
                        jxsVar4 = jxsVar3;
                        ufxVar3 = ufxVar;
                    }
                } else {
                    if (i15 != 0) {
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new kqv((byte) 19);
                            wceVar2.R0(objO0);
                        }
                        function3 = (Function0) objO0;
                    }
                    if (i17 != 0) {
                        y3eVar7 = yqk.e;
                    } else {
                        y3eVar7 = y3eVar;
                    }
                    if (i18 != 0) {
                        y3eVar8 = yqk.f;
                    } else {
                        y3eVar8 = y3eVar2;
                    }
                    if (i6 != 0) {
                        y3eVar9 = yqk.g;
                    } else {
                        y3eVar9 = y3eVar3;
                    }
                    if (i9 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    if (i12 != 0) {
                        jxsVar3 = null;
                    } else {
                        jxsVar3 = jxsVar;
                    }
                    if ((i4 & 32768) != 0) {
                        mx8 mx8Var5 = zfx.a;
                        boolean z18 = z6;
                        y3eVar10 = y3eVar7;
                        z7 = z18;
                        y3eVar11 = y3eVar8;
                        ufxVar3 = py8.d;
                        y3eVar12 = y3eVar9;
                        jxsVar4 = jxsVar3;
                    } else {
                        boolean z19 = z6;
                        y3eVar10 = y3eVar7;
                        z7 = z19;
                        y3eVar11 = y3eVar8;
                        y3eVar12 = y3eVar9;
                        jxsVar4 = jxsVar3;
                        ufxVar3 = ufxVar;
                    }
                }
                wceVar2.x();
                if (map.isEmpty()) {
                    k530.l("Failed requirement.");
                    return;
                }
                Map map6 = q6w.a;
                fG0 = ln1.G0(24.0f, wceVar2);
                wceVar2.F0(-1145101623);
                z8 = z7;
                fX0 = ((j39) wceVar2.n(lm5.h)).x0(((Configuration) wceVar2.n(AndroidCompositionLocals_androidKt.a)).screenHeightDp);
                wceVar2.w(false);
                wceVar2.F0(1128205774);
                it = map.entrySet().iterator();
                if (!it.hasNext()) {
                    ea20.f();
                    return;
                }
                next = it.next();
                if (it.hasNext()) {
                    fA = ((p6w) ((Map.Entry) next).getValue()).a(fX0, wceVar2);
                    while (true) {
                        next2 = it.next();
                        fA2 = ((p6w) ((Map.Entry) next2).getValue()).a(fX0, wceVar2);
                        if (Float.compare(fA, fA2) < 0) {
                            fA = fA2;
                            next = next2;
                        }
                        if (!it.hasNext()) {
                            break;
                            break;
                        }
                        z9 = z2;
                        o7lVar2 = o7lVar;
                        gh5Var4 = gh5Var2;
                        function4 = function1;
                        y3eVar12 = y3eVar12;
                        gh5Var3 = gh5Var;
                    }
                }
                wceVar2.w(false);
                f7wVar2 = (f7w) ((Map.Entry) next).getKey();
                fX1 = ((j39) wceVar2.n(lm5.h)).x0(50.0f);
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    qhv qhvVar7 = new qhv((byte) 20);
                    fm9 fm9Var4 = new fm9(fX1, (byte) 2);
                    j210 j210VarO3 = uq50.o0(0, 0, null, 7);
                    ch8 ch8VarE4 = uq50.E();
                    qhv qhvVar8 = new qhv((byte) 21);
                    e21 e21Var7 = new e21(f7wVar2);
                    e21Var7.a = qhvVar8;
                    e21Var7.b = qhvVar7;
                    e21Var7.c = fm9Var4;
                    e21Var7.d = j210VarO3;
                    e21Var7.e = ch8VarE4;
                    wceVar2.R0(e21Var7);
                    objO1 = e21Var7;
                }
                final e21 e21Var8 = (e21) objO1;
                objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = isg.y(h.b, wceVar2);
                    wceVar2.R0(objO2);
                }
                final to6 to6Var4 = (to6) objO2;
                o7l o7lVarD4 = phw.d(o7lVar2, 1.0f);
                final ufx ufxVar7 = ufxVar3;
                final jxs jxsVar8 = jxsVar4;
                final gh5 gh5Var11 = gh5Var3;
                final Function0 function12 = function3;
                final Function1 function13 = function4;
                final gh5 gh5Var12 = gh5Var4;
                y3e y3eVar16 = new y3e() { // from class: b6w
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                     */
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        to6 to6Var5;
                        lgl lglVar;
                        Object objB;
                        e21 e21Var9;
                        fqw fqwVar;
                        fqw fqwVar2;
                        fqw fqwVar3;
                        fqw fqwVar4;
                        ik3 ik3Var = (ik3) obj;
                        rk5 rk5Var2 = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ik3Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                        }
                        wce wceVar3 = (wce) rk5Var2;
                        if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                            Object objO3 = wceVar3.o0();
                            pk5 pk5Var2 = qk5.a;
                            if (objO3 == pk5Var2) {
                                objO3 = b.a(0.0f);
                                wceVar3.R0(objO3);
                            }
                            final fqw fqwVar5 = (fqw) objO3;
                            Object objO4 = wceVar3.o0();
                            if (objO4 == pk5Var2) {
                                objO4 = b.a(0.0f);
                                wceVar3.R0(objO4);
                            }
                            fqw fqwVar6 = (fqw) objO4;
                            Object objO5 = wceVar3.o0();
                            if (objO5 == pk5Var2) {
                                objO5 = b.a(0.0f);
                                wceVar3.R0(objO5);
                            }
                            fqw fqwVar7 = (fqw) objO5;
                            Object objO6 = wceVar3.o0();
                            if (objO6 == pk5Var2) {
                                objO6 = b.a(0.0f);
                                wceVar3.R0(objO6);
                            }
                            final fqw fqwVar8 = (fqw) objO6;
                            Object objO7 = wceVar3.o0();
                            if (objO7 == pk5Var2) {
                                objO7 = b.a(0.0f);
                                wceVar3.R0(objO7);
                            }
                            fqw fqwVar9 = (fqw) objO7;
                            Object objO8 = wceVar3.o0();
                            if (objO8 == pk5Var2) {
                                objO8 = u.d(wceVar3);
                            }
                            lgl lglVar2 = (lgl) objO8;
                            qv3 qv3Var = new qv3();
                            to6 to6Var6 = to6Var4;
                            to6Var6.getClass();
                            e21 e21Var10 = e21Var8;
                            e21Var10.getClass();
                            Function0 function14 = function12;
                            function14.getClass();
                            Function1 function15 = function13;
                            function15.getClass();
                            Object objO9 = wceVar3.o0();
                            if (objO9 == pk5Var2) {
                                to6Var5 = to6Var6;
                                objO9 = new s6w(to6Var5, function14, e21Var10, qv3Var, function15);
                                wceVar3.R0(objO9);
                            } else {
                                to6Var5 = to6Var6;
                            }
                            s6w s6wVar = (s6w) objO9;
                            fqwVar9.h(((j39) wceVar3.n(lm5.h)).x0(ik3Var.b()));
                            wceVar3.F0(1179648269);
                            final Map map7 = map;
                            final LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map7.size()));
                            for (Map.Entry entry : map7.entrySet()) {
                                linkedHashMap.put(entry.getKey(), Float.valueOf(((p6w) entry.getValue()).a(fqwVar9.g(), wceVar3)));
                            }
                            wceVar3.w(false);
                            float fG = fqwVar9.g();
                            Float f2 = (Float) linkedHashMap.get(s6wVar.g().b);
                            float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
                            Float f3 = (Float) linkedHashMap.get(s6wVar.g().a);
                            float fMin = fG - Float.min(fFloatValue, f3 != null ? f3.floatValue() : 0.0f);
                            boolean zH = wceVar3.h(map7);
                            final Map map8 = map2;
                            boolean zH2 = zH | wceVar3.h(map8);
                            Object objO10 = wceVar3.o0();
                            if (zH2 || objO10 == pk5Var2) {
                                final float f4 = fG0;
                                final boolean z110 = z9;
                                lglVar = lglVar2;
                                objB = pqw.b(new Function0() { // from class: x5w
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Map map9 = map7;
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(map9.size()));
                                        for (Map.Entry entry2 : map9.entrySet()) {
                                            Object key = entry2.getKey();
                                            f7w f7wVar3 = (f7w) entry2.getKey();
                                            p6w p6wVar = (p6w) entry2.getValue();
                                            boolean z111 = f7wVar3 == f7w.Expanded && Intrinsics.f(p6wVar, k6w.b);
                                            float fG2 = 0.0f;
                                            float fFloatValue2 = ((Number) linkedHashMap.getOrDefault(f7wVar3, Float.valueOf(0.0f))).floatValue();
                                            int[] iArr = h6w.a;
                                            float f5 = (iArr[f7wVar3.ordinal()] != 1 && z111) ? 0.0f : f4;
                                            float f6 = 1.0f;
                                            if (iArr[f7wVar3.ordinal()] != 1 && z111) {
                                                f6 = 0.01f;
                                            }
                                            Map map10 = map8;
                                            if (map10 != null) {
                                                Float f7 = (Float) map10.get(f7wVar3);
                                                if (f7 != null) {
                                                    fG2 = f7.floatValue();
                                                }
                                            } else if (iArr[f7wVar3.ordinal()] != 1 && z111) {
                                                fG2 = fqwVar5.g() + fqwVar8.g();
                                            }
                                            linkedHashMap2.put(key, new h7w(fFloatValue2, f5, p6wVar, f6, z110, fG2, z111));
                                        }
                                        return linkedHashMap2;
                                    }
                                });
                                wceVar3.R0(objB);
                            } else {
                                objB = objO10;
                                lglVar = lglVar2;
                            }
                            w5x w5xVar = (w5x) objB;
                            boolean zH3 = wceVar3.h(w5xVar);
                            Object objO11 = wceVar3.o0();
                            if (zH3 || objO11 == pk5Var2) {
                                objO11 = new ycv((Object) r20, (Object) w5xVar, (byte) 6);
                                wceVar3.R0(objO11);
                            }
                            wceVar3.l0((Function0) objO11);
                            Object objO12 = wceVar3.o0();
                            if (objO12 == pk5Var2) {
                                objO12 = new c7w(e21Var10, lglVar, to6Var5, null);
                                wceVar3.R0(objO12);
                            }
                            c7w c7wVar = (c7w) objO12;
                            gh5Var11.invoke(s6wVar, wceVar3, 8);
                            boolean zJ3 = wceVar3.j(linkedHashMap);
                            Object objO13 = wceVar3.o0();
                            if (zJ3 || objO13 == pk5Var2) {
                                e21Var9 = r20;
                                objO13 = new lb((Object) linkedHashMap, (Object) e21Var9, (Object) fqwVar6, (Object) fqwVar8, (Object) fqwVar9, (byte) 19);
                                fqwVar = fqwVar8;
                                fqwVar2 = fqwVar9;
                                wceVar3.R0(objO13);
                            } else {
                                e21Var9 = r20;
                                fqwVar = fqwVar8;
                                fqwVar2 = fqwVar9;
                            }
                            l7l l7lVar = l7l.b;
                            o7l o7lVarS = vbh.S(l7lVar, (y3e) objO13);
                            ka3 ka3Var = jy9.c;
                            mok mokVarC = rj3.c(ka3Var, false);
                            fqw fqwVar10 = fqwVar;
                            fqw fqwVar11 = fqwVar2;
                            int iHashCode = Long.hashCode(wceVar3.T);
                            q2q q2qVarP = wceVar3.p();
                            o7l o7lVarF = e78.F(wceVar3, o7lVarS);
                            jk5.j0.getClass();
                            vuh vuhVar = ik5.b;
                            wceVar3.J0();
                            lgl lglVar3 = lglVar;
                            if (wceVar3.S) {
                                wceVar3.o(vuhVar);
                            } else {
                                wceVar3.U0();
                            }
                            wa1 wa1Var = ik5.g;
                            h7z.f(wceVar3, mokVarC, wa1Var);
                            wa1 wa1Var2 = ik5.f;
                            h7z.f(wceVar3, q2qVarP, wa1Var2);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            wa1 wa1Var3 = ik5.j;
                            h7z.b(wceVar3, numValueOf, wa1Var3);
                            qa0 qa0Var = ik5.k;
                            h7z.e(wceVar3, qa0Var);
                            wa1 wa1Var4 = ik5.d;
                            h7z.f(wceVar3, o7lVarF, wa1Var4);
                            y3eVar11.invoke(s6wVar, wceVar3, 8);
                            wceVar3.w(true);
                            egc egcVar = egc.w;
                            o7l o7lVarX = p45.X(l7lVar, c7wVar, null);
                            Object objO14 = wceVar3.o0();
                            if (objO14 == pk5Var2) {
                                fqwVar3 = fqwVar11;
                                fqwVar4 = fqwVar10;
                                objO14 = new ggm(fqwVar7, fqwVar3, fqwVar4, (byte) 27);
                                wceVar3.R0(objO14);
                            } else {
                                fqwVar3 = fqwVar11;
                                fqwVar4 = fqwVar10;
                            }
                            egcVar.z(vbh.S(o7lVarX, (y3e) objO14), fMin, (Map) w5xVar.getValue(), e21Var9, lglVar3, s6wVar, s6wVar, ufxVar7, jxsVar8, gh5Var12, wceVar3, 2386944);
                            o7l o7lVarE = phw.e(l7lVar, 1.0f);
                            Object objO15 = wceVar3.o0();
                            byte b2 = 28;
                            if (objO15 == pk5Var2) {
                                objO15 = new xun(fqwVar4, fqwVar3, b2);
                                wceVar3.R0(objO15);
                            }
                            o7l o7lVarS2 = vbh.S(o7lVarE, (y3e) objO15);
                            if (z8) {
                                owt owtVarB = pwt.b(0.0f);
                                o7lVarS2.getClass();
                                o7lVarS2 = isg.X(o7lVarS2, 8.0f, owtVarB, false, 28);
                            }
                            mx8 mx8Var6 = zfx.a;
                            o7l o7lVarN = yg8.n(o7lVarS2, py8.d.d(wceVar3), bb20.k);
                            o7lVarN.getClass();
                            Object objO16 = wceVar3.o0();
                            if (objO16 == pk5Var2) {
                                objO16 = new te4((byte) 4);
                                wceVar3.R0(objO16);
                            }
                            Function0 function16 = (Function0) objO16;
                            Object objO17 = wceVar3.o0();
                            if (objO17 == pk5Var2) {
                                objO17 = u.d(wceVar3);
                            }
                            o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarN, (lgl) objO17, null, true, null, null, function16, 24);
                            Object objO18 = wceVar3.o0();
                            if (objO18 == pk5Var2) {
                                objO18 = new xi4((byte) 2);
                                wceVar3.R0(objO18);
                            }
                            o7l o7lVarC = yhv.c(o7lVarB, false, (Function1) objO18);
                            mok mokVarC2 = rj3.c(ka3Var, false);
                            int iHashCode2 = Long.hashCode(wceVar3.T);
                            q2q q2qVarP2 = wceVar3.p();
                            o7l o7lVarF2 = e78.F(wceVar3, o7lVarC);
                            wceVar3.J0();
                            if (wceVar3.S) {
                                wceVar3.o(vuhVar);
                            } else {
                                wceVar3.U0();
                            }
                            h7z.f(wceVar3, mokVarC2, wa1Var);
                            h7z.f(wceVar3, q2qVarP2, wa1Var2);
                            u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
                            h7z.f(wceVar3, o7lVarF2, wa1Var4);
                            y3eVar12.invoke(s6wVar, wceVar3, 8);
                            wceVar3.w(true);
                            Object objO19 = wceVar3.o0();
                            if (objO19 == pk5Var2) {
                                objO19 = new x4u(fqwVar5, (byte) 9);
                                wceVar3.R0(objO19);
                            }
                            o7l o7lVarS3 = vbh.S(l7lVar, (y3e) objO19);
                            mok mokVarC3 = rj3.c(ka3Var, false);
                            int iHashCode3 = Long.hashCode(wceVar3.T);
                            q2q q2qVarP3 = wceVar3.p();
                            o7l o7lVarF3 = e78.F(wceVar3, o7lVarS3);
                            wceVar3.J0();
                            if (wceVar3.S) {
                                wceVar3.o(vuhVar);
                            } else {
                                wceVar3.U0();
                            }
                            h7z.f(wceVar3, mokVarC3, wa1Var);
                            h7z.f(wceVar3, q2qVarP3, wa1Var2);
                            u.A(iHashCode3, wceVar3, wa1Var3, wceVar3, qa0Var);
                            h7z.f(wceVar3, o7lVarF3, wa1Var4);
                            y3eVar10.invoke(s6wVar, wceVar3, 8);
                            wceVar3.w(true);
                            Map map9 = (Map) w5xVar.getValue();
                            map9.getClass();
                            s6wVar.f = map9;
                            s6wVar.h.h(fqwVar5.g());
                            s6wVar.i.h(fqwVar6.g());
                            s6wVar.j.h(fqwVar4.g() + fX0);
                            s6wVar.k.h(fqwVar4.g());
                            s6wVar.l.h(fqwVar3.g());
                            Unit unit = Unit.a;
                            Map map10 = (Map) w5xVar.getValue();
                            f7w f7wVar3 = f7wVar;
                            boolean zF = wceVar3.f(f7wVar3 == null ? -1 : f7wVar3.ordinal()) | wceVar3.j(s6wVar);
                            Object objO20 = wceVar3.o0();
                            if (zF || objO20 == pk5Var2) {
                                objO20 = new jit(f7wVar3, s6wVar, null, (byte) 21);
                                wceVar3.R0(objO20);
                            }
                            isg.m(f7wVar3, map10, (Function2) objO20, wceVar3);
                        } else {
                            wceVar3.w0();
                        }
                        return Unit.a;
                    }
                };
                wceVar = wceVar2;
                e250.c(o7lVarD4, null, false, szr.K(698433409, wceVar, y3eVar16), wceVar, 3072, 6);
                y3eVar5 = y3eVar12;
                y3eVar4 = y3eVar10;
                function5 = function12;
                y3eVar6 = y3eVar11;
                z5 = z8;
                ufxVar2 = ufxVar7;
                jxsVar2 = jxsVar8;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                y3eVar4 = y3eVar;
                y3eVar5 = y3eVar3;
                z5 = z3;
                jxsVar2 = jxsVar;
                ufxVar2 = ufxVar;
                function5 = function3;
                y3eVar6 = y3eVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: c6w
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        int iI1 = p45.i0(i3);
                        this.b.c(map, z2, gh5Var, gh5Var2, o7lVar, function5, f7wVar, function1, y3eVar4, y3eVar6, y3eVar5, z5, function2, map2, jxsVar2, ufxVar2, (rk5) obj, iI0, iI1, i4);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 48;
        if ((i3 & 3072) == 0) {
            if ((i3 & 4096) == 0) {
                zJ2 = wceVar2.h(map2);
            } else {
                zJ2 = wceVar2.j(map2);
            }
            i7 |= zJ2 ? 2048 : 1024;
        }
        i11 = i7;
        i12 = i4 & 16384;
        if (i12 != 0) {
            i13 = i11 | 24576;
        } else if ((i3 & 24576) == 0) {
            if ((i3 & 32768) == 0) {
                zJ = wceVar2.h(jxsVar);
            } else {
                zJ = wceVar2.j(jxsVar);
            }
            i13 = i11 | (zJ ? 16384 : 8192);
        } else {
            i13 = i11;
        }
        if ((i3 & 196608) != 0) {
            if ((i4 & 32768) == 0) {
                i16 = 131072;
            }
            i13 |= i16;
        }
        int i112 = i13;
        if ((i5 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (wceVar2.t0(i5 & 1, z4)) {
            wceVar2.y0();
            i14 = i2 & 1;
            pk5Var = qk5.a;
            if (i14 != 0) {
                if (i15 != 0) {
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new kqv((byte) 19);
                        wceVar2.R0(objO0);
                    }
                    function3 = (Function0) objO0;
                }
                if (i17 != 0) {
                    y3eVar7 = yqk.e;
                } else {
                    y3eVar7 = y3eVar;
                }
                if (i18 != 0) {
                    y3eVar8 = yqk.f;
                } else {
                    y3eVar8 = y3eVar2;
                }
                if (i6 != 0) {
                    y3eVar9 = yqk.g;
                } else {
                    y3eVar9 = y3eVar3;
                }
                if (i9 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i12 != 0) {
                    jxsVar3 = null;
                } else {
                    jxsVar3 = jxsVar;
                }
                if ((i4 & 32768) != 0) {
                    mx8 mx8Var6 = zfx.a;
                    boolean z110 = z6;
                    y3eVar10 = y3eVar7;
                    z7 = z110;
                    y3eVar11 = y3eVar8;
                    ufxVar3 = py8.d;
                    y3eVar12 = y3eVar9;
                    jxsVar4 = jxsVar3;
                } else {
                    boolean z111 = z6;
                    y3eVar10 = y3eVar7;
                    z7 = z111;
                    y3eVar11 = y3eVar8;
                    y3eVar12 = y3eVar9;
                    jxsVar4 = jxsVar3;
                    ufxVar3 = ufxVar;
                }
            } else {
                if (i15 != 0) {
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new kqv((byte) 19);
                        wceVar2.R0(objO0);
                    }
                    function3 = (Function0) objO0;
                }
                if (i17 != 0) {
                    y3eVar7 = yqk.e;
                } else {
                    y3eVar7 = y3eVar;
                }
                if (i18 != 0) {
                    y3eVar8 = yqk.f;
                } else {
                    y3eVar8 = y3eVar2;
                }
                if (i6 != 0) {
                    y3eVar9 = yqk.g;
                } else {
                    y3eVar9 = y3eVar3;
                }
                if (i9 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                if (i12 != 0) {
                    jxsVar3 = null;
                } else {
                    jxsVar3 = jxsVar;
                }
                if ((i4 & 32768) != 0) {
                    mx8 mx8Var7 = zfx.a;
                    boolean z112 = z6;
                    y3eVar10 = y3eVar7;
                    z7 = z112;
                    y3eVar11 = y3eVar8;
                    ufxVar3 = py8.d;
                    y3eVar12 = y3eVar9;
                    jxsVar4 = jxsVar3;
                } else {
                    boolean z113 = z6;
                    y3eVar10 = y3eVar7;
                    z7 = z113;
                    y3eVar11 = y3eVar8;
                    y3eVar12 = y3eVar9;
                    jxsVar4 = jxsVar3;
                    ufxVar3 = ufxVar;
                }
            }
            wceVar2.x();
            if (map.isEmpty()) {
                k530.l("Failed requirement.");
                return;
            }
            Map map7 = q6w.a;
            fG0 = ln1.G0(24.0f, wceVar2);
            wceVar2.F0(-1145101623);
            z8 = z7;
            fX0 = ((j39) wceVar2.n(lm5.h)).x0(((Configuration) wceVar2.n(AndroidCompositionLocals_androidKt.a)).screenHeightDp);
            wceVar2.w(false);
            wceVar2.F0(1128205774);
            it = map.entrySet().iterator();
            if (!it.hasNext()) {
                ea20.f();
                return;
            }
            next = it.next();
            if (it.hasNext()) {
                fA = ((p6w) ((Map.Entry) next).getValue()).a(fX0, wceVar2);
                while (true) {
                    next2 = it.next();
                    fA2 = ((p6w) ((Map.Entry) next2).getValue()).a(fX0, wceVar2);
                    if (Float.compare(fA, fA2) < 0) {
                        fA = fA2;
                        next = next2;
                    }
                    if (!it.hasNext()) {
                        break;
                        break;
                    }
                    z9 = z2;
                    o7lVar2 = o7lVar;
                    gh5Var4 = gh5Var2;
                    function4 = function1;
                    y3eVar12 = y3eVar12;
                    gh5Var3 = gh5Var;
                }
            }
            wceVar2.w(false);
            f7wVar2 = (f7w) ((Map.Entry) next).getKey();
            fX1 = ((j39) wceVar2.n(lm5.h)).x0(50.0f);
            objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                qhv qhvVar9 = new qhv((byte) 20);
                fm9 fm9Var5 = new fm9(fX1, (byte) 2);
                j210 j210VarO4 = uq50.o0(0, 0, null, 7);
                ch8 ch8VarE5 = uq50.E();
                qhv qhvVar10 = new qhv((byte) 21);
                e21 e21Var9 = new e21(f7wVar2);
                e21Var9.a = qhvVar10;
                e21Var9.b = qhvVar9;
                e21Var9.c = fm9Var5;
                e21Var9.d = j210VarO4;
                e21Var9.e = ch8VarE5;
                wceVar2.R0(e21Var9);
                objO1 = e21Var9;
            }
            final e21 e21Var10 = (e21) objO1;
            objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = isg.y(h.b, wceVar2);
                wceVar2.R0(objO2);
            }
            final to6 to6Var5 = (to6) objO2;
            o7l o7lVarD5 = phw.d(o7lVar2, 1.0f);
            final ufx ufxVar8 = ufxVar3;
            final jxs jxsVar9 = jxsVar4;
            final gh5 gh5Var13 = gh5Var3;
            final Function0 function14 = function3;
            final Function1 function15 = function4;
            final gh5 gh5Var14 = gh5Var4;
            y3e y3eVar17 = new y3e() { // from class: b6w
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    to6 to6Var6;
                    lgl lglVar;
                    Object objB;
                    e21 e21Var11;
                    fqw fqwVar;
                    fqw fqwVar2;
                    fqw fqwVar3;
                    fqw fqwVar4;
                    ik3 ik3Var = (ik3) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ik3Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                    }
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        Object objO3 = wceVar3.o0();
                        pk5 pk5Var2 = qk5.a;
                        if (objO3 == pk5Var2) {
                            objO3 = b.a(0.0f);
                            wceVar3.R0(objO3);
                        }
                        final fqw fqwVar5 = (fqw) objO3;
                        Object objO4 = wceVar3.o0();
                        if (objO4 == pk5Var2) {
                            objO4 = b.a(0.0f);
                            wceVar3.R0(objO4);
                        }
                        fqw fqwVar6 = (fqw) objO4;
                        Object objO5 = wceVar3.o0();
                        if (objO5 == pk5Var2) {
                            objO5 = b.a(0.0f);
                            wceVar3.R0(objO5);
                        }
                        fqw fqwVar7 = (fqw) objO5;
                        Object objO6 = wceVar3.o0();
                        if (objO6 == pk5Var2) {
                            objO6 = b.a(0.0f);
                            wceVar3.R0(objO6);
                        }
                        final fqw fqwVar8 = (fqw) objO6;
                        Object objO7 = wceVar3.o0();
                        if (objO7 == pk5Var2) {
                            objO7 = b.a(0.0f);
                            wceVar3.R0(objO7);
                        }
                        fqw fqwVar9 = (fqw) objO7;
                        Object objO8 = wceVar3.o0();
                        if (objO8 == pk5Var2) {
                            objO8 = u.d(wceVar3);
                        }
                        lgl lglVar2 = (lgl) objO8;
                        qv3 qv3Var = new qv3();
                        to6 to6Var7 = to6Var5;
                        to6Var7.getClass();
                        e21 e21Var12 = e21Var10;
                        e21Var12.getClass();
                        Function0 function16 = function14;
                        function16.getClass();
                        Function1 function17 = function15;
                        function17.getClass();
                        Object objO9 = wceVar3.o0();
                        if (objO9 == pk5Var2) {
                            to6Var6 = to6Var7;
                            objO9 = new s6w(to6Var6, function16, e21Var12, qv3Var, function17);
                            wceVar3.R0(objO9);
                        } else {
                            to6Var6 = to6Var7;
                        }
                        s6w s6wVar = (s6w) objO9;
                        fqwVar9.h(((j39) wceVar3.n(lm5.h)).x0(ik3Var.b()));
                        wceVar3.F0(1179648269);
                        final Map map8 = map;
                        final LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map8.size()));
                        for (Map.Entry entry : map8.entrySet()) {
                            linkedHashMap.put(entry.getKey(), Float.valueOf(((p6w) entry.getValue()).a(fqwVar9.g(), wceVar3)));
                        }
                        wceVar3.w(false);
                        float fG = fqwVar9.g();
                        Float f2 = (Float) linkedHashMap.get(s6wVar.g().b);
                        float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
                        Float f3 = (Float) linkedHashMap.get(s6wVar.g().a);
                        float fMin = fG - Float.min(fFloatValue, f3 != null ? f3.floatValue() : 0.0f);
                        boolean zH = wceVar3.h(map8);
                        final Map map9 = map2;
                        boolean zH2 = zH | wceVar3.h(map9);
                        Object objO10 = wceVar3.o0();
                        if (zH2 || objO10 == pk5Var2) {
                            final float f4 = fG0;
                            final boolean z114 = z9;
                            lglVar = lglVar2;
                            objB = pqw.b(new Function0() { // from class: x5w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Map map10 = map8;
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(map10.size()));
                                    for (Map.Entry entry2 : map10.entrySet()) {
                                        Object key = entry2.getKey();
                                        f7w f7wVar3 = (f7w) entry2.getKey();
                                        p6w p6wVar = (p6w) entry2.getValue();
                                        boolean z115 = f7wVar3 == f7w.Expanded && Intrinsics.f(p6wVar, k6w.b);
                                        float fG2 = 0.0f;
                                        float fFloatValue2 = ((Number) linkedHashMap.getOrDefault(f7wVar3, Float.valueOf(0.0f))).floatValue();
                                        int[] iArr = h6w.a;
                                        float f5 = (iArr[f7wVar3.ordinal()] != 1 && z115) ? 0.0f : f4;
                                        float f6 = 1.0f;
                                        if (iArr[f7wVar3.ordinal()] != 1 && z115) {
                                            f6 = 0.01f;
                                        }
                                        Map map11 = map9;
                                        if (map11 != null) {
                                            Float f7 = (Float) map11.get(f7wVar3);
                                            if (f7 != null) {
                                                fG2 = f7.floatValue();
                                            }
                                        } else if (iArr[f7wVar3.ordinal()] != 1 && z115) {
                                            fG2 = fqwVar5.g() + fqwVar8.g();
                                        }
                                        linkedHashMap2.put(key, new h7w(fFloatValue2, f5, p6wVar, f6, z114, fG2, z115));
                                    }
                                    return linkedHashMap2;
                                }
                            });
                            wceVar3.R0(objB);
                        } else {
                            objB = objO10;
                            lglVar = lglVar2;
                        }
                        w5x w5xVar = (w5x) objB;
                        boolean zH3 = wceVar3.h(w5xVar);
                        Object objO11 = wceVar3.o0();
                        if (zH3 || objO11 == pk5Var2) {
                            objO11 = new ycv((Object) r20, (Object) w5xVar, (byte) 6);
                            wceVar3.R0(objO11);
                        }
                        wceVar3.l0((Function0) objO11);
                        Object objO12 = wceVar3.o0();
                        if (objO12 == pk5Var2) {
                            objO12 = new c7w(e21Var12, lglVar, to6Var6, null);
                            wceVar3.R0(objO12);
                        }
                        c7w c7wVar = (c7w) objO12;
                        gh5Var13.invoke(s6wVar, wceVar3, 8);
                        boolean zJ3 = wceVar3.j(linkedHashMap);
                        Object objO13 = wceVar3.o0();
                        if (zJ3 || objO13 == pk5Var2) {
                            e21Var11 = r20;
                            objO13 = new lb((Object) linkedHashMap, (Object) e21Var11, (Object) fqwVar6, (Object) fqwVar8, (Object) fqwVar9, (byte) 19);
                            fqwVar = fqwVar8;
                            fqwVar2 = fqwVar9;
                            wceVar3.R0(objO13);
                        } else {
                            e21Var11 = r20;
                            fqwVar = fqwVar8;
                            fqwVar2 = fqwVar9;
                        }
                        l7l l7lVar = l7l.b;
                        o7l o7lVarS = vbh.S(l7lVar, (y3e) objO13);
                        ka3 ka3Var = jy9.c;
                        mok mokVarC = rj3.c(ka3Var, false);
                        fqw fqwVar10 = fqwVar;
                        fqw fqwVar11 = fqwVar2;
                        int iHashCode = Long.hashCode(wceVar3.T);
                        q2q q2qVarP = wceVar3.p();
                        o7l o7lVarF = e78.F(wceVar3, o7lVarS);
                        jk5.j0.getClass();
                        vuh vuhVar = ik5.b;
                        wceVar3.J0();
                        lgl lglVar3 = lglVar;
                        if (wceVar3.S) {
                            wceVar3.o(vuhVar);
                        } else {
                            wceVar3.U0();
                        }
                        wa1 wa1Var = ik5.g;
                        h7z.f(wceVar3, mokVarC, wa1Var);
                        wa1 wa1Var2 = ik5.f;
                        h7z.f(wceVar3, q2qVarP, wa1Var2);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        wa1 wa1Var3 = ik5.j;
                        h7z.b(wceVar3, numValueOf, wa1Var3);
                        qa0 qa0Var = ik5.k;
                        h7z.e(wceVar3, qa0Var);
                        wa1 wa1Var4 = ik5.d;
                        h7z.f(wceVar3, o7lVarF, wa1Var4);
                        y3eVar11.invoke(s6wVar, wceVar3, 8);
                        wceVar3.w(true);
                        egc egcVar = egc.w;
                        o7l o7lVarX = p45.X(l7lVar, c7wVar, null);
                        Object objO14 = wceVar3.o0();
                        if (objO14 == pk5Var2) {
                            fqwVar3 = fqwVar11;
                            fqwVar4 = fqwVar10;
                            objO14 = new ggm(fqwVar7, fqwVar3, fqwVar4, (byte) 27);
                            wceVar3.R0(objO14);
                        } else {
                            fqwVar3 = fqwVar11;
                            fqwVar4 = fqwVar10;
                        }
                        egcVar.z(vbh.S(o7lVarX, (y3e) objO14), fMin, (Map) w5xVar.getValue(), e21Var11, lglVar3, s6wVar, s6wVar, ufxVar8, jxsVar9, gh5Var14, wceVar3, 2386944);
                        o7l o7lVarE = phw.e(l7lVar, 1.0f);
                        Object objO15 = wceVar3.o0();
                        byte b2 = 28;
                        if (objO15 == pk5Var2) {
                            objO15 = new xun(fqwVar4, fqwVar3, b2);
                            wceVar3.R0(objO15);
                        }
                        o7l o7lVarS2 = vbh.S(o7lVarE, (y3e) objO15);
                        if (z8) {
                            owt owtVarB = pwt.b(0.0f);
                            o7lVarS2.getClass();
                            o7lVarS2 = isg.X(o7lVarS2, 8.0f, owtVarB, false, 28);
                        }
                        mx8 mx8Var8 = zfx.a;
                        o7l o7lVarN = yg8.n(o7lVarS2, py8.d.d(wceVar3), bb20.k);
                        o7lVarN.getClass();
                        Object objO16 = wceVar3.o0();
                        if (objO16 == pk5Var2) {
                            objO16 = new te4((byte) 4);
                            wceVar3.R0(objO16);
                        }
                        Function0 function18 = (Function0) objO16;
                        Object objO17 = wceVar3.o0();
                        if (objO17 == pk5Var2) {
                            objO17 = u.d(wceVar3);
                        }
                        o7l o7lVarB = androidx.compose.foundation.b.b(o7lVarN, (lgl) objO17, null, true, null, null, function18, 24);
                        Object objO18 = wceVar3.o0();
                        if (objO18 == pk5Var2) {
                            objO18 = new xi4((byte) 2);
                            wceVar3.R0(objO18);
                        }
                        o7l o7lVarC = yhv.c(o7lVarB, false, (Function1) objO18);
                        mok mokVarC2 = rj3.c(ka3Var, false);
                        int iHashCode2 = Long.hashCode(wceVar3.T);
                        q2q q2qVarP2 = wceVar3.p();
                        o7l o7lVarF2 = e78.F(wceVar3, o7lVarC);
                        wceVar3.J0();
                        if (wceVar3.S) {
                            wceVar3.o(vuhVar);
                        } else {
                            wceVar3.U0();
                        }
                        h7z.f(wceVar3, mokVarC2, wa1Var);
                        h7z.f(wceVar3, q2qVarP2, wa1Var2);
                        u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
                        h7z.f(wceVar3, o7lVarF2, wa1Var4);
                        y3eVar12.invoke(s6wVar, wceVar3, 8);
                        wceVar3.w(true);
                        Object objO19 = wceVar3.o0();
                        if (objO19 == pk5Var2) {
                            objO19 = new x4u(fqwVar5, (byte) 9);
                            wceVar3.R0(objO19);
                        }
                        o7l o7lVarS3 = vbh.S(l7lVar, (y3e) objO19);
                        mok mokVarC3 = rj3.c(ka3Var, false);
                        int iHashCode3 = Long.hashCode(wceVar3.T);
                        q2q q2qVarP3 = wceVar3.p();
                        o7l o7lVarF3 = e78.F(wceVar3, o7lVarS3);
                        wceVar3.J0();
                        if (wceVar3.S) {
                            wceVar3.o(vuhVar);
                        } else {
                            wceVar3.U0();
                        }
                        h7z.f(wceVar3, mokVarC3, wa1Var);
                        h7z.f(wceVar3, q2qVarP3, wa1Var2);
                        u.A(iHashCode3, wceVar3, wa1Var3, wceVar3, qa0Var);
                        h7z.f(wceVar3, o7lVarF3, wa1Var4);
                        y3eVar10.invoke(s6wVar, wceVar3, 8);
                        wceVar3.w(true);
                        Map map10 = (Map) w5xVar.getValue();
                        map10.getClass();
                        s6wVar.f = map10;
                        s6wVar.h.h(fqwVar5.g());
                        s6wVar.i.h(fqwVar6.g());
                        s6wVar.j.h(fqwVar4.g() + fX0);
                        s6wVar.k.h(fqwVar4.g());
                        s6wVar.l.h(fqwVar3.g());
                        Unit unit = Unit.a;
                        Map map11 = (Map) w5xVar.getValue();
                        f7w f7wVar3 = f7wVar;
                        boolean zF = wceVar3.f(f7wVar3 == null ? -1 : f7wVar3.ordinal()) | wceVar3.j(s6wVar);
                        Object objO20 = wceVar3.o0();
                        if (zF || objO20 == pk5Var2) {
                            objO20 = new jit(f7wVar3, s6wVar, null, (byte) 21);
                            wceVar3.R0(objO20);
                        }
                        isg.m(f7wVar3, map11, (Function2) objO20, wceVar3);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            };
            wceVar = wceVar2;
            e250.c(o7lVarD5, null, false, szr.K(698433409, wceVar, y3eVar17), wceVar, 3072, 6);
            y3eVar5 = y3eVar12;
            y3eVar4 = y3eVar10;
            function5 = function14;
            y3eVar6 = y3eVar11;
            z5 = z8;
            ufxVar2 = ufxVar8;
            jxsVar2 = jxsVar9;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            y3eVar4 = y3eVar;
            y3eVar5 = y3eVar3;
            z5 = z3;
            jxsVar2 = jxsVar;
            ufxVar2 = ufxVar;
            function5 = function3;
            y3eVar6 = y3eVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: c6w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    int iI1 = p45.i0(i3);
                    this.b.c(map, z2, gh5Var, gh5Var2, o7lVar, function5, f7wVar, function1, y3eVar4, y3eVar6, y3eVar5, z5, function2, map2, jxsVar2, ufxVar2, (rk5) obj, iI0, iI1, i4);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.ji60
    /* JADX INFO: renamed from: d */
    public ui60 mo665d(Class cls) {
        if (!rh60.class.isAssignableFrom(cls)) {
            k530.l("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (ui60) rh60.o(cls.asSubclass(rh60.class)).v(qh60.zzc, null);
        } catch (Exception e2) {
            rbc.i("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // defpackage.ji60
    public boolean e(Class cls) {
        return rh60.class.isAssignableFrom(cls);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void g(final q9 q9Var, final q9 q9Var2, final gh5 gh5Var, final boolean z2, final p9 p9Var, final boolean z3, final float f2, final o7l o7lVar, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        wce wceVar;
        byte b2;
        boolean z4;
        Unit unit;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-180621040);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(q9Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(null) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.h(q9Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar2.j(gh5Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar2.j(null) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= wceVar2.i(z2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i4 |= wceVar2.h(p9Var) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= wceVar2.i(z3) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= wceVar2.e(f2) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= wceVar2.h(o7lVar) ? 536870912 : 268435456;
        }
        byte b3 = 0;
        if (wceVar2.t0(i4 & 1, ((306783379 & i4) == 306783378 && (i3 & 1) == 0) ? false : true)) {
            Object[] objArr = new Object[0];
            boolean z5 = (458752 & i4) == 131072;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z5 || objO0 == pk5Var) {
                objO0 = new j9(z2, b3);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar2, 0);
            String string = q9Var.a.b(wceVar2).toString();
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = u.d(wceVar2);
            }
            lgl lglVar = (lgl) objO1;
            boolean zH = wceVar2.h(uhlVar);
            Object objO2 = wceVar2.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new k9(uhlVar, (byte) 0);
                wceVar2.R0(objO2);
            }
            o7l o7lVarB = androidx.compose.foundation.b.b(o7lVar, lglVar, null, false, null, null, (Function0) objO2, 28);
            if (z3) {
                wceVar2.F0(-909899264);
                wceVar2.F0(330106257);
                mx8 mx8Var = zfx.a;
                b2 = 0;
                o7lVarB = yg8.x(o7lVarB, new n9(hz8.d.d(wceVar2), b2));
                wceVar2.w(false);
                wceVar2.w(false);
            } else {
                b2 = 0;
                wceVar2.F0(-909878525);
                wceVar2.w(false);
            }
            o7l o7lVarB2 = u2j.B(e78.w(ut3.H0(o7lVarB, 0.0f, f2, 1)), new o9(string), wceVar2, b2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, b2);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarB2);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarE);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            wceVar2.F0(285256794);
            wceVar2.w(false);
            int i5 = i4 << 3;
            h.C(q9Var, wceVar2, (i5 & 896) | (i5 & SyslogConstants.LOG_ALERT) | 3078);
            if (q9Var2 == null) {
                wceVar2.F0(285584743);
                z4 = false;
                wceVar2.w(false);
                wceVar = wceVar2;
                unit = null;
            } else {
                wceVar2.F0(285584744);
                vlf vlfVar = vlf.u;
                cpy cpyVar = q9Var2.a;
                yiy yiyVar = q9Var2.b;
                o7l o7lVarH0 = ut3.H0(l7lVar, yg8.w(wceVar2, R.dimen.space_100), 0.0f, 2);
                if (0.25f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                vlfVar.t(cpyVar, yiyVar, o7lVarH0.d(new uvh(0.25f > Float.MAX_VALUE ? Float.MAX_VALUE : 0.25f, true)), false, null, null, new uhy(6), null, null, null, 2, 1, null, 0, wceVar2, 0, 432, 26552);
                wceVar = wceVar2;
                Unit unit2 = Unit.a;
                z4 = false;
                wceVar.w(false);
                unit = Unit.a;
            }
            if (unit == null) {
                wceVar.F0(-1099148058);
                e78.d(wceVar, phw.r(l7lVar, yg8.w(wceVar, R.dimen.space_300)));
            } else {
                wceVar.F0(-1099166596);
            }
            wceVar.w(z4);
            ofj.p.o(((Boolean) r18.getValue()).booleanValue() ? bx8.A : bx8.x, null, null, m8g.Small, null, wceVar, 3120, 20);
            wceVar.w(true);
            j740.b(y05.a, ((Boolean) uhlVar.getValue()).booleanValue(), null, null, null, null, szr.K(-2025736994, wceVar, new l9(gh5Var, (byte) 0)), wceVar, 1572870, 30);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: m9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.g(q9Var, q9Var2, gh5Var, z2, p9Var, z3, f2, o7lVar, (rk5) obj, p45.i0(i2 | 1), p45.i0(i3));
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.nfy
    public String getName() {
        return "EmbraceQueuedPerformanceLogger";
    }

    public void h(MapboxMap mapboxMap, rk5 rk5Var, int i2) {
        mapboxMap.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(668614618);
        if ((i2 & 1) == 0 && wceVar.W()) {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new w41(this, mapboxMap, i2, (byte) 7);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011a  */
    /* JADX WARN: Code duplicated, block: B:104:0x012b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0137  */
    /* JADX WARN: Code duplicated, block: B:108:0x0142  */
    /* JADX WARN: Code duplicated, block: B:110:0x016a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0176  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x0101  */
    /* JADX WARN: Code duplicated, block: B:96:0x0110  */
    /* JADX WARN: Code duplicated, block: B:99:0x0118 A[ADDED_TO_REGION] */
    public void i(String str, boolean z2, o7l o7lVar, boolean z3, Function0 function0, lgl lglVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        boolean z4;
        int i6;
        int i7;
        Function0 function1;
        int i8;
        int i9;
        lgl lglVar2;
        int i10;
        boolean z5;
        boolean z6;
        Function0 function2;
        lgl lglVar3;
        f6s f6sVarE;
        o7l o7lVar3;
        boolean z7;
        Function1 function3;
        lgl lglVar4;
        byte b2;
        boolean z8;
        Object objO0;
        pk5 pk5Var;
        boolean z9;
        Object objO1;
        lgl lglVar5;
        Object objO2;
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-824919692);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.i(z2) ? 32 : 16;
        }
        int i11 = i3 & 4;
        if (i11 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    z4 = z3;
                    if (wceVar.i(z4)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & 24576) == 0) {
                        function1 = function0;
                        if (wceVar.j(function1)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 32;
                    if (i9 != 0) {
                        if ((i2 & 196608) == 0) {
                            lglVar2 = lglVar;
                            if (wceVar.h(lglVar2)) {
                                i10 = 131072;
                            } else {
                                i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i4 |= i10;
                        }
                        if ((i4 & 74899) != 74898) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (wceVar.t0(i4 & 1, z5)) {
                            if (i11 != 0) {
                                o7lVar3 = l7l.b;
                            } else {
                                o7lVar3 = o7lVar2;
                            }
                            if (i5 != 0) {
                                z7 = true;
                            } else {
                                z7 = z4;
                            }
                            function3 = null;
                            if (i7 != 0) {
                                function2 = null;
                            } else {
                                function2 = function1;
                            }
                            if (i9 != 0) {
                                lglVar4 = null;
                            } else {
                                lglVar4 = lglVar2;
                            }
                            b2 = 4;
                            if ((i4 & 14) == 4) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objO0 = wceVar.o0();
                            pk5Var = qk5.a;
                            if (z8 || objO0 == pk5Var) {
                                objO0 = new agy(str, b2);
                                wceVar.R0(objO0);
                            }
                            yhv.c(o7lVar3, false, (Function1) objO0);
                            if (function2 == null) {
                                wceVar.F0(620799718);
                            } else {
                                wceVar.F0(620799719);
                                z9 = (57344 & i4) == 16384;
                                objO1 = wceVar.o0();
                                if (z9 || objO1 == pk5Var) {
                                    objO1 = new zik(function2, (byte) 24);
                                    wceVar.R0(objO1);
                                }
                                function3 = (Function1) objO1;
                            }
                            wceVar.w(false);
                            Function1 function4 = function3;
                            ss4 ss4Var = ss4.y;
                            if (lglVar4 == null) {
                                wceVar.F0(620935623);
                                objO2 = wceVar.o0();
                                if (objO2 == pk5Var) {
                                    objO2 = u.d(wceVar);
                                }
                                wceVar.w(false);
                                lglVar5 = (lgl) objO2;
                            } else {
                                wceVar.F0(1821144848);
                                wceVar.w(false);
                                lglVar5 = lglVar4;
                            }
                            u84.d(z2, function4, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                            lglVar3 = lglVar4;
                            z6 = z7;
                            o7lVar2 = o7lVar3;
                        } else {
                            wceVar.w0();
                            z6 = z4;
                            function2 = function1;
                            lglVar3 = lglVar2;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
                        }
                    }
                    i4 |= 196608;
                    lglVar2 = lglVar;
                    if ((i4 & 74899) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar.t0(i4 & 1, z5)) {
                        if (i11 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        if (i5 != 0) {
                            z7 = true;
                        } else {
                            z7 = z4;
                        }
                        function3 = null;
                        if (i7 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i9 != 0) {
                            lglVar4 = null;
                        } else {
                            lglVar4 = lglVar2;
                        }
                        b2 = 4;
                        if ((i4 & 14) == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO0 = wceVar.o0();
                        pk5Var = qk5.a;
                        if (z8) {
                            objO0 = new agy(str, b2);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = new agy(str, b2);
                            wceVar.R0(objO0);
                        }
                        yhv.c(o7lVar3, false, (Function1) objO0);
                        if (function2 == null) {
                            wceVar.F0(620799718);
                        } else {
                            wceVar.F0(620799719);
                            if ((57344 & i4) == 16384) {
                            }
                            objO1 = wceVar.o0();
                            if (z9) {
                                objO1 = new zik(function2, (byte) 24);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new zik(function2, (byte) 24);
                                wceVar.R0(objO1);
                            }
                            function3 = (Function1) objO1;
                        }
                        wceVar.w(false);
                        Function1 function5 = function3;
                        ss4 ss4Var2 = ss4.y;
                        if (lglVar4 == null) {
                            wceVar.F0(620935623);
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = u.d(wceVar);
                            }
                            wceVar.w(false);
                            lglVar5 = (lgl) objO2;
                        } else {
                            wceVar.F0(1821144848);
                            wceVar.w(false);
                            lglVar5 = lglVar4;
                        }
                        u84.d(z2, function5, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var2, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                        lglVar3 = lglVar4;
                        z6 = z7;
                        o7lVar2 = o7lVar3;
                    } else {
                        wceVar.w0();
                        z6 = z4;
                        function2 = function1;
                        lglVar3 = lglVar2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
                    }
                }
                i4 |= 24576;
                function1 = function0;
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((i2 & 196608) == 0) {
                        lglVar2 = lglVar;
                        if (wceVar.h(lglVar2)) {
                            i10 = 131072;
                        } else {
                            i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i10;
                    }
                    if ((i4 & 74899) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar.t0(i4 & 1, z5)) {
                        if (i11 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        if (i5 != 0) {
                            z7 = true;
                        } else {
                            z7 = z4;
                        }
                        function3 = null;
                        if (i7 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i9 != 0) {
                            lglVar4 = null;
                        } else {
                            lglVar4 = lglVar2;
                        }
                        b2 = 4;
                        if ((i4 & 14) == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO0 = wceVar.o0();
                        pk5Var = qk5.a;
                        if (z8) {
                            objO0 = new agy(str, b2);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = new agy(str, b2);
                            wceVar.R0(objO0);
                        }
                        yhv.c(o7lVar3, false, (Function1) objO0);
                        if (function2 == null) {
                            wceVar.F0(620799718);
                        } else {
                            wceVar.F0(620799719);
                            if ((57344 & i4) == 16384) {
                            }
                            objO1 = wceVar.o0();
                            if (z9) {
                                objO1 = new zik(function2, (byte) 24);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new zik(function2, (byte) 24);
                                wceVar.R0(objO1);
                            }
                            function3 = (Function1) objO1;
                        }
                        wceVar.w(false);
                        Function1 function6 = function3;
                        ss4 ss4Var3 = ss4.y;
                        if (lglVar4 == null) {
                            wceVar.F0(620935623);
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = u.d(wceVar);
                            }
                            wceVar.w(false);
                            lglVar5 = (lgl) objO2;
                        } else {
                            wceVar.F0(1821144848);
                            wceVar.w(false);
                            lglVar5 = lglVar4;
                        }
                        u84.d(z2, function6, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var3, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                        lglVar3 = lglVar4;
                        z6 = z7;
                        o7lVar2 = o7lVar3;
                    } else {
                        wceVar.w0();
                        z6 = z4;
                        function2 = function1;
                        lglVar3 = lglVar2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
                    }
                }
                i4 |= 196608;
                lglVar2 = lglVar;
                if ((i4 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i4 & 1, z5)) {
                    if (i11 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i5 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    function3 = null;
                    if (i7 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i9 != 0) {
                        lglVar4 = null;
                    } else {
                        lglVar4 = lglVar2;
                    }
                    b2 = 4;
                    if ((i4 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (z8) {
                        objO0 = new agy(str, b2);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new agy(str, b2);
                        wceVar.R0(objO0);
                    }
                    yhv.c(o7lVar3, false, (Function1) objO0);
                    if (function2 == null) {
                        wceVar.F0(620799718);
                    } else {
                        wceVar.F0(620799719);
                        if ((57344 & i4) == 16384) {
                        }
                        objO1 = wceVar.o0();
                        if (z9) {
                            objO1 = new zik(function2, (byte) 24);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new zik(function2, (byte) 24);
                            wceVar.R0(objO1);
                        }
                        function3 = (Function1) objO1;
                    }
                    wceVar.w(false);
                    Function1 function7 = function3;
                    ss4 ss4Var4 = ss4.y;
                    if (lglVar4 == null) {
                        wceVar.F0(620935623);
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = u.d(wceVar);
                        }
                        wceVar.w(false);
                        lglVar5 = (lgl) objO2;
                    } else {
                        wceVar.F0(1821144848);
                        wceVar.w(false);
                        lglVar5 = lglVar4;
                    }
                    u84.d(z2, function7, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var4, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                    lglVar3 = lglVar4;
                    z6 = z7;
                    o7lVar2 = o7lVar3;
                } else {
                    wceVar.w0();
                    z6 = z4;
                    function2 = function1;
                    lglVar3 = lglVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
                }
            }
            i4 |= 3072;
            z4 = z3;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    function1 = function0;
                    if (wceVar.j(function1)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((i2 & 196608) == 0) {
                        lglVar2 = lglVar;
                        if (wceVar.h(lglVar2)) {
                            i10 = 131072;
                        } else {
                            i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i10;
                    }
                    if ((i4 & 74899) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar.t0(i4 & 1, z5)) {
                        if (i11 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        if (i5 != 0) {
                            z7 = true;
                        } else {
                            z7 = z4;
                        }
                        function3 = null;
                        if (i7 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i9 != 0) {
                            lglVar4 = null;
                        } else {
                            lglVar4 = lglVar2;
                        }
                        b2 = 4;
                        if ((i4 & 14) == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO0 = wceVar.o0();
                        pk5Var = qk5.a;
                        if (z8) {
                            objO0 = new agy(str, b2);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = new agy(str, b2);
                            wceVar.R0(objO0);
                        }
                        yhv.c(o7lVar3, false, (Function1) objO0);
                        if (function2 == null) {
                            wceVar.F0(620799718);
                        } else {
                            wceVar.F0(620799719);
                            if ((57344 & i4) == 16384) {
                            }
                            objO1 = wceVar.o0();
                            if (z9) {
                                objO1 = new zik(function2, (byte) 24);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new zik(function2, (byte) 24);
                                wceVar.R0(objO1);
                            }
                            function3 = (Function1) objO1;
                        }
                        wceVar.w(false);
                        Function1 function8 = function3;
                        ss4 ss4Var5 = ss4.y;
                        if (lglVar4 == null) {
                            wceVar.F0(620935623);
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = u.d(wceVar);
                            }
                            wceVar.w(false);
                            lglVar5 = (lgl) objO2;
                        } else {
                            wceVar.F0(1821144848);
                            wceVar.w(false);
                            lglVar5 = lglVar4;
                        }
                        u84.d(z2, function8, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var5, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                        lglVar3 = lglVar4;
                        z6 = z7;
                        o7lVar2 = o7lVar3;
                    } else {
                        wceVar.w0();
                        z6 = z4;
                        function2 = function1;
                        lglVar3 = lglVar2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
                    }
                }
                i4 |= 196608;
                lglVar2 = lglVar;
                if ((i4 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i4 & 1, z5)) {
                    if (i11 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i5 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    function3 = null;
                    if (i7 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i9 != 0) {
                        lglVar4 = null;
                    } else {
                        lglVar4 = lglVar2;
                    }
                    b2 = 4;
                    if ((i4 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (z8) {
                        objO0 = new agy(str, b2);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new agy(str, b2);
                        wceVar.R0(objO0);
                    }
                    yhv.c(o7lVar3, false, (Function1) objO0);
                    if (function2 == null) {
                        wceVar.F0(620799718);
                    } else {
                        wceVar.F0(620799719);
                        if ((57344 & i4) == 16384) {
                        }
                        objO1 = wceVar.o0();
                        if (z9) {
                            objO1 = new zik(function2, (byte) 24);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new zik(function2, (byte) 24);
                            wceVar.R0(objO1);
                        }
                        function3 = (Function1) objO1;
                    }
                    wceVar.w(false);
                    Function1 function9 = function3;
                    ss4 ss4Var6 = ss4.y;
                    if (lglVar4 == null) {
                        wceVar.F0(620935623);
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = u.d(wceVar);
                        }
                        wceVar.w(false);
                        lglVar5 = (lgl) objO2;
                    } else {
                        wceVar.F0(1821144848);
                        wceVar.w(false);
                        lglVar5 = lglVar4;
                    }
                    u84.d(z2, function9, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var6, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                    lglVar3 = lglVar4;
                    z6 = z7;
                    o7lVar2 = o7lVar3;
                } else {
                    wceVar.w0();
                    z6 = z4;
                    function2 = function1;
                    lglVar3 = lglVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
                }
            }
            i4 |= 24576;
            function1 = function0;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((i2 & 196608) == 0) {
                    lglVar2 = lglVar;
                    if (wceVar.h(lglVar2)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i10;
                }
                if ((i4 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i4 & 1, z5)) {
                    if (i11 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i5 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    function3 = null;
                    if (i7 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i9 != 0) {
                        lglVar4 = null;
                    } else {
                        lglVar4 = lglVar2;
                    }
                    b2 = 4;
                    if ((i4 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (z8) {
                        objO0 = new agy(str, b2);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new agy(str, b2);
                        wceVar.R0(objO0);
                    }
                    yhv.c(o7lVar3, false, (Function1) objO0);
                    if (function2 == null) {
                        wceVar.F0(620799718);
                    } else {
                        wceVar.F0(620799719);
                        if ((57344 & i4) == 16384) {
                        }
                        objO1 = wceVar.o0();
                        if (z9) {
                            objO1 = new zik(function2, (byte) 24);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new zik(function2, (byte) 24);
                            wceVar.R0(objO1);
                        }
                        function3 = (Function1) objO1;
                    }
                    wceVar.w(false);
                    Function1 function10 = function3;
                    ss4 ss4Var7 = ss4.y;
                    if (lglVar4 == null) {
                        wceVar.F0(620935623);
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = u.d(wceVar);
                        }
                        wceVar.w(false);
                        lglVar5 = (lgl) objO2;
                    } else {
                        wceVar.F0(1821144848);
                        wceVar.w(false);
                        lglVar5 = lglVar4;
                    }
                    u84.d(z2, function10, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var7, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                    lglVar3 = lglVar4;
                    z6 = z7;
                    o7lVar2 = o7lVar3;
                } else {
                    wceVar.w0();
                    z6 = z4;
                    function2 = function1;
                    lglVar3 = lglVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
                }
            }
            i4 |= 196608;
            lglVar2 = lglVar;
            if ((i4 & 74899) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i4 & 1, z5)) {
                if (i11 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i5 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                function3 = null;
                if (i7 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (i9 != 0) {
                    lglVar4 = null;
                } else {
                    lglVar4 = lglVar2;
                }
                b2 = 4;
                if ((i4 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (z8) {
                    objO0 = new agy(str, b2);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new agy(str, b2);
                    wceVar.R0(objO0);
                }
                yhv.c(o7lVar3, false, (Function1) objO0);
                if (function2 == null) {
                    wceVar.F0(620799718);
                } else {
                    wceVar.F0(620799719);
                    if ((57344 & i4) == 16384) {
                    }
                    objO1 = wceVar.o0();
                    if (z9) {
                        objO1 = new zik(function2, (byte) 24);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new zik(function2, (byte) 24);
                        wceVar.R0(objO1);
                    }
                    function3 = (Function1) objO1;
                }
                wceVar.w(false);
                Function1 function11 = function3;
                ss4 ss4Var8 = ss4.y;
                if (lglVar4 == null) {
                    wceVar.F0(620935623);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = u.d(wceVar);
                    }
                    wceVar.w(false);
                    lglVar5 = (lgl) objO2;
                } else {
                    wceVar.F0(1821144848);
                    wceVar.w(false);
                    lglVar5 = lglVar4;
                }
                u84.d(z2, function11, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var8, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                lglVar3 = lglVar4;
                z6 = z7;
                o7lVar2 = o7lVar3;
            } else {
                wceVar.w0();
                z6 = z4;
                function2 = function1;
                lglVar3 = lglVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                z4 = z3;
                if (wceVar.i(z4)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    function1 = function0;
                    if (wceVar.j(function1)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    if ((i2 & 196608) == 0) {
                        lglVar2 = lglVar;
                        if (wceVar.h(lglVar2)) {
                            i10 = 131072;
                        } else {
                            i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i10;
                    }
                    if ((i4 & 74899) != 74898) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar.t0(i4 & 1, z5)) {
                        if (i11 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        if (i5 != 0) {
                            z7 = true;
                        } else {
                            z7 = z4;
                        }
                        function3 = null;
                        if (i7 != 0) {
                            function2 = null;
                        } else {
                            function2 = function1;
                        }
                        if (i9 != 0) {
                            lglVar4 = null;
                        } else {
                            lglVar4 = lglVar2;
                        }
                        b2 = 4;
                        if ((i4 & 14) == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO0 = wceVar.o0();
                        pk5Var = qk5.a;
                        if (z8) {
                            objO0 = new agy(str, b2);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = new agy(str, b2);
                            wceVar.R0(objO0);
                        }
                        yhv.c(o7lVar3, false, (Function1) objO0);
                        if (function2 == null) {
                            wceVar.F0(620799718);
                        } else {
                            wceVar.F0(620799719);
                            if ((57344 & i4) == 16384) {
                            }
                            objO1 = wceVar.o0();
                            if (z9) {
                                objO1 = new zik(function2, (byte) 24);
                                wceVar.R0(objO1);
                            } else {
                                objO1 = new zik(function2, (byte) 24);
                                wceVar.R0(objO1);
                            }
                            function3 = (Function1) objO1;
                        }
                        wceVar.w(false);
                        Function1 function12 = function3;
                        ss4 ss4Var9 = ss4.y;
                        if (lglVar4 == null) {
                            wceVar.F0(620935623);
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = u.d(wceVar);
                            }
                            wceVar.w(false);
                            lglVar5 = (lgl) objO2;
                        } else {
                            wceVar.F0(1821144848);
                            wceVar.w(false);
                            lglVar5 = lglVar4;
                        }
                        u84.d(z2, function12, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var9, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                        lglVar3 = lglVar4;
                        z6 = z7;
                        o7lVar2 = o7lVar3;
                    } else {
                        wceVar.w0();
                        z6 = z4;
                        function2 = function1;
                        lglVar3 = lglVar2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
                    }
                }
                i4 |= 196608;
                lglVar2 = lglVar;
                if ((i4 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i4 & 1, z5)) {
                    if (i11 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i5 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    function3 = null;
                    if (i7 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i9 != 0) {
                        lglVar4 = null;
                    } else {
                        lglVar4 = lglVar2;
                    }
                    b2 = 4;
                    if ((i4 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (z8) {
                        objO0 = new agy(str, b2);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new agy(str, b2);
                        wceVar.R0(objO0);
                    }
                    yhv.c(o7lVar3, false, (Function1) objO0);
                    if (function2 == null) {
                        wceVar.F0(620799718);
                    } else {
                        wceVar.F0(620799719);
                        if ((57344 & i4) == 16384) {
                        }
                        objO1 = wceVar.o0();
                        if (z9) {
                            objO1 = new zik(function2, (byte) 24);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new zik(function2, (byte) 24);
                            wceVar.R0(objO1);
                        }
                        function3 = (Function1) objO1;
                    }
                    wceVar.w(false);
                    Function1 function13 = function3;
                    ss4 ss4Var10 = ss4.y;
                    if (lglVar4 == null) {
                        wceVar.F0(620935623);
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = u.d(wceVar);
                        }
                        wceVar.w(false);
                        lglVar5 = (lgl) objO2;
                    } else {
                        wceVar.F0(1821144848);
                        wceVar.w(false);
                        lglVar5 = lglVar4;
                    }
                    u84.d(z2, function13, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var10, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                    lglVar3 = lglVar4;
                    z6 = z7;
                    o7lVar2 = o7lVar3;
                } else {
                    wceVar.w0();
                    z6 = z4;
                    function2 = function1;
                    lglVar3 = lglVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
                }
            }
            i4 |= 24576;
            function1 = function0;
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((i2 & 196608) == 0) {
                    lglVar2 = lglVar;
                    if (wceVar.h(lglVar2)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i10;
                }
                if ((i4 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i4 & 1, z5)) {
                    if (i11 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i5 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    function3 = null;
                    if (i7 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i9 != 0) {
                        lglVar4 = null;
                    } else {
                        lglVar4 = lglVar2;
                    }
                    b2 = 4;
                    if ((i4 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (z8) {
                        objO0 = new agy(str, b2);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new agy(str, b2);
                        wceVar.R0(objO0);
                    }
                    yhv.c(o7lVar3, false, (Function1) objO0);
                    if (function2 == null) {
                        wceVar.F0(620799718);
                    } else {
                        wceVar.F0(620799719);
                        if ((57344 & i4) == 16384) {
                        }
                        objO1 = wceVar.o0();
                        if (z9) {
                            objO1 = new zik(function2, (byte) 24);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new zik(function2, (byte) 24);
                            wceVar.R0(objO1);
                        }
                        function3 = (Function1) objO1;
                    }
                    wceVar.w(false);
                    Function1 function14 = function3;
                    ss4 ss4Var11 = ss4.y;
                    if (lglVar4 == null) {
                        wceVar.F0(620935623);
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = u.d(wceVar);
                        }
                        wceVar.w(false);
                        lglVar5 = (lgl) objO2;
                    } else {
                        wceVar.F0(1821144848);
                        wceVar.w(false);
                        lglVar5 = lglVar4;
                    }
                    u84.d(z2, function14, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var11, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                    lglVar3 = lglVar4;
                    z6 = z7;
                    o7lVar2 = o7lVar3;
                } else {
                    wceVar.w0();
                    z6 = z4;
                    function2 = function1;
                    lglVar3 = lglVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
                }
            }
            i4 |= 196608;
            lglVar2 = lglVar;
            if ((i4 & 74899) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i4 & 1, z5)) {
                if (i11 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i5 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                function3 = null;
                if (i7 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (i9 != 0) {
                    lglVar4 = null;
                } else {
                    lglVar4 = lglVar2;
                }
                b2 = 4;
                if ((i4 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (z8) {
                    objO0 = new agy(str, b2);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new agy(str, b2);
                    wceVar.R0(objO0);
                }
                yhv.c(o7lVar3, false, (Function1) objO0);
                if (function2 == null) {
                    wceVar.F0(620799718);
                } else {
                    wceVar.F0(620799719);
                    if ((57344 & i4) == 16384) {
                    }
                    objO1 = wceVar.o0();
                    if (z9) {
                        objO1 = new zik(function2, (byte) 24);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new zik(function2, (byte) 24);
                        wceVar.R0(objO1);
                    }
                    function3 = (Function1) objO1;
                }
                wceVar.w(false);
                Function1 function15 = function3;
                ss4 ss4Var12 = ss4.y;
                if (lglVar4 == null) {
                    wceVar.F0(620935623);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = u.d(wceVar);
                    }
                    wceVar.w(false);
                    lglVar5 = (lgl) objO2;
                } else {
                    wceVar.F0(1821144848);
                    wceVar.w(false);
                    lglVar5 = lglVar4;
                }
                u84.d(z2, function15, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var12, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                lglVar3 = lglVar4;
                z6 = z7;
                o7lVar2 = o7lVar3;
            } else {
                wceVar.w0();
                z6 = z4;
                function2 = function1;
                lglVar3 = lglVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
            }
        }
        i4 |= 3072;
        z4 = z3;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                function1 = function0;
                if (wceVar.j(function1)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 32;
            if (i9 != 0) {
                if ((i2 & 196608) == 0) {
                    lglVar2 = lglVar;
                    if (wceVar.h(lglVar2)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i10;
                }
                if ((i4 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i4 & 1, z5)) {
                    if (i11 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i5 != 0) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    function3 = null;
                    if (i7 != 0) {
                        function2 = null;
                    } else {
                        function2 = function1;
                    }
                    if (i9 != 0) {
                        lglVar4 = null;
                    } else {
                        lglVar4 = lglVar2;
                    }
                    b2 = 4;
                    if ((i4 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (z8) {
                        objO0 = new agy(str, b2);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new agy(str, b2);
                        wceVar.R0(objO0);
                    }
                    yhv.c(o7lVar3, false, (Function1) objO0);
                    if (function2 == null) {
                        wceVar.F0(620799718);
                    } else {
                        wceVar.F0(620799719);
                        if ((57344 & i4) == 16384) {
                        }
                        objO1 = wceVar.o0();
                        if (z9) {
                            objO1 = new zik(function2, (byte) 24);
                            wceVar.R0(objO1);
                        } else {
                            objO1 = new zik(function2, (byte) 24);
                            wceVar.R0(objO1);
                        }
                        function3 = (Function1) objO1;
                    }
                    wceVar.w(false);
                    Function1 function16 = function3;
                    ss4 ss4Var13 = ss4.y;
                    if (lglVar4 == null) {
                        wceVar.F0(620935623);
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = u.d(wceVar);
                        }
                        wceVar.w(false);
                        lglVar5 = (lgl) objO2;
                    } else {
                        wceVar.F0(1821144848);
                        wceVar.w(false);
                        lglVar5 = lglVar4;
                    }
                    u84.d(z2, function16, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var13, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                    lglVar3 = lglVar4;
                    z6 = z7;
                    o7lVar2 = o7lVar3;
                } else {
                    wceVar.w0();
                    z6 = z4;
                    function2 = function1;
                    lglVar3 = lglVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
                }
            }
            i4 |= 196608;
            lglVar2 = lglVar;
            if ((i4 & 74899) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i4 & 1, z5)) {
                if (i11 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i5 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                function3 = null;
                if (i7 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (i9 != 0) {
                    lglVar4 = null;
                } else {
                    lglVar4 = lglVar2;
                }
                b2 = 4;
                if ((i4 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (z8) {
                    objO0 = new agy(str, b2);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new agy(str, b2);
                    wceVar.R0(objO0);
                }
                yhv.c(o7lVar3, false, (Function1) objO0);
                if (function2 == null) {
                    wceVar.F0(620799718);
                } else {
                    wceVar.F0(620799719);
                    if ((57344 & i4) == 16384) {
                    }
                    objO1 = wceVar.o0();
                    if (z9) {
                        objO1 = new zik(function2, (byte) 24);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new zik(function2, (byte) 24);
                        wceVar.R0(objO1);
                    }
                    function3 = (Function1) objO1;
                }
                wceVar.w(false);
                Function1 function17 = function3;
                ss4 ss4Var14 = ss4.y;
                if (lglVar4 == null) {
                    wceVar.F0(620935623);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = u.d(wceVar);
                    }
                    wceVar.w(false);
                    lglVar5 = (lgl) objO2;
                } else {
                    wceVar.F0(1821144848);
                    wceVar.w(false);
                    lglVar5 = lglVar4;
                }
                u84.d(z2, function17, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var14, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                lglVar3 = lglVar4;
                z6 = z7;
                o7lVar2 = o7lVar3;
            } else {
                wceVar.w0();
                z6 = z4;
                function2 = function1;
                lglVar3 = lglVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
            }
        }
        i4 |= 24576;
        function1 = function0;
        i9 = i3 & 32;
        if (i9 != 0) {
            if ((i2 & 196608) == 0) {
                lglVar2 = lglVar;
                if (wceVar.h(lglVar2)) {
                    i10 = 131072;
                } else {
                    i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i10;
            }
            if ((i4 & 74899) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i4 & 1, z5)) {
                if (i11 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i5 != 0) {
                    z7 = true;
                } else {
                    z7 = z4;
                }
                function3 = null;
                if (i7 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (i9 != 0) {
                    lglVar4 = null;
                } else {
                    lglVar4 = lglVar2;
                }
                b2 = 4;
                if ((i4 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (z8) {
                    objO0 = new agy(str, b2);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new agy(str, b2);
                    wceVar.R0(objO0);
                }
                yhv.c(o7lVar3, false, (Function1) objO0);
                if (function2 == null) {
                    wceVar.F0(620799718);
                } else {
                    wceVar.F0(620799719);
                    if ((57344 & i4) == 16384) {
                    }
                    objO1 = wceVar.o0();
                    if (z9) {
                        objO1 = new zik(function2, (byte) 24);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new zik(function2, (byte) 24);
                        wceVar.R0(objO1);
                    }
                    function3 = (Function1) objO1;
                }
                wceVar.w(false);
                Function1 function18 = function3;
                ss4 ss4Var15 = ss4.y;
                if (lglVar4 == null) {
                    wceVar.F0(620935623);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = u.d(wceVar);
                    }
                    wceVar.w(false);
                    lglVar5 = (lgl) objO2;
                } else {
                    wceVar.F0(1821144848);
                    wceVar.w(false);
                    lglVar5 = lglVar4;
                }
                u84.d(z2, function18, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var15, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
                lglVar3 = lglVar4;
                z6 = z7;
                o7lVar2 = o7lVar3;
            } else {
                wceVar.w0();
                z6 = z4;
                function2 = function1;
                lglVar3 = lglVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
            }
        }
        i4 |= 196608;
        lglVar2 = lglVar;
        if ((i4 & 74899) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (wceVar.t0(i4 & 1, z5)) {
            if (i11 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i5 != 0) {
                z7 = true;
            } else {
                z7 = z4;
            }
            function3 = null;
            if (i7 != 0) {
                function2 = null;
            } else {
                function2 = function1;
            }
            if (i9 != 0) {
                lglVar4 = null;
            } else {
                lglVar4 = lglVar2;
            }
            b2 = 4;
            if ((i4 & 14) == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (z8) {
                objO0 = new agy(str, b2);
                wceVar.R0(objO0);
            } else {
                objO0 = new agy(str, b2);
                wceVar.R0(objO0);
            }
            yhv.c(o7lVar3, false, (Function1) objO0);
            if (function2 == null) {
                wceVar.F0(620799718);
            } else {
                wceVar.F0(620799719);
                if ((57344 & i4) == 16384) {
                }
                objO1 = wceVar.o0();
                if (z9) {
                    objO1 = new zik(function2, (byte) 24);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new zik(function2, (byte) 24);
                    wceVar.R0(objO1);
                }
                function3 = (Function1) objO1;
            }
            wceVar.w(false);
            Function1 function19 = function3;
            ss4 ss4Var16 = ss4.y;
            if (lglVar4 == null) {
                wceVar.F0(620935623);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = u.d(wceVar);
                }
                wceVar.w(false);
                lglVar5 = (lgl) objO2;
            } else {
                wceVar.F0(1821144848);
                wceVar.w(false);
                lglVar5 = lglVar4;
            }
            u84.d(z2, function19, u2j.B(o7lVar3, new rwy(str), wceVar, (i4 >> 6) & 14), z7, lglVar5, ss4Var16, wceVar, ((i4 >> 3) & 14) | 196608 | (i4 & 7168));
            lglVar3 = lglVar4;
            z6 = z7;
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            z6 = z4;
            function2 = function1;
            lglVar3 = lglVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ku7(this, str, z2, o7lVar2, z6, function2, lglVar3, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0131  */
    /* JADX WARN: Code duplicated, block: B:104:0x013b  */
    /* JADX WARN: Code duplicated, block: B:106:0x013f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0148 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x014f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0155  */
    /* JADX WARN: Code duplicated, block: B:117:0x015d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0164  */
    /* JADX WARN: Code duplicated, block: B:123:0x0173  */
    /* JADX WARN: Code duplicated, block: B:127:0x017c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0186  */
    /* JADX WARN: Code duplicated, block: B:132:0x0190  */
    /* JADX WARN: Code duplicated, block: B:142:0x01bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:148:0x01df  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:154:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:156:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:158:0x0201  */
    /* JADX WARN: Code duplicated, block: B:161:0x0208  */
    /* JADX WARN: Code duplicated, block: B:164:0x0218  */
    /* JADX WARN: Code duplicated, block: B:166:0x021e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0229  */
    /* JADX WARN: Code duplicated, block: B:171:0x0236  */
    /* JADX WARN: Code duplicated, block: B:174:0x0244  */
    /* JADX WARN: Code duplicated, block: B:176:0x024a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0256  */
    /* JADX WARN: Code duplicated, block: B:180:0x025a  */
    /* JADX WARN: Code duplicated, block: B:181:0x025c  */
    /* JADX WARN: Code duplicated, block: B:184:0x0262  */
    /* JADX WARN: Code duplicated, block: B:186:0x0278  */
    /* JADX WARN: Code duplicated, block: B:188:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:191:0x0316  */
    /* JADX WARN: Code duplicated, block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00db  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:85:0x0106  */
    /* JADX WARN: Code duplicated, block: B:86:0x0109  */
    /* JADX WARN: Code duplicated, block: B:88:0x010e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0118  */
    /* JADX WARN: Code duplicated, block: B:92:0x011b  */
    /* JADX WARN: Code duplicated, block: B:94:0x011f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0123  */
    /* JADX WARN: Code duplicated, block: B:97:0x0128  */
    /* JADX WARN: Code duplicated, block: B:99:0x012e  */
    public void j(o7l o7lVar, final gh5 gh5Var, Map map, boolean z2, final f7w f7wVar, Function1 function1, Function2 function2, Function1 function3, ufx ufxVar, Function1 function4, Function0 function0, Map map2, ufx ufxVar2, rk5 rk5Var, final int i2, final int i3, final int i4) {
        o7l o7lVar2;
        int i5;
        gh5 gh5Var2;
        boolean z3;
        int i6;
        Function1 function5;
        int i7;
        int i8;
        int i9;
        final Function1 function6;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean zJ;
        int i16;
        int i17;
        boolean z4;
        wce wceVar;
        final Map map3;
        final ufx ufxVar3;
        final Function0 function7;
        final Map map4;
        final ufx ufxVar4;
        final boolean z5;
        final o7l o7lVar3;
        final Function1 function8;
        final Function2 function9;
        final Function1 function10;
        f6s f6sVarE;
        o7l o7lVar4;
        Map mapI;
        pk5 pk5Var;
        Function1 function11;
        Object objO0;
        Function2 function12;
        byte b2;
        Function1 function13;
        ufx ufxVar5;
        int i18;
        Object objO1;
        Function1 function14;
        Function0 function15;
        Map map5;
        ufx ufxVar6;
        boolean z6;
        Object objO2;
        Object objO3;
        Object objO4;
        int iOrdinal;
        int i19;
        int i20;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1354502594);
        int i21 = i4 & 1;
        if (i21 != 0) {
            i5 = i2 | 6;
            o7lVar2 = o7lVar;
        } else if ((i2 & 6) == 0) {
            o7lVar2 = o7lVar;
            i5 = (wceVar2.h(o7lVar2) ? 4 : 2) | i2;
        } else {
            o7lVar2 = o7lVar;
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            gh5Var2 = gh5Var;
            i5 |= wceVar2.j(gh5Var2) ? 32 : 16;
        } else {
            gh5Var2 = gh5Var;
        }
        if ((i2 & 384) == 0) {
            if ((i4 & 4) != 0) {
                i20 = 128;
            } else {
                if ((i2 & 512) == 0 ? wceVar2.h(map) : wceVar2.j(map)) {
                    i20 = 256;
                } else {
                    i20 = 128;
                }
            }
            i5 |= i20;
        }
        int i22 = i4 & 8;
        if (i22 == 0) {
            if ((i2 & 3072) == 0) {
                z3 = z2;
                i5 |= wceVar2.i(z3) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if (f7wVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = f7wVar.ordinal();
                }
                if (wceVar2.f(iOrdinal)) {
                    i19 = 16384;
                } else {
                    i19 = 8192;
                }
                i5 |= i19;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                i5 |= 196608;
                function5 = function1;
            } else {
                function5 = function1;
                if ((i2 & 196608) == 0) {
                    if (wceVar2.j(function5)) {
                        i7 = 131072;
                    } else {
                        i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i5 |= i7;
                }
            }
            i8 = i5 | 1572864;
            i9 = i4 & 128;
            if (i9 != 0) {
                if ((12582912 & i2) == 0) {
                    function6 = function3;
                    if (wceVar2.j(function6)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i8 |= i10;
                }
                if ((i2 & 100663296) == 0) {
                    i8 |= 33554432;
                }
                i11 = i8 | 805306368;
                i12 = i4 & 1024;
                if (i12 != 0) {
                    i13 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (wceVar2.j(function0)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i3 | i14;
                } else {
                    i13 = i3;
                }
                i15 = i4 & 2048;
                if (i15 != 0) {
                    i13 |= 48;
                } else if ((i3 & 48) == 0) {
                    if ((i3 & 64) == 0) {
                        zJ = wceVar2.h(map2);
                    } else {
                        zJ = wceVar2.j(map2);
                    }
                    if (zJ) {
                        i16 = 32;
                    } else {
                        i16 = 16;
                    }
                    i13 |= i16;
                }
                if ((i3 & 384) != 0) {
                    i13 |= ((i4 & 4096) == 0 || !wceVar2.h(ufxVar2)) ? 128 : 256;
                }
                if ((i3 & 3072) != 0) {
                    i13 |= wceVar2.h(this) ? 2048 : 1024;
                }
                i17 = i13;
                if ((i11 & 306783379) == 306783378 || (i17 & 1171) != 1170) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar2.t0(i11 & 1, z4)) {
                    wceVar2.y0();
                    if ((i2 & 1) != 0 || wceVar2.R()) {
                        if (i21 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if ((i4 & 4) != 0) {
                            mapI = sjk.i(q6w.a, new Pair(f7w.Hidden, m6w.b));
                            i11 &= -897;
                        } else {
                            mapI = map;
                        }
                        boolean z7 = i22 == 0 ? z3 : true;
                        pk5Var = qk5.a;
                        if (i6 != 0) {
                            objO4 = wceVar2.o0();
                            if (objO4 == pk5Var) {
                                objO4 = new qhv((byte) 22);
                                wceVar2.R0(objO4);
                            }
                            function11 = (Function1) objO4;
                        } else {
                            function11 = function5;
                        }
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new lus((byte) 28);
                            wceVar2.R0(objO0);
                        }
                        function12 = (Function2) objO0;
                        b2 = 18;
                        if (i9 != 0) {
                            objO3 = wceVar2.o0();
                            if (objO3 == pk5Var) {
                                objO3 = new qhv(b2);
                                wceVar2.R0(objO3);
                            }
                            function13 = (Function1) objO3;
                        } else {
                            function13 = function6;
                        }
                        mx8 mx8Var = zfx.a;
                        ufxVar5 = x19.d;
                        i18 = i11 & (-234881025);
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new qhv((byte) 19);
                            wceVar2.R0(objO1);
                        }
                        function14 = (Function1) objO1;
                        if (i12 != 0) {
                            objO2 = wceVar2.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new kqv(b2);
                                wceVar2.R0(objO2);
                            }
                            function15 = (Function0) objO2;
                        } else {
                            function15 = function0;
                        }
                        if (i15 != 0) {
                            map5 = null;
                        } else {
                            map5 = map2;
                        }
                        if ((i4 & 4096) != 0) {
                            i17 &= -897;
                            ufxVar6 = py8.d;
                        } else {
                            ufxVar6 = ufxVar2;
                        }
                        z6 = z7;
                    } else {
                        wceVar2.w0();
                        if ((i4 & 4) != 0) {
                            i11 &= -897;
                        }
                        i18 = i11 & (-234881025);
                        if ((i4 & 4096) != 0) {
                            i17 &= -897;
                        }
                        mapI = map;
                        function12 = function2;
                        function14 = function4;
                        function15 = function0;
                        map5 = map2;
                        ufxVar6 = ufxVar2;
                        z6 = z3;
                        o7lVar4 = o7lVar2;
                        function13 = function6;
                        function11 = function5;
                        ufxVar5 = ufxVar;
                    }
                    wceVar2.x();
                    gh5 gh5VarK = szr.K(-1269942975, wceVar2, new ggm(ufxVar5, function14, function13, (byte) 26));
                    int i23 = i18 >> 6;
                    int i24 = i18 << 6;
                    int i25 = (i23 & SyslogConstants.LOG_ALERT) | (i23 & 14) | 384 | (i24 & 7168) | ((i18 << 12) & 57344) | ((i17 << 15) & 458752) | (i24 & 3670016) | (i24 & 29360128);
                    int i26 = ((i18 >> 12) & 896) | ((i17 << 6) & 7168);
                    int i27 = i17 << 9;
                    wceVar = wceVar2;
                    c(mapI, z6, gh5VarK, gh5Var2, o7lVar4, function15, f7wVar, function11, null, null, null, false, function12, map5, null, ufxVar6, wceVar, i25, i26 | (i27 & 458752) | (i27 & 3670016), 20224);
                    ufxVar3 = ufxVar5;
                    function10 = function14;
                    map3 = mapI;
                    z5 = z6;
                    o7lVar3 = o7lVar4;
                    function7 = function15;
                    function8 = function11;
                    map4 = map5;
                    ufxVar4 = ufxVar6;
                    function6 = function13;
                    function9 = function12;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    map3 = map;
                    ufxVar3 = ufxVar;
                    function7 = function0;
                    map4 = map2;
                    ufxVar4 = ufxVar2;
                    z5 = z3;
                    o7lVar3 = o7lVar2;
                    function8 = function5;
                    function9 = function2;
                    function10 = function4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: w5w
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            int iI1 = p45.i0(i3);
                            this.b.j(o7lVar3, gh5Var, map3, z5, f7wVar, function8, function9, function6, ufxVar3, function10, function7, map4, ufxVar4, (rk5) obj, iI0, iI1, i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i8 = i5 | 14155776;
            function6 = function3;
            if ((i2 & 100663296) == 0) {
                i8 |= 33554432;
            }
            i11 = i8 | 805306368;
            i12 = i4 & 1024;
            if (i12 != 0) {
                i13 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (wceVar2.j(function0)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i3 | i14;
            } else {
                i13 = i3;
            }
            i15 = i4 & 2048;
            if (i15 != 0) {
                i13 |= 48;
            } else if ((i3 & 48) == 0) {
                if ((i3 & 64) == 0) {
                    zJ = wceVar2.h(map2);
                } else {
                    zJ = wceVar2.j(map2);
                }
                if (zJ) {
                    i16 = 32;
                } else {
                    i16 = 16;
                }
                i13 |= i16;
            }
            if ((i3 & 384) != 0) {
                i13 |= ((i4 & 4096) == 0 || !wceVar2.h(ufxVar2)) ? 128 : 256;
            }
            if ((i3 & 3072) != 0) {
                i13 |= wceVar2.h(this) ? 2048 : 1024;
            }
            i17 = i13;
            if ((i11 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (wceVar2.t0(i11 & 1, z4)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i21 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if ((i4 & 4) != 0) {
                        mapI = sjk.i(q6w.a, new Pair(f7w.Hidden, m6w.b));
                        i11 &= -897;
                    } else {
                        mapI = map;
                    }
                    if (i22 == 0) {
                    }
                    pk5Var = qk5.a;
                    if (i6 != 0) {
                        objO4 = wceVar2.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new qhv((byte) 22);
                            wceVar2.R0(objO4);
                        }
                        function11 = (Function1) objO4;
                    } else {
                        function11 = function5;
                    }
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new lus((byte) 28);
                        wceVar2.R0(objO0);
                    }
                    function12 = (Function2) objO0;
                    b2 = 18;
                    if (i9 != 0) {
                        objO3 = wceVar2.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qhv(b2);
                            wceVar2.R0(objO3);
                        }
                        function13 = (Function1) objO3;
                    } else {
                        function13 = function6;
                    }
                    mx8 mx8Var2 = zfx.a;
                    ufxVar5 = x19.d;
                    i18 = i11 & (-234881025);
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new qhv((byte) 19);
                        wceVar2.R0(objO1);
                    }
                    function14 = (Function1) objO1;
                    if (i12 != 0) {
                        objO2 = wceVar2.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new kqv(b2);
                            wceVar2.R0(objO2);
                        }
                        function15 = (Function0) objO2;
                    } else {
                        function15 = function0;
                    }
                    if (i15 != 0) {
                        map5 = null;
                    } else {
                        map5 = map2;
                    }
                    if ((i4 & 4096) != 0) {
                        i17 &= -897;
                        ufxVar6 = py8.d;
                    } else {
                        ufxVar6 = ufxVar2;
                    }
                    z6 = z7;
                } else {
                    if (i21 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if ((i4 & 4) != 0) {
                        mapI = sjk.i(q6w.a, new Pair(f7w.Hidden, m6w.b));
                        i11 &= -897;
                    } else {
                        mapI = map;
                    }
                    if (i22 == 0) {
                    }
                    pk5Var = qk5.a;
                    if (i6 != 0) {
                        objO4 = wceVar2.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new qhv((byte) 22);
                            wceVar2.R0(objO4);
                        }
                        function11 = (Function1) objO4;
                    } else {
                        function11 = function5;
                    }
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new lus((byte) 28);
                        wceVar2.R0(objO0);
                    }
                    function12 = (Function2) objO0;
                    b2 = 18;
                    if (i9 != 0) {
                        objO3 = wceVar2.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qhv(b2);
                            wceVar2.R0(objO3);
                        }
                        function13 = (Function1) objO3;
                    } else {
                        function13 = function6;
                    }
                    mx8 mx8Var3 = zfx.a;
                    ufxVar5 = x19.d;
                    i18 = i11 & (-234881025);
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new qhv((byte) 19);
                        wceVar2.R0(objO1);
                    }
                    function14 = (Function1) objO1;
                    if (i12 != 0) {
                        objO2 = wceVar2.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new kqv(b2);
                            wceVar2.R0(objO2);
                        }
                        function15 = (Function0) objO2;
                    } else {
                        function15 = function0;
                    }
                    if (i15 != 0) {
                        map5 = null;
                    } else {
                        map5 = map2;
                    }
                    if ((i4 & 4096) != 0) {
                        i17 &= -897;
                        ufxVar6 = py8.d;
                    } else {
                        ufxVar6 = ufxVar2;
                    }
                    z6 = z7;
                }
                wceVar2.x();
                gh5 gh5VarK2 = szr.K(-1269942975, wceVar2, new ggm(ufxVar5, function14, function13, (byte) 26));
                int i28 = i18 >> 6;
                int i29 = i18 << 6;
                int i210 = (i28 & SyslogConstants.LOG_ALERT) | (i28 & 14) | 384 | (i29 & 7168) | ((i18 << 12) & 57344) | ((i17 << 15) & 458752) | (i29 & 3670016) | (i29 & 29360128);
                int i211 = ((i18 >> 12) & 896) | ((i17 << 6) & 7168);
                int i212 = i17 << 9;
                wceVar = wceVar2;
                c(mapI, z6, gh5VarK2, gh5Var2, o7lVar4, function15, f7wVar, function11, null, null, null, false, function12, map5, null, ufxVar6, wceVar, i210, i211 | (i212 & 458752) | (i212 & 3670016), 20224);
                ufxVar3 = ufxVar5;
                function10 = function14;
                map3 = mapI;
                z5 = z6;
                o7lVar3 = o7lVar4;
                function7 = function15;
                function8 = function11;
                map4 = map5;
                ufxVar4 = ufxVar6;
                function6 = function13;
                function9 = function12;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                map3 = map;
                ufxVar3 = ufxVar;
                function7 = function0;
                map4 = map2;
                ufxVar4 = ufxVar2;
                z5 = z3;
                o7lVar3 = o7lVar2;
                function8 = function5;
                function9 = function2;
                function10 = function4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: w5w
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        int iI1 = p45.i0(i3);
                        this.b.j(o7lVar3, gh5Var, map3, z5, f7wVar, function8, function9, function6, ufxVar3, function10, function7, map4, ufxVar4, (rk5) obj, iI0, iI1, i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 3072;
        z3 = z2;
        if ((i2 & 24576) == 0) {
            if (f7wVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = f7wVar.ordinal();
            }
            if (wceVar2.f(iOrdinal)) {
                i19 = 16384;
            } else {
                i19 = 8192;
            }
            i5 |= i19;
        }
        i6 = i4 & 32;
        if (i6 != 0) {
            i5 |= 196608;
            function5 = function1;
        } else {
            function5 = function1;
            if ((i2 & 196608) == 0) {
                if (wceVar2.j(function5)) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i5 |= i7;
            }
        }
        i8 = i5 | 1572864;
        i9 = i4 & 128;
        if (i9 != 0) {
            if ((12582912 & i2) == 0) {
                function6 = function3;
                if (wceVar2.j(function6)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i8 |= i10;
            }
            if ((i2 & 100663296) == 0) {
                i8 |= 33554432;
            }
            i11 = i8 | 805306368;
            i12 = i4 & 1024;
            if (i12 != 0) {
                i13 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (wceVar2.j(function0)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i3 | i14;
            } else {
                i13 = i3;
            }
            i15 = i4 & 2048;
            if (i15 != 0) {
                i13 |= 48;
            } else if ((i3 & 48) == 0) {
                if ((i3 & 64) == 0) {
                    zJ = wceVar2.h(map2);
                } else {
                    zJ = wceVar2.j(map2);
                }
                if (zJ) {
                    i16 = 32;
                } else {
                    i16 = 16;
                }
                i13 |= i16;
            }
            if ((i3 & 384) != 0) {
                i13 |= ((i4 & 4096) == 0 || !wceVar2.h(ufxVar2)) ? 128 : 256;
            }
            if ((i3 & 3072) != 0) {
                i13 |= wceVar2.h(this) ? 2048 : 1024;
            }
            i17 = i13;
            if ((i11 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (wceVar2.t0(i11 & 1, z4)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i21 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if ((i4 & 4) != 0) {
                        mapI = sjk.i(q6w.a, new Pair(f7w.Hidden, m6w.b));
                        i11 &= -897;
                    } else {
                        mapI = map;
                    }
                    if (i22 == 0) {
                    }
                    pk5Var = qk5.a;
                    if (i6 != 0) {
                        objO4 = wceVar2.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new qhv((byte) 22);
                            wceVar2.R0(objO4);
                        }
                        function11 = (Function1) objO4;
                    } else {
                        function11 = function5;
                    }
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new lus((byte) 28);
                        wceVar2.R0(objO0);
                    }
                    function12 = (Function2) objO0;
                    b2 = 18;
                    if (i9 != 0) {
                        objO3 = wceVar2.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qhv(b2);
                            wceVar2.R0(objO3);
                        }
                        function13 = (Function1) objO3;
                    } else {
                        function13 = function6;
                    }
                    mx8 mx8Var4 = zfx.a;
                    ufxVar5 = x19.d;
                    i18 = i11 & (-234881025);
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new qhv((byte) 19);
                        wceVar2.R0(objO1);
                    }
                    function14 = (Function1) objO1;
                    if (i12 != 0) {
                        objO2 = wceVar2.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new kqv(b2);
                            wceVar2.R0(objO2);
                        }
                        function15 = (Function0) objO2;
                    } else {
                        function15 = function0;
                    }
                    if (i15 != 0) {
                        map5 = null;
                    } else {
                        map5 = map2;
                    }
                    if ((i4 & 4096) != 0) {
                        i17 &= -897;
                        ufxVar6 = py8.d;
                    } else {
                        ufxVar6 = ufxVar2;
                    }
                    z6 = z7;
                } else {
                    if (i21 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if ((i4 & 4) != 0) {
                        mapI = sjk.i(q6w.a, new Pair(f7w.Hidden, m6w.b));
                        i11 &= -897;
                    } else {
                        mapI = map;
                    }
                    if (i22 == 0) {
                    }
                    pk5Var = qk5.a;
                    if (i6 != 0) {
                        objO4 = wceVar2.o0();
                        if (objO4 == pk5Var) {
                            objO4 = new qhv((byte) 22);
                            wceVar2.R0(objO4);
                        }
                        function11 = (Function1) objO4;
                    } else {
                        function11 = function5;
                    }
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new lus((byte) 28);
                        wceVar2.R0(objO0);
                    }
                    function12 = (Function2) objO0;
                    b2 = 18;
                    if (i9 != 0) {
                        objO3 = wceVar2.o0();
                        if (objO3 == pk5Var) {
                            objO3 = new qhv(b2);
                            wceVar2.R0(objO3);
                        }
                        function13 = (Function1) objO3;
                    } else {
                        function13 = function6;
                    }
                    mx8 mx8Var5 = zfx.a;
                    ufxVar5 = x19.d;
                    i18 = i11 & (-234881025);
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new qhv((byte) 19);
                        wceVar2.R0(objO1);
                    }
                    function14 = (Function1) objO1;
                    if (i12 != 0) {
                        objO2 = wceVar2.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new kqv(b2);
                            wceVar2.R0(objO2);
                        }
                        function15 = (Function0) objO2;
                    } else {
                        function15 = function0;
                    }
                    if (i15 != 0) {
                        map5 = null;
                    } else {
                        map5 = map2;
                    }
                    if ((i4 & 4096) != 0) {
                        i17 &= -897;
                        ufxVar6 = py8.d;
                    } else {
                        ufxVar6 = ufxVar2;
                    }
                    z6 = z7;
                }
                wceVar2.x();
                gh5 gh5VarK3 = szr.K(-1269942975, wceVar2, new ggm(ufxVar5, function14, function13, (byte) 26));
                int i213 = i18 >> 6;
                int i214 = i18 << 6;
                int i215 = (i213 & SyslogConstants.LOG_ALERT) | (i213 & 14) | 384 | (i214 & 7168) | ((i18 << 12) & 57344) | ((i17 << 15) & 458752) | (i214 & 3670016) | (i214 & 29360128);
                int i216 = ((i18 >> 12) & 896) | ((i17 << 6) & 7168);
                int i217 = i17 << 9;
                wceVar = wceVar2;
                c(mapI, z6, gh5VarK3, gh5Var2, o7lVar4, function15, f7wVar, function11, null, null, null, false, function12, map5, null, ufxVar6, wceVar, i215, i216 | (i217 & 458752) | (i217 & 3670016), 20224);
                ufxVar3 = ufxVar5;
                function10 = function14;
                map3 = mapI;
                z5 = z6;
                o7lVar3 = o7lVar4;
                function7 = function15;
                function8 = function11;
                map4 = map5;
                ufxVar4 = ufxVar6;
                function6 = function13;
                function9 = function12;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                map3 = map;
                ufxVar3 = ufxVar;
                function7 = function0;
                map4 = map2;
                ufxVar4 = ufxVar2;
                z5 = z3;
                o7lVar3 = o7lVar2;
                function8 = function5;
                function9 = function2;
                function10 = function4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: w5w
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        int iI1 = p45.i0(i3);
                        this.b.j(o7lVar3, gh5Var, map3, z5, f7wVar, function8, function9, function6, ufxVar3, function10, function7, map4, ufxVar4, (rk5) obj, iI0, iI1, i4);
                        return Unit.a;
                    }
                };
            }
        }
        i8 = i5 | 14155776;
        function6 = function3;
        if ((i2 & 100663296) == 0) {
            i8 |= 33554432;
        }
        i11 = i8 | 805306368;
        i12 = i4 & 1024;
        if (i12 != 0) {
            i13 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            if (wceVar2.j(function0)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i13 = i3 | i14;
        } else {
            i13 = i3;
        }
        i15 = i4 & 2048;
        if (i15 != 0) {
            i13 |= 48;
        } else if ((i3 & 48) == 0) {
            if ((i3 & 64) == 0) {
                zJ = wceVar2.h(map2);
            } else {
                zJ = wceVar2.j(map2);
            }
            if (zJ) {
                i16 = 32;
            } else {
                i16 = 16;
            }
            i13 |= i16;
        }
        if ((i3 & 384) != 0) {
            i13 |= ((i4 & 4096) == 0 || !wceVar2.h(ufxVar2)) ? 128 : 256;
        }
        if ((i3 & 3072) != 0) {
            i13 |= wceVar2.h(this) ? 2048 : 1024;
        }
        i17 = i13;
        if ((i11 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (wceVar2.t0(i11 & 1, z4)) {
            wceVar2.y0();
            if ((i2 & 1) != 0) {
                if (i21 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if ((i4 & 4) != 0) {
                    mapI = sjk.i(q6w.a, new Pair(f7w.Hidden, m6w.b));
                    i11 &= -897;
                } else {
                    mapI = map;
                }
                if (i22 == 0) {
                }
                pk5Var = qk5.a;
                if (i6 != 0) {
                    objO4 = wceVar2.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new qhv((byte) 22);
                        wceVar2.R0(objO4);
                    }
                    function11 = (Function1) objO4;
                } else {
                    function11 = function5;
                }
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new lus((byte) 28);
                    wceVar2.R0(objO0);
                }
                function12 = (Function2) objO0;
                b2 = 18;
                if (i9 != 0) {
                    objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qhv(b2);
                        wceVar2.R0(objO3);
                    }
                    function13 = (Function1) objO3;
                } else {
                    function13 = function6;
                }
                mx8 mx8Var6 = zfx.a;
                ufxVar5 = x19.d;
                i18 = i11 & (-234881025);
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new qhv((byte) 19);
                    wceVar2.R0(objO1);
                }
                function14 = (Function1) objO1;
                if (i12 != 0) {
                    objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new kqv(b2);
                        wceVar2.R0(objO2);
                    }
                    function15 = (Function0) objO2;
                } else {
                    function15 = function0;
                }
                if (i15 != 0) {
                    map5 = null;
                } else {
                    map5 = map2;
                }
                if ((i4 & 4096) != 0) {
                    i17 &= -897;
                    ufxVar6 = py8.d;
                } else {
                    ufxVar6 = ufxVar2;
                }
                z6 = z7;
            } else {
                if (i21 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if ((i4 & 4) != 0) {
                    mapI = sjk.i(q6w.a, new Pair(f7w.Hidden, m6w.b));
                    i11 &= -897;
                } else {
                    mapI = map;
                }
                if (i22 == 0) {
                }
                pk5Var = qk5.a;
                if (i6 != 0) {
                    objO4 = wceVar2.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new qhv((byte) 22);
                        wceVar2.R0(objO4);
                    }
                    function11 = (Function1) objO4;
                } else {
                    function11 = function5;
                }
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new lus((byte) 28);
                    wceVar2.R0(objO0);
                }
                function12 = (Function2) objO0;
                b2 = 18;
                if (i9 != 0) {
                    objO3 = wceVar2.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new qhv(b2);
                        wceVar2.R0(objO3);
                    }
                    function13 = (Function1) objO3;
                } else {
                    function13 = function6;
                }
                mx8 mx8Var7 = zfx.a;
                ufxVar5 = x19.d;
                i18 = i11 & (-234881025);
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new qhv((byte) 19);
                    wceVar2.R0(objO1);
                }
                function14 = (Function1) objO1;
                if (i12 != 0) {
                    objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new kqv(b2);
                        wceVar2.R0(objO2);
                    }
                    function15 = (Function0) objO2;
                } else {
                    function15 = function0;
                }
                if (i15 != 0) {
                    map5 = null;
                } else {
                    map5 = map2;
                }
                if ((i4 & 4096) != 0) {
                    i17 &= -897;
                    ufxVar6 = py8.d;
                } else {
                    ufxVar6 = ufxVar2;
                }
                z6 = z7;
            }
            wceVar2.x();
            gh5 gh5VarK4 = szr.K(-1269942975, wceVar2, new ggm(ufxVar5, function14, function13, (byte) 26));
            int i218 = i18 >> 6;
            int i219 = i18 << 6;
            int i2110 = (i218 & SyslogConstants.LOG_ALERT) | (i218 & 14) | 384 | (i219 & 7168) | ((i18 << 12) & 57344) | ((i17 << 15) & 458752) | (i219 & 3670016) | (i219 & 29360128);
            int i2111 = ((i18 >> 12) & 896) | ((i17 << 6) & 7168);
            int i2112 = i17 << 9;
            wceVar = wceVar2;
            c(mapI, z6, gh5VarK4, gh5Var2, o7lVar4, function15, f7wVar, function11, null, null, null, false, function12, map5, null, ufxVar6, wceVar, i2110, i2111 | (i2112 & 458752) | (i2112 & 3670016), 20224);
            ufxVar3 = ufxVar5;
            function10 = function14;
            map3 = mapI;
            z5 = z6;
            o7lVar3 = o7lVar4;
            function7 = function15;
            function8 = function11;
            map4 = map5;
            ufxVar4 = ufxVar6;
            function6 = function13;
            function9 = function12;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            map3 = map;
            ufxVar3 = ufxVar;
            function7 = function0;
            map4 = map2;
            ufxVar4 = ufxVar2;
            z5 = z3;
            o7lVar3 = o7lVar2;
            function8 = function5;
            function9 = function2;
            function10 = function4;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: w5w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    int iI1 = p45.i0(i3);
                    this.b.j(o7lVar3, gh5Var, map3, z5, f7wVar, function8, function9, function6, ufxVar3, function10, function7, map4, ufxVar4, (rk5) obj, iI0, iI1, i4);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0128  */
    /* JADX WARN: Code duplicated, block: B:101:0x012b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0130  */
    /* JADX WARN: Code duplicated, block: B:106:0x013a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0141  */
    /* JADX WARN: Code duplicated, block: B:110:0x0145  */
    /* JADX WARN: Code duplicated, block: B:112:0x014f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0152  */
    /* JADX WARN: Code duplicated, block: B:117:0x015a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0162  */
    /* JADX WARN: Code duplicated, block: B:120:0x0165  */
    /* JADX WARN: Code duplicated, block: B:123:0x016c  */
    /* JADX WARN: Code duplicated, block: B:126:0x017b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0184  */
    /* JADX WARN: Code duplicated, block: B:133:0x018e  */
    /* JADX WARN: Code duplicated, block: B:135:0x019f  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:157:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:160:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:166:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:168:0x0200  */
    /* JADX WARN: Code duplicated, block: B:169:0x020f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0227  */
    /* JADX WARN: Code duplicated, block: B:175:0x0237  */
    /* JADX WARN: Code duplicated, block: B:178:0x026a  */
    /* JADX WARN: Code duplicated, block: B:179:0x026d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0277  */
    /* JADX WARN: Code duplicated, block: B:183:0x027a  */
    /* JADX WARN: Code duplicated, block: B:186:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:190:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:192:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:195:0x0310  */
    /* JADX WARN: Code duplicated, block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:91:0x010b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113  */
    /* JADX WARN: Code duplicated, block: B:96:0x011a  */
    /* JADX WARN: Code duplicated, block: B:98:0x011e  */
    public void k(final cpy cpyVar, final yiy yiyVar, o7l o7lVar, uhy uhyVar, ufx ufxVar, ufx ufxVar2, tbi tbiVar, Boolean bool, boolean z2, final Function0 function0, int i2, int i3, rk5 rk5Var, final int i4, final int i5, final int i6) {
        cpy cpyVar2;
        int i7;
        o7l o7lVar2;
        int i8;
        final uhy uhyVar2;
        int i9;
        final ufx ufxVar3;
        ufx ufxVar4;
        int i10;
        Boolean bool2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z3;
        final tbi tbiVar2;
        final boolean z4;
        final int i20;
        final ufx ufxVar5;
        final Boolean bool3;
        final o7l o7lVar3;
        final int i21;
        f6s f6sVarE;
        o7l o7lVar4;
        ufx ufxVar6;
        tbi tbiVar3;
        int i22;
        boolean z5;
        o7l o7lVar5;
        ufx ufxVar7;
        int i23;
        ufx ufxVar8;
        tbi tbiVar4;
        boolean z6;
        uhy uhyVar3;
        Boolean bool4;
        int i24;
        Object objO0;
        pk5 pk5Var;
        uhl uhlVarO;
        Object objO1;
        uhl uhlVar;
        ufx ufxVar9;
        eny enyVar;
        Object ndiVar;
        ufx ufxVar10;
        Object objO2;
        int i25;
        int i26;
        int i27;
        cpyVar.getClass();
        yiyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-584670115);
        if ((i4 & 6) == 0) {
            cpyVar2 = cpyVar;
            i7 = (wceVar.h(cpyVar2) ? 4 : 2) | i4;
        } else {
            cpyVar2 = cpyVar;
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= (i4 & 64) == 0 ? wceVar.h(yiyVar) : wceVar.j(yiyVar) ? 32 : 16;
        }
        int i28 = i6 & 4;
        if (i28 == 0) {
            if ((i4 & 384) == 0) {
                o7lVar2 = o7lVar;
                i7 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i8 = i6 & 8;
            if (i8 != 0) {
                if ((i4 & 3072) == 0) {
                    uhyVar2 = uhyVar;
                    if (wceVar.h(uhyVar2)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i7 |= i9;
                }
                if ((i4 & 24576) == 0) {
                    if ((i6 & 16) == 0) {
                        ufxVar3 = ufxVar;
                        int i29 = wceVar.h(ufxVar3) ? 16384 : 8192;
                        i7 |= i29;
                    } else {
                        ufxVar3 = ufxVar;
                    }
                    i7 |= i29;
                } else {
                    ufxVar3 = ufxVar;
                }
                if ((i4 & 196608) == 0) {
                    ufxVar4 = ufxVar2;
                    if ((i6 & 32) == 0 || !wceVar.h(ufxVar4)) {
                        i27 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    } else {
                        i27 = 131072;
                    }
                    i7 |= i27;
                } else {
                    ufxVar4 = ufxVar2;
                }
                if ((i4 & 1572864) == 0) {
                    i7 |= 524288;
                }
                i10 = i6 & 128;
                if (i10 != 0) {
                    i7 |= 12582912;
                    bool2 = bool;
                } else {
                    bool2 = bool;
                    if ((i4 & 12582912) == 0) {
                        if (wceVar.h(bool2)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                        i7 |= i11;
                    }
                }
                i12 = i6 & 256;
                if (i12 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    if (wceVar.i(z2)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i7 |= i13;
                }
                if ((i4 & 805306368) == 0) {
                    if (wceVar.j(function0)) {
                        i26 = 536870912;
                    } else {
                        i26 = 268435456;
                    }
                    i7 |= i26;
                }
                i14 = i6 & 1024;
                if (i14 != 0) {
                    i15 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    if (wceVar.f(i2)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i5 | i16;
                } else {
                    i15 = i5;
                }
                i17 = i6 & 2048;
                if (i17 != 0) {
                    if ((i5 & 48) == 0) {
                        if (wceVar.f(i3)) {
                            i18 = 32;
                        } else {
                            i18 = 16;
                        }
                        i15 |= i18;
                    }
                    if ((i5 & 384) != 0) {
                        if (wceVar.h(this)) {
                            i25 = 256;
                        } else {
                            i25 = 128;
                        }
                        i15 |= i25;
                    }
                    i19 = i15;
                    if ((i7 & 306783379) == 306783378 || (i19 & 147) != 146) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (wceVar.t0(i7 & 1, z3)) {
                        wceVar.y0();
                        if ((i4 & 1) != 0 || wceVar.R()) {
                            if (i28 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i8 != 0) {
                                uhyVar2 = null;
                            }
                            if ((i6 & 16) != 0) {
                                mx8 mx8Var = zfx.a;
                                ufxVar3 = l29.d;
                                i7 &= -57345;
                            }
                            if ((i6 & 32) != 0) {
                                mx8 mx8Var2 = zfx.a;
                                ufxVar6 = n29.d;
                                i7 &= -458753;
                            } else {
                                ufxVar6 = ufxVar4;
                            }
                            tbiVar3 = tbi.d;
                            i22 = i7 & (-3670017);
                            if (i10 != 0) {
                                bool2 = null;
                            }
                            if (i12 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                            if (i14 != 0) {
                                i20 = Integer.MAX_VALUE;
                            } else {
                                i20 = i2;
                            }
                            if (i17 != 0) {
                                o7lVar5 = o7lVar4;
                                ufxVar7 = ufxVar3;
                                i23 = i22;
                                ufxVar8 = ufxVar6;
                                tbiVar4 = tbiVar3;
                                z6 = z5;
                                uhyVar3 = uhyVar2;
                                bool4 = bool2;
                                i24 = 1;
                            } else {
                                o7lVar5 = o7lVar4;
                                ufxVar7 = ufxVar3;
                                i23 = i22;
                                ufxVar8 = ufxVar6;
                                tbiVar4 = tbiVar3;
                                z6 = z5;
                                uhyVar3 = uhyVar2;
                                bool4 = bool2;
                            }
                            wceVar.x();
                            objO0 = wceVar.o0();
                            pk5Var = qk5.a;
                            if (objO0 == pk5Var) {
                                objO0 = u.d(wceVar);
                            }
                            lgl lglVar = (lgl) objO0;
                            uhlVarO = e78.o(lglVar, wceVar);
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = b.d(null, vlf.t);
                                wceVar.R0(objO1);
                            }
                            uhlVar = (uhl) objO1;
                            vlf vlfVar = vlf.u;
                            o7l o7lVarB = androidx.compose.foundation.b.b(o7lVar5, lglVar, (sig) wceVar.n(tig.a), z6, null, null, function0, 24);
                            if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                                ufxVar9 = ufxVar8;
                            } else {
                                ufxVar9 = ufxVar7;
                            }
                            enyVar = (eny) uhlVar.getValue();
                            if (enyVar == null) {
                                ndiVar = odi.a;
                            } else {
                                ndiVar = new ndi(enyVar);
                            }
                            o7l o7lVarB2 = u2j.B(e78.w(e78.p(o7lVarB, new pk(ufxVar9, ndiVar, o7lVarB, (byte) 29))), new mdi(cpyVar2.toString()), wceVar, 0);
                            if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                                ufxVar10 = ufxVar8;
                            } else {
                                ufxVar10 = ufxVar7;
                            }
                            objO2 = wceVar.o0();
                            if (objO2 == pk5Var) {
                                objO2 = new edc(uhlVar, HttpConstants.CR);
                                wceVar.R0(objO2);
                            }
                            tbi tbiVar5 = tbi.d;
                            vlfVar.t(cpyVar, yiyVar, o7lVarB2, false, bool4, tbiVar4, uhyVar3, ufxVar10, null, (Function1) objO2, i24, i20, null, 0, wceVar, (i23 & 126) | ((i23 >> 9) & 57344) | ((i23 << 9) & 3670016), (i19 & SyslogConstants.LOG_ALERT) | 6 | ((i19 << 6) & 896), 25224);
                            bool3 = bool4;
                            tbiVar2 = tbiVar4;
                            uhyVar2 = uhyVar3;
                            i21 = i24;
                            ufxVar3 = ufxVar7;
                            ufxVar5 = ufxVar8;
                            o7lVar3 = o7lVar5;
                            z4 = z6;
                        } else {
                            wceVar.w0();
                            if ((i6 & 16) != 0) {
                                i7 &= -57345;
                            }
                            if ((i6 & 32) != 0) {
                                i7 &= -458753;
                            }
                            i23 = i7 & (-3670017);
                            z6 = z2;
                            i20 = i2;
                            uhyVar3 = uhyVar2;
                            ufxVar7 = ufxVar3;
                            ufxVar8 = ufxVar4;
                            bool4 = bool2;
                            o7lVar5 = o7lVar2;
                            tbiVar4 = tbiVar;
                        }
                        i24 = i3;
                        wceVar.x();
                        objO0 = wceVar.o0();
                        pk5Var = qk5.a;
                        if (objO0 == pk5Var) {
                            objO0 = u.d(wceVar);
                        }
                        lgl lglVar2 = (lgl) objO0;
                        uhlVarO = e78.o(lglVar2, wceVar);
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = b.d(null, vlf.t);
                            wceVar.R0(objO1);
                        }
                        uhlVar = (uhl) objO1;
                        vlf vlfVar2 = vlf.u;
                        o7l o7lVarB3 = androidx.compose.foundation.b.b(o7lVar5, lglVar2, (sig) wceVar.n(tig.a), z6, null, null, function0, 24);
                        if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                            ufxVar9 = ufxVar8;
                        } else {
                            ufxVar9 = ufxVar7;
                        }
                        enyVar = (eny) uhlVar.getValue();
                        if (enyVar == null) {
                            ndiVar = odi.a;
                        } else {
                            ndiVar = new ndi(enyVar);
                        }
                        o7l o7lVarB4 = u2j.B(e78.w(e78.p(o7lVarB3, new pk(ufxVar9, ndiVar, o7lVarB3, (byte) 29))), new mdi(cpyVar2.toString()), wceVar, 0);
                        if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                            ufxVar10 = ufxVar8;
                        } else {
                            ufxVar10 = ufxVar7;
                        }
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new edc(uhlVar, HttpConstants.CR);
                            wceVar.R0(objO2);
                        }
                        tbi tbiVar6 = tbi.d;
                        vlfVar2.t(cpyVar, yiyVar, o7lVarB4, false, bool4, tbiVar4, uhyVar3, ufxVar10, null, (Function1) objO2, i24, i20, null, 0, wceVar, (i23 & 126) | ((i23 >> 9) & 57344) | ((i23 << 9) & 3670016), (i19 & SyslogConstants.LOG_ALERT) | 6 | ((i19 << 6) & 896), 25224);
                        bool3 = bool4;
                        tbiVar2 = tbiVar4;
                        uhyVar2 = uhyVar3;
                        i21 = i24;
                        ufxVar3 = ufxVar7;
                        ufxVar5 = ufxVar8;
                        o7lVar3 = o7lVar5;
                        z4 = z6;
                    } else {
                        wceVar.w0();
                        tbiVar2 = tbiVar;
                        z4 = z2;
                        i20 = i2;
                        ufxVar5 = ufxVar4;
                        bool3 = bool2;
                        o7lVar3 = o7lVar2;
                        i21 = i3;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: ldi
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(i4 | 1);
                                int iI1 = p45.i0(i5);
                                this.b.k(cpyVar, yiyVar, o7lVar3, uhyVar2, ufxVar3, ufxVar5, tbiVar2, bool3, z4, function0, i20, i21, (rk5) obj, iI0, iI1, i6);
                                return Unit.a;
                            }
                        };
                    }
                }
                i15 |= 48;
                if ((i5 & 384) != 0) {
                    if (wceVar.h(this)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i15 |= i25;
                }
                i19 = i15;
                if ((i7 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (wceVar.t0(i7 & 1, z3)) {
                    wceVar.y0();
                    if ((i4 & 1) != 0) {
                        if (i28 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i8 != 0) {
                            uhyVar2 = null;
                        }
                        if ((i6 & 16) != 0) {
                            mx8 mx8Var3 = zfx.a;
                            ufxVar3 = l29.d;
                            i7 &= -57345;
                        }
                        if ((i6 & 32) != 0) {
                            mx8 mx8Var4 = zfx.a;
                            ufxVar6 = n29.d;
                            i7 &= -458753;
                        } else {
                            ufxVar6 = ufxVar4;
                        }
                        tbiVar3 = tbi.d;
                        i22 = i7 & (-3670017);
                        if (i10 != 0) {
                            bool2 = null;
                        }
                        if (i12 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i14 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i17 != 0) {
                            o7lVar5 = o7lVar4;
                            ufxVar7 = ufxVar3;
                            i23 = i22;
                            ufxVar8 = ufxVar6;
                            tbiVar4 = tbiVar3;
                            z6 = z5;
                            uhyVar3 = uhyVar2;
                            bool4 = bool2;
                            i24 = 1;
                        } else {
                            o7lVar5 = o7lVar4;
                            ufxVar7 = ufxVar3;
                            i23 = i22;
                            ufxVar8 = ufxVar6;
                            tbiVar4 = tbiVar3;
                            z6 = z5;
                            uhyVar3 = uhyVar2;
                            bool4 = bool2;
                            i24 = i3;
                        }
                    } else {
                        if (i28 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i8 != 0) {
                            uhyVar2 = null;
                        }
                        if ((i6 & 16) != 0) {
                            mx8 mx8Var5 = zfx.a;
                            ufxVar3 = l29.d;
                            i7 &= -57345;
                        }
                        if ((i6 & 32) != 0) {
                            mx8 mx8Var6 = zfx.a;
                            ufxVar6 = n29.d;
                            i7 &= -458753;
                        } else {
                            ufxVar6 = ufxVar4;
                        }
                        tbiVar3 = tbi.d;
                        i22 = i7 & (-3670017);
                        if (i10 != 0) {
                            bool2 = null;
                        }
                        if (i12 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i14 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i17 != 0) {
                            o7lVar5 = o7lVar4;
                            ufxVar7 = ufxVar3;
                            i23 = i22;
                            ufxVar8 = ufxVar6;
                            tbiVar4 = tbiVar3;
                            z6 = z5;
                            uhyVar3 = uhyVar2;
                            bool4 = bool2;
                            i24 = 1;
                        } else {
                            o7lVar5 = o7lVar4;
                            ufxVar7 = ufxVar3;
                            i23 = i22;
                            ufxVar8 = ufxVar6;
                            tbiVar4 = tbiVar3;
                            z6 = z5;
                            uhyVar3 = uhyVar2;
                            bool4 = bool2;
                            i24 = i3;
                        }
                    }
                    wceVar.x();
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = u.d(wceVar);
                    }
                    lgl lglVar3 = (lgl) objO0;
                    uhlVarO = e78.o(lglVar3, wceVar);
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = b.d(null, vlf.t);
                        wceVar.R0(objO1);
                    }
                    uhlVar = (uhl) objO1;
                    vlf vlfVar3 = vlf.u;
                    o7l o7lVarB5 = androidx.compose.foundation.b.b(o7lVar5, lglVar3, (sig) wceVar.n(tig.a), z6, null, null, function0, 24);
                    if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                        ufxVar9 = ufxVar8;
                    } else {
                        ufxVar9 = ufxVar7;
                    }
                    enyVar = (eny) uhlVar.getValue();
                    if (enyVar == null) {
                        ndiVar = odi.a;
                    } else {
                        ndiVar = new ndi(enyVar);
                    }
                    o7l o7lVarB6 = u2j.B(e78.w(e78.p(o7lVarB5, new pk(ufxVar9, ndiVar, o7lVarB5, (byte) 29))), new mdi(cpyVar2.toString()), wceVar, 0);
                    if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                        ufxVar10 = ufxVar8;
                    } else {
                        ufxVar10 = ufxVar7;
                    }
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new edc(uhlVar, HttpConstants.CR);
                        wceVar.R0(objO2);
                    }
                    tbi tbiVar7 = tbi.d;
                    vlfVar3.t(cpyVar, yiyVar, o7lVarB6, false, bool4, tbiVar4, uhyVar3, ufxVar10, null, (Function1) objO2, i24, i20, null, 0, wceVar, (i23 & 126) | ((i23 >> 9) & 57344) | ((i23 << 9) & 3670016), (i19 & SyslogConstants.LOG_ALERT) | 6 | ((i19 << 6) & 896), 25224);
                    bool3 = bool4;
                    tbiVar2 = tbiVar4;
                    uhyVar2 = uhyVar3;
                    i21 = i24;
                    ufxVar3 = ufxVar7;
                    ufxVar5 = ufxVar8;
                    o7lVar3 = o7lVar5;
                    z4 = z6;
                } else {
                    wceVar.w0();
                    tbiVar2 = tbiVar;
                    z4 = z2;
                    i20 = i2;
                    ufxVar5 = ufxVar4;
                    bool3 = bool2;
                    o7lVar3 = o7lVar2;
                    i21 = i3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ldi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i4 | 1);
                            int iI1 = p45.i0(i5);
                            this.b.k(cpyVar, yiyVar, o7lVar3, uhyVar2, ufxVar3, ufxVar5, tbiVar2, bool3, z4, function0, i20, i21, (rk5) obj, iI0, iI1, i6);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 3072;
            uhyVar2 = uhyVar;
            if ((i4 & 24576) == 0) {
                if ((i6 & 16) == 0) {
                    ufxVar3 = ufxVar;
                    if (wceVar.h(ufxVar3)) {
                    }
                    i7 |= i29;
                } else {
                    ufxVar3 = ufxVar;
                }
                i7 |= i29;
            } else {
                ufxVar3 = ufxVar;
            }
            if ((i4 & 196608) == 0) {
                ufxVar4 = ufxVar2;
                if ((i6 & 32) == 0) {
                    i27 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                } else {
                    i27 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i27;
            } else {
                ufxVar4 = ufxVar2;
            }
            if ((i4 & 1572864) == 0) {
                i7 |= 524288;
            }
            i10 = i6 & 128;
            if (i10 != 0) {
                i7 |= 12582912;
                bool2 = bool;
            } else {
                bool2 = bool;
                if ((i4 & 12582912) == 0) {
                    if (wceVar.h(bool2)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i7 |= i11;
                }
            }
            i12 = i6 & 256;
            if (i12 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (wceVar.i(z2)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i7 |= i13;
            }
            if ((i4 & 805306368) == 0) {
                if (wceVar.j(function0)) {
                    i26 = 536870912;
                } else {
                    i26 = 268435456;
                }
                i7 |= i26;
            }
            i14 = i6 & 1024;
            if (i14 != 0) {
                i15 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (wceVar.f(i2)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i5 | i16;
            } else {
                i15 = i5;
            }
            i17 = i6 & 2048;
            if (i17 != 0) {
                if ((i5 & 48) == 0) {
                    if (wceVar.f(i3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i15 |= i18;
                }
                if ((i5 & 384) != 0) {
                    if (wceVar.h(this)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i15 |= i25;
                }
                i19 = i15;
                if ((i7 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (wceVar.t0(i7 & 1, z3)) {
                    wceVar.y0();
                    if ((i4 & 1) != 0) {
                        if (i28 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i8 != 0) {
                            uhyVar2 = null;
                        }
                        if ((i6 & 16) != 0) {
                            mx8 mx8Var7 = zfx.a;
                            ufxVar3 = l29.d;
                            i7 &= -57345;
                        }
                        if ((i6 & 32) != 0) {
                            mx8 mx8Var8 = zfx.a;
                            ufxVar6 = n29.d;
                            i7 &= -458753;
                        } else {
                            ufxVar6 = ufxVar4;
                        }
                        tbiVar3 = tbi.d;
                        i22 = i7 & (-3670017);
                        if (i10 != 0) {
                            bool2 = null;
                        }
                        if (i12 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i14 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i17 != 0) {
                            o7lVar5 = o7lVar4;
                            ufxVar7 = ufxVar3;
                            i23 = i22;
                            ufxVar8 = ufxVar6;
                            tbiVar4 = tbiVar3;
                            z6 = z5;
                            uhyVar3 = uhyVar2;
                            bool4 = bool2;
                            i24 = 1;
                        } else {
                            o7lVar5 = o7lVar4;
                            ufxVar7 = ufxVar3;
                            i23 = i22;
                            ufxVar8 = ufxVar6;
                            tbiVar4 = tbiVar3;
                            z6 = z5;
                            uhyVar3 = uhyVar2;
                            bool4 = bool2;
                            i24 = i3;
                        }
                    } else {
                        if (i28 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i8 != 0) {
                            uhyVar2 = null;
                        }
                        if ((i6 & 16) != 0) {
                            mx8 mx8Var9 = zfx.a;
                            ufxVar3 = l29.d;
                            i7 &= -57345;
                        }
                        if ((i6 & 32) != 0) {
                            mx8 mx8Var10 = zfx.a;
                            ufxVar6 = n29.d;
                            i7 &= -458753;
                        } else {
                            ufxVar6 = ufxVar4;
                        }
                        tbiVar3 = tbi.d;
                        i22 = i7 & (-3670017);
                        if (i10 != 0) {
                            bool2 = null;
                        }
                        if (i12 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i14 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i17 != 0) {
                            o7lVar5 = o7lVar4;
                            ufxVar7 = ufxVar3;
                            i23 = i22;
                            ufxVar8 = ufxVar6;
                            tbiVar4 = tbiVar3;
                            z6 = z5;
                            uhyVar3 = uhyVar2;
                            bool4 = bool2;
                            i24 = 1;
                        } else {
                            o7lVar5 = o7lVar4;
                            ufxVar7 = ufxVar3;
                            i23 = i22;
                            ufxVar8 = ufxVar6;
                            tbiVar4 = tbiVar3;
                            z6 = z5;
                            uhyVar3 = uhyVar2;
                            bool4 = bool2;
                            i24 = i3;
                        }
                    }
                    wceVar.x();
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = u.d(wceVar);
                    }
                    lgl lglVar4 = (lgl) objO0;
                    uhlVarO = e78.o(lglVar4, wceVar);
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = b.d(null, vlf.t);
                        wceVar.R0(objO1);
                    }
                    uhlVar = (uhl) objO1;
                    vlf vlfVar4 = vlf.u;
                    o7l o7lVarB7 = androidx.compose.foundation.b.b(o7lVar5, lglVar4, (sig) wceVar.n(tig.a), z6, null, null, function0, 24);
                    if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                        ufxVar9 = ufxVar8;
                    } else {
                        ufxVar9 = ufxVar7;
                    }
                    enyVar = (eny) uhlVar.getValue();
                    if (enyVar == null) {
                        ndiVar = odi.a;
                    } else {
                        ndiVar = new ndi(enyVar);
                    }
                    o7l o7lVarB8 = u2j.B(e78.w(e78.p(o7lVarB7, new pk(ufxVar9, ndiVar, o7lVarB7, (byte) 29))), new mdi(cpyVar2.toString()), wceVar, 0);
                    if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                        ufxVar10 = ufxVar8;
                    } else {
                        ufxVar10 = ufxVar7;
                    }
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new edc(uhlVar, HttpConstants.CR);
                        wceVar.R0(objO2);
                    }
                    tbi tbiVar8 = tbi.d;
                    vlfVar4.t(cpyVar, yiyVar, o7lVarB8, false, bool4, tbiVar4, uhyVar3, ufxVar10, null, (Function1) objO2, i24, i20, null, 0, wceVar, (i23 & 126) | ((i23 >> 9) & 57344) | ((i23 << 9) & 3670016), (i19 & SyslogConstants.LOG_ALERT) | 6 | ((i19 << 6) & 896), 25224);
                    bool3 = bool4;
                    tbiVar2 = tbiVar4;
                    uhyVar2 = uhyVar3;
                    i21 = i24;
                    ufxVar3 = ufxVar7;
                    ufxVar5 = ufxVar8;
                    o7lVar3 = o7lVar5;
                    z4 = z6;
                } else {
                    wceVar.w0();
                    tbiVar2 = tbiVar;
                    z4 = z2;
                    i20 = i2;
                    ufxVar5 = ufxVar4;
                    bool3 = bool2;
                    o7lVar3 = o7lVar2;
                    i21 = i3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ldi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i4 | 1);
                            int iI1 = p45.i0(i5);
                            this.b.k(cpyVar, yiyVar, o7lVar3, uhyVar2, ufxVar3, ufxVar5, tbiVar2, bool3, z4, function0, i20, i21, (rk5) obj, iI0, iI1, i6);
                            return Unit.a;
                        }
                    };
                }
            }
            i15 |= 48;
            if ((i5 & 384) != 0) {
                if (wceVar.h(this)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i15 |= i25;
            }
            i19 = i15;
            if ((i7 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (wceVar.t0(i7 & 1, z3)) {
                wceVar.y0();
                if ((i4 & 1) != 0) {
                    if (i28 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i8 != 0) {
                        uhyVar2 = null;
                    }
                    if ((i6 & 16) != 0) {
                        mx8 mx8Var11 = zfx.a;
                        ufxVar3 = l29.d;
                        i7 &= -57345;
                    }
                    if ((i6 & 32) != 0) {
                        mx8 mx8Var12 = zfx.a;
                        ufxVar6 = n29.d;
                        i7 &= -458753;
                    } else {
                        ufxVar6 = ufxVar4;
                    }
                    tbiVar3 = tbi.d;
                    i22 = i7 & (-3670017);
                    if (i10 != 0) {
                        bool2 = null;
                    }
                    if (i12 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i14 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i17 != 0) {
                        o7lVar5 = o7lVar4;
                        ufxVar7 = ufxVar3;
                        i23 = i22;
                        ufxVar8 = ufxVar6;
                        tbiVar4 = tbiVar3;
                        z6 = z5;
                        uhyVar3 = uhyVar2;
                        bool4 = bool2;
                        i24 = 1;
                    } else {
                        o7lVar5 = o7lVar4;
                        ufxVar7 = ufxVar3;
                        i23 = i22;
                        ufxVar8 = ufxVar6;
                        tbiVar4 = tbiVar3;
                        z6 = z5;
                        uhyVar3 = uhyVar2;
                        bool4 = bool2;
                        i24 = i3;
                    }
                } else {
                    if (i28 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i8 != 0) {
                        uhyVar2 = null;
                    }
                    if ((i6 & 16) != 0) {
                        mx8 mx8Var13 = zfx.a;
                        ufxVar3 = l29.d;
                        i7 &= -57345;
                    }
                    if ((i6 & 32) != 0) {
                        mx8 mx8Var14 = zfx.a;
                        ufxVar6 = n29.d;
                        i7 &= -458753;
                    } else {
                        ufxVar6 = ufxVar4;
                    }
                    tbiVar3 = tbi.d;
                    i22 = i7 & (-3670017);
                    if (i10 != 0) {
                        bool2 = null;
                    }
                    if (i12 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i14 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i17 != 0) {
                        o7lVar5 = o7lVar4;
                        ufxVar7 = ufxVar3;
                        i23 = i22;
                        ufxVar8 = ufxVar6;
                        tbiVar4 = tbiVar3;
                        z6 = z5;
                        uhyVar3 = uhyVar2;
                        bool4 = bool2;
                        i24 = 1;
                    } else {
                        o7lVar5 = o7lVar4;
                        ufxVar7 = ufxVar3;
                        i23 = i22;
                        ufxVar8 = ufxVar6;
                        tbiVar4 = tbiVar3;
                        z6 = z5;
                        uhyVar3 = uhyVar2;
                        bool4 = bool2;
                        i24 = i3;
                    }
                }
                wceVar.x();
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = u.d(wceVar);
                }
                lgl lglVar5 = (lgl) objO0;
                uhlVarO = e78.o(lglVar5, wceVar);
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = b.d(null, vlf.t);
                    wceVar.R0(objO1);
                }
                uhlVar = (uhl) objO1;
                vlf vlfVar5 = vlf.u;
                o7l o7lVarB9 = androidx.compose.foundation.b.b(o7lVar5, lglVar5, (sig) wceVar.n(tig.a), z6, null, null, function0, 24);
                if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                    ufxVar9 = ufxVar8;
                } else {
                    ufxVar9 = ufxVar7;
                }
                enyVar = (eny) uhlVar.getValue();
                if (enyVar == null) {
                    ndiVar = odi.a;
                } else {
                    ndiVar = new ndi(enyVar);
                }
                o7l o7lVarB10 = u2j.B(e78.w(e78.p(o7lVarB9, new pk(ufxVar9, ndiVar, o7lVarB9, (byte) 29))), new mdi(cpyVar2.toString()), wceVar, 0);
                if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                    ufxVar10 = ufxVar8;
                } else {
                    ufxVar10 = ufxVar7;
                }
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new edc(uhlVar, HttpConstants.CR);
                    wceVar.R0(objO2);
                }
                tbi tbiVar9 = tbi.d;
                vlfVar5.t(cpyVar, yiyVar, o7lVarB10, false, bool4, tbiVar4, uhyVar3, ufxVar10, null, (Function1) objO2, i24, i20, null, 0, wceVar, (i23 & 126) | ((i23 >> 9) & 57344) | ((i23 << 9) & 3670016), (i19 & SyslogConstants.LOG_ALERT) | 6 | ((i19 << 6) & 896), 25224);
                bool3 = bool4;
                tbiVar2 = tbiVar4;
                uhyVar2 = uhyVar3;
                i21 = i24;
                ufxVar3 = ufxVar7;
                ufxVar5 = ufxVar8;
                o7lVar3 = o7lVar5;
                z4 = z6;
            } else {
                wceVar.w0();
                tbiVar2 = tbiVar;
                z4 = z2;
                i20 = i2;
                ufxVar5 = ufxVar4;
                bool3 = bool2;
                o7lVar3 = o7lVar2;
                i21 = i3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ldi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i4 | 1);
                        int iI1 = p45.i0(i5);
                        this.b.k(cpyVar, yiyVar, o7lVar3, uhyVar2, ufxVar3, ufxVar5, tbiVar2, bool3, z4, function0, i20, i21, (rk5) obj, iI0, iI1, i6);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 384;
        o7lVar2 = o7lVar;
        i8 = i6 & 8;
        if (i8 != 0) {
            if ((i4 & 3072) == 0) {
                uhyVar2 = uhyVar;
                if (wceVar.h(uhyVar2)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i7 |= i9;
            }
            if ((i4 & 24576) == 0) {
                if ((i6 & 16) == 0) {
                    ufxVar3 = ufxVar;
                    if (wceVar.h(ufxVar3)) {
                    }
                    i7 |= i29;
                } else {
                    ufxVar3 = ufxVar;
                }
                i7 |= i29;
            } else {
                ufxVar3 = ufxVar;
            }
            if ((i4 & 196608) == 0) {
                ufxVar4 = ufxVar2;
                if ((i6 & 32) == 0) {
                    i27 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                } else {
                    i27 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i27;
            } else {
                ufxVar4 = ufxVar2;
            }
            if ((i4 & 1572864) == 0) {
                i7 |= 524288;
            }
            i10 = i6 & 128;
            if (i10 != 0) {
                i7 |= 12582912;
                bool2 = bool;
            } else {
                bool2 = bool;
                if ((i4 & 12582912) == 0) {
                    if (wceVar.h(bool2)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i7 |= i11;
                }
            }
            i12 = i6 & 256;
            if (i12 != 0) {
                i7 |= 100663296;
            } else if ((i4 & 100663296) == 0) {
                if (wceVar.i(z2)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i7 |= i13;
            }
            if ((i4 & 805306368) == 0) {
                if (wceVar.j(function0)) {
                    i26 = 536870912;
                } else {
                    i26 = 268435456;
                }
                i7 |= i26;
            }
            i14 = i6 & 1024;
            if (i14 != 0) {
                i15 = i5 | 6;
            } else if ((i5 & 6) == 0) {
                if (wceVar.f(i2)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i5 | i16;
            } else {
                i15 = i5;
            }
            i17 = i6 & 2048;
            if (i17 != 0) {
                if ((i5 & 48) == 0) {
                    if (wceVar.f(i3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i15 |= i18;
                }
                if ((i5 & 384) != 0) {
                    if (wceVar.h(this)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i15 |= i25;
                }
                i19 = i15;
                if ((i7 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (wceVar.t0(i7 & 1, z3)) {
                    wceVar.y0();
                    if ((i4 & 1) != 0) {
                        if (i28 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i8 != 0) {
                            uhyVar2 = null;
                        }
                        if ((i6 & 16) != 0) {
                            mx8 mx8Var15 = zfx.a;
                            ufxVar3 = l29.d;
                            i7 &= -57345;
                        }
                        if ((i6 & 32) != 0) {
                            mx8 mx8Var16 = zfx.a;
                            ufxVar6 = n29.d;
                            i7 &= -458753;
                        } else {
                            ufxVar6 = ufxVar4;
                        }
                        tbiVar3 = tbi.d;
                        i22 = i7 & (-3670017);
                        if (i10 != 0) {
                            bool2 = null;
                        }
                        if (i12 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i14 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i17 != 0) {
                            o7lVar5 = o7lVar4;
                            ufxVar7 = ufxVar3;
                            i23 = i22;
                            ufxVar8 = ufxVar6;
                            tbiVar4 = tbiVar3;
                            z6 = z5;
                            uhyVar3 = uhyVar2;
                            bool4 = bool2;
                            i24 = 1;
                        } else {
                            o7lVar5 = o7lVar4;
                            ufxVar7 = ufxVar3;
                            i23 = i22;
                            ufxVar8 = ufxVar6;
                            tbiVar4 = tbiVar3;
                            z6 = z5;
                            uhyVar3 = uhyVar2;
                            bool4 = bool2;
                            i24 = i3;
                        }
                    } else {
                        if (i28 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i8 != 0) {
                            uhyVar2 = null;
                        }
                        if ((i6 & 16) != 0) {
                            mx8 mx8Var17 = zfx.a;
                            ufxVar3 = l29.d;
                            i7 &= -57345;
                        }
                        if ((i6 & 32) != 0) {
                            mx8 mx8Var18 = zfx.a;
                            ufxVar6 = n29.d;
                            i7 &= -458753;
                        } else {
                            ufxVar6 = ufxVar4;
                        }
                        tbiVar3 = tbi.d;
                        i22 = i7 & (-3670017);
                        if (i10 != 0) {
                            bool2 = null;
                        }
                        if (i12 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i14 != 0) {
                            i20 = Integer.MAX_VALUE;
                        } else {
                            i20 = i2;
                        }
                        if (i17 != 0) {
                            o7lVar5 = o7lVar4;
                            ufxVar7 = ufxVar3;
                            i23 = i22;
                            ufxVar8 = ufxVar6;
                            tbiVar4 = tbiVar3;
                            z6 = z5;
                            uhyVar3 = uhyVar2;
                            bool4 = bool2;
                            i24 = 1;
                        } else {
                            o7lVar5 = o7lVar4;
                            ufxVar7 = ufxVar3;
                            i23 = i22;
                            ufxVar8 = ufxVar6;
                            tbiVar4 = tbiVar3;
                            z6 = z5;
                            uhyVar3 = uhyVar2;
                            bool4 = bool2;
                            i24 = i3;
                        }
                    }
                    wceVar.x();
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = u.d(wceVar);
                    }
                    lgl lglVar6 = (lgl) objO0;
                    uhlVarO = e78.o(lglVar6, wceVar);
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = b.d(null, vlf.t);
                        wceVar.R0(objO1);
                    }
                    uhlVar = (uhl) objO1;
                    vlf vlfVar6 = vlf.u;
                    o7l o7lVarB11 = androidx.compose.foundation.b.b(o7lVar5, lglVar6, (sig) wceVar.n(tig.a), z6, null, null, function0, 24);
                    if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                        ufxVar9 = ufxVar8;
                    } else {
                        ufxVar9 = ufxVar7;
                    }
                    enyVar = (eny) uhlVar.getValue();
                    if (enyVar == null) {
                        ndiVar = odi.a;
                    } else {
                        ndiVar = new ndi(enyVar);
                    }
                    o7l o7lVarB12 = u2j.B(e78.w(e78.p(o7lVarB11, new pk(ufxVar9, ndiVar, o7lVarB11, (byte) 29))), new mdi(cpyVar2.toString()), wceVar, 0);
                    if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                        ufxVar10 = ufxVar8;
                    } else {
                        ufxVar10 = ufxVar7;
                    }
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new edc(uhlVar, HttpConstants.CR);
                        wceVar.R0(objO2);
                    }
                    tbi tbiVar10 = tbi.d;
                    vlfVar6.t(cpyVar, yiyVar, o7lVarB12, false, bool4, tbiVar4, uhyVar3, ufxVar10, null, (Function1) objO2, i24, i20, null, 0, wceVar, (i23 & 126) | ((i23 >> 9) & 57344) | ((i23 << 9) & 3670016), (i19 & SyslogConstants.LOG_ALERT) | 6 | ((i19 << 6) & 896), 25224);
                    bool3 = bool4;
                    tbiVar2 = tbiVar4;
                    uhyVar2 = uhyVar3;
                    i21 = i24;
                    ufxVar3 = ufxVar7;
                    ufxVar5 = ufxVar8;
                    o7lVar3 = o7lVar5;
                    z4 = z6;
                } else {
                    wceVar.w0();
                    tbiVar2 = tbiVar;
                    z4 = z2;
                    i20 = i2;
                    ufxVar5 = ufxVar4;
                    bool3 = bool2;
                    o7lVar3 = o7lVar2;
                    i21 = i3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ldi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i4 | 1);
                            int iI1 = p45.i0(i5);
                            this.b.k(cpyVar, yiyVar, o7lVar3, uhyVar2, ufxVar3, ufxVar5, tbiVar2, bool3, z4, function0, i20, i21, (rk5) obj, iI0, iI1, i6);
                            return Unit.a;
                        }
                    };
                }
            }
            i15 |= 48;
            if ((i5 & 384) != 0) {
                if (wceVar.h(this)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i15 |= i25;
            }
            i19 = i15;
            if ((i7 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (wceVar.t0(i7 & 1, z3)) {
                wceVar.y0();
                if ((i4 & 1) != 0) {
                    if (i28 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i8 != 0) {
                        uhyVar2 = null;
                    }
                    if ((i6 & 16) != 0) {
                        mx8 mx8Var19 = zfx.a;
                        ufxVar3 = l29.d;
                        i7 &= -57345;
                    }
                    if ((i6 & 32) != 0) {
                        mx8 mx8Var110 = zfx.a;
                        ufxVar6 = n29.d;
                        i7 &= -458753;
                    } else {
                        ufxVar6 = ufxVar4;
                    }
                    tbiVar3 = tbi.d;
                    i22 = i7 & (-3670017);
                    if (i10 != 0) {
                        bool2 = null;
                    }
                    if (i12 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i14 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i17 != 0) {
                        o7lVar5 = o7lVar4;
                        ufxVar7 = ufxVar3;
                        i23 = i22;
                        ufxVar8 = ufxVar6;
                        tbiVar4 = tbiVar3;
                        z6 = z5;
                        uhyVar3 = uhyVar2;
                        bool4 = bool2;
                        i24 = 1;
                    } else {
                        o7lVar5 = o7lVar4;
                        ufxVar7 = ufxVar3;
                        i23 = i22;
                        ufxVar8 = ufxVar6;
                        tbiVar4 = tbiVar3;
                        z6 = z5;
                        uhyVar3 = uhyVar2;
                        bool4 = bool2;
                        i24 = i3;
                    }
                } else {
                    if (i28 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i8 != 0) {
                        uhyVar2 = null;
                    }
                    if ((i6 & 16) != 0) {
                        mx8 mx8Var111 = zfx.a;
                        ufxVar3 = l29.d;
                        i7 &= -57345;
                    }
                    if ((i6 & 32) != 0) {
                        mx8 mx8Var112 = zfx.a;
                        ufxVar6 = n29.d;
                        i7 &= -458753;
                    } else {
                        ufxVar6 = ufxVar4;
                    }
                    tbiVar3 = tbi.d;
                    i22 = i7 & (-3670017);
                    if (i10 != 0) {
                        bool2 = null;
                    }
                    if (i12 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i14 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i17 != 0) {
                        o7lVar5 = o7lVar4;
                        ufxVar7 = ufxVar3;
                        i23 = i22;
                        ufxVar8 = ufxVar6;
                        tbiVar4 = tbiVar3;
                        z6 = z5;
                        uhyVar3 = uhyVar2;
                        bool4 = bool2;
                        i24 = 1;
                    } else {
                        o7lVar5 = o7lVar4;
                        ufxVar7 = ufxVar3;
                        i23 = i22;
                        ufxVar8 = ufxVar6;
                        tbiVar4 = tbiVar3;
                        z6 = z5;
                        uhyVar3 = uhyVar2;
                        bool4 = bool2;
                        i24 = i3;
                    }
                }
                wceVar.x();
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = u.d(wceVar);
                }
                lgl lglVar7 = (lgl) objO0;
                uhlVarO = e78.o(lglVar7, wceVar);
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = b.d(null, vlf.t);
                    wceVar.R0(objO1);
                }
                uhlVar = (uhl) objO1;
                vlf vlfVar7 = vlf.u;
                o7l o7lVarB13 = androidx.compose.foundation.b.b(o7lVar5, lglVar7, (sig) wceVar.n(tig.a), z6, null, null, function0, 24);
                if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                    ufxVar9 = ufxVar8;
                } else {
                    ufxVar9 = ufxVar7;
                }
                enyVar = (eny) uhlVar.getValue();
                if (enyVar == null) {
                    ndiVar = odi.a;
                } else {
                    ndiVar = new ndi(enyVar);
                }
                o7l o7lVarB14 = u2j.B(e78.w(e78.p(o7lVarB13, new pk(ufxVar9, ndiVar, o7lVarB13, (byte) 29))), new mdi(cpyVar2.toString()), wceVar, 0);
                if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                    ufxVar10 = ufxVar8;
                } else {
                    ufxVar10 = ufxVar7;
                }
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new edc(uhlVar, HttpConstants.CR);
                    wceVar.R0(objO2);
                }
                tbi tbiVar11 = tbi.d;
                vlfVar7.t(cpyVar, yiyVar, o7lVarB14, false, bool4, tbiVar4, uhyVar3, ufxVar10, null, (Function1) objO2, i24, i20, null, 0, wceVar, (i23 & 126) | ((i23 >> 9) & 57344) | ((i23 << 9) & 3670016), (i19 & SyslogConstants.LOG_ALERT) | 6 | ((i19 << 6) & 896), 25224);
                bool3 = bool4;
                tbiVar2 = tbiVar4;
                uhyVar2 = uhyVar3;
                i21 = i24;
                ufxVar3 = ufxVar7;
                ufxVar5 = ufxVar8;
                o7lVar3 = o7lVar5;
                z4 = z6;
            } else {
                wceVar.w0();
                tbiVar2 = tbiVar;
                z4 = z2;
                i20 = i2;
                ufxVar5 = ufxVar4;
                bool3 = bool2;
                o7lVar3 = o7lVar2;
                i21 = i3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ldi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i4 | 1);
                        int iI1 = p45.i0(i5);
                        this.b.k(cpyVar, yiyVar, o7lVar3, uhyVar2, ufxVar3, ufxVar5, tbiVar2, bool3, z4, function0, i20, i21, (rk5) obj, iI0, iI1, i6);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 3072;
        uhyVar2 = uhyVar;
        if ((i4 & 24576) == 0) {
            if ((i6 & 16) == 0) {
                ufxVar3 = ufxVar;
                if (wceVar.h(ufxVar3)) {
                }
                i7 |= i29;
            } else {
                ufxVar3 = ufxVar;
            }
            i7 |= i29;
        } else {
            ufxVar3 = ufxVar;
        }
        if ((i4 & 196608) == 0) {
            ufxVar4 = ufxVar2;
            if ((i6 & 32) == 0) {
                i27 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            } else {
                i27 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i7 |= i27;
        } else {
            ufxVar4 = ufxVar2;
        }
        if ((i4 & 1572864) == 0) {
            i7 |= 524288;
        }
        i10 = i6 & 128;
        if (i10 != 0) {
            i7 |= 12582912;
            bool2 = bool;
        } else {
            bool2 = bool;
            if ((i4 & 12582912) == 0) {
                if (wceVar.h(bool2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i7 |= i11;
            }
        }
        i12 = i6 & 256;
        if (i12 != 0) {
            i7 |= 100663296;
        } else if ((i4 & 100663296) == 0) {
            if (wceVar.i(z2)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i7 |= i13;
        }
        if ((i4 & 805306368) == 0) {
            if (wceVar.j(function0)) {
                i26 = 536870912;
            } else {
                i26 = 268435456;
            }
            i7 |= i26;
        }
        i14 = i6 & 1024;
        if (i14 != 0) {
            i15 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            if (wceVar.f(i2)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i15 = i5 | i16;
        } else {
            i15 = i5;
        }
        i17 = i6 & 2048;
        if (i17 != 0) {
            if ((i5 & 48) == 0) {
                if (wceVar.f(i3)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i15 |= i18;
            }
            if ((i5 & 384) != 0) {
                if (wceVar.h(this)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i15 |= i25;
            }
            i19 = i15;
            if ((i7 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (wceVar.t0(i7 & 1, z3)) {
                wceVar.y0();
                if ((i4 & 1) != 0) {
                    if (i28 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i8 != 0) {
                        uhyVar2 = null;
                    }
                    if ((i6 & 16) != 0) {
                        mx8 mx8Var113 = zfx.a;
                        ufxVar3 = l29.d;
                        i7 &= -57345;
                    }
                    if ((i6 & 32) != 0) {
                        mx8 mx8Var114 = zfx.a;
                        ufxVar6 = n29.d;
                        i7 &= -458753;
                    } else {
                        ufxVar6 = ufxVar4;
                    }
                    tbiVar3 = tbi.d;
                    i22 = i7 & (-3670017);
                    if (i10 != 0) {
                        bool2 = null;
                    }
                    if (i12 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i14 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i17 != 0) {
                        o7lVar5 = o7lVar4;
                        ufxVar7 = ufxVar3;
                        i23 = i22;
                        ufxVar8 = ufxVar6;
                        tbiVar4 = tbiVar3;
                        z6 = z5;
                        uhyVar3 = uhyVar2;
                        bool4 = bool2;
                        i24 = 1;
                    } else {
                        o7lVar5 = o7lVar4;
                        ufxVar7 = ufxVar3;
                        i23 = i22;
                        ufxVar8 = ufxVar6;
                        tbiVar4 = tbiVar3;
                        z6 = z5;
                        uhyVar3 = uhyVar2;
                        bool4 = bool2;
                        i24 = i3;
                    }
                } else {
                    if (i28 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i8 != 0) {
                        uhyVar2 = null;
                    }
                    if ((i6 & 16) != 0) {
                        mx8 mx8Var115 = zfx.a;
                        ufxVar3 = l29.d;
                        i7 &= -57345;
                    }
                    if ((i6 & 32) != 0) {
                        mx8 mx8Var116 = zfx.a;
                        ufxVar6 = n29.d;
                        i7 &= -458753;
                    } else {
                        ufxVar6 = ufxVar4;
                    }
                    tbiVar3 = tbi.d;
                    i22 = i7 & (-3670017);
                    if (i10 != 0) {
                        bool2 = null;
                    }
                    if (i12 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i14 != 0) {
                        i20 = Integer.MAX_VALUE;
                    } else {
                        i20 = i2;
                    }
                    if (i17 != 0) {
                        o7lVar5 = o7lVar4;
                        ufxVar7 = ufxVar3;
                        i23 = i22;
                        ufxVar8 = ufxVar6;
                        tbiVar4 = tbiVar3;
                        z6 = z5;
                        uhyVar3 = uhyVar2;
                        bool4 = bool2;
                        i24 = 1;
                    } else {
                        o7lVar5 = o7lVar4;
                        ufxVar7 = ufxVar3;
                        i23 = i22;
                        ufxVar8 = ufxVar6;
                        tbiVar4 = tbiVar3;
                        z6 = z5;
                        uhyVar3 = uhyVar2;
                        bool4 = bool2;
                        i24 = i3;
                    }
                }
                wceVar.x();
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = u.d(wceVar);
                }
                lgl lglVar8 = (lgl) objO0;
                uhlVarO = e78.o(lglVar8, wceVar);
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = b.d(null, vlf.t);
                    wceVar.R0(objO1);
                }
                uhlVar = (uhl) objO1;
                vlf vlfVar8 = vlf.u;
                o7l o7lVarB15 = androidx.compose.foundation.b.b(o7lVar5, lglVar8, (sig) wceVar.n(tig.a), z6, null, null, function0, 24);
                if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                    ufxVar9 = ufxVar8;
                } else {
                    ufxVar9 = ufxVar7;
                }
                enyVar = (eny) uhlVar.getValue();
                if (enyVar == null) {
                    ndiVar = odi.a;
                } else {
                    ndiVar = new ndi(enyVar);
                }
                o7l o7lVarB16 = u2j.B(e78.w(e78.p(o7lVarB15, new pk(ufxVar9, ndiVar, o7lVarB15, (byte) 29))), new mdi(cpyVar2.toString()), wceVar, 0);
                if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                    ufxVar10 = ufxVar8;
                } else {
                    ufxVar10 = ufxVar7;
                }
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new edc(uhlVar, HttpConstants.CR);
                    wceVar.R0(objO2);
                }
                tbi tbiVar12 = tbi.d;
                vlfVar8.t(cpyVar, yiyVar, o7lVarB16, false, bool4, tbiVar4, uhyVar3, ufxVar10, null, (Function1) objO2, i24, i20, null, 0, wceVar, (i23 & 126) | ((i23 >> 9) & 57344) | ((i23 << 9) & 3670016), (i19 & SyslogConstants.LOG_ALERT) | 6 | ((i19 << 6) & 896), 25224);
                bool3 = bool4;
                tbiVar2 = tbiVar4;
                uhyVar2 = uhyVar3;
                i21 = i24;
                ufxVar3 = ufxVar7;
                ufxVar5 = ufxVar8;
                o7lVar3 = o7lVar5;
                z4 = z6;
            } else {
                wceVar.w0();
                tbiVar2 = tbiVar;
                z4 = z2;
                i20 = i2;
                ufxVar5 = ufxVar4;
                bool3 = bool2;
                o7lVar3 = o7lVar2;
                i21 = i3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ldi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i4 | 1);
                        int iI1 = p45.i0(i5);
                        this.b.k(cpyVar, yiyVar, o7lVar3, uhyVar2, ufxVar3, ufxVar5, tbiVar2, bool3, z4, function0, i20, i21, (rk5) obj, iI0, iI1, i6);
                        return Unit.a;
                    }
                };
            }
        }
        i15 |= 48;
        if ((i5 & 384) != 0) {
            if (wceVar.h(this)) {
                i25 = 256;
            } else {
                i25 = 128;
            }
            i15 |= i25;
        }
        i19 = i15;
        if ((i7 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (wceVar.t0(i7 & 1, z3)) {
            wceVar.y0();
            if ((i4 & 1) != 0) {
                if (i28 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i8 != 0) {
                    uhyVar2 = null;
                }
                if ((i6 & 16) != 0) {
                    mx8 mx8Var117 = zfx.a;
                    ufxVar3 = l29.d;
                    i7 &= -57345;
                }
                if ((i6 & 32) != 0) {
                    mx8 mx8Var118 = zfx.a;
                    ufxVar6 = n29.d;
                    i7 &= -458753;
                } else {
                    ufxVar6 = ufxVar4;
                }
                tbiVar3 = tbi.d;
                i22 = i7 & (-3670017);
                if (i10 != 0) {
                    bool2 = null;
                }
                if (i12 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i14 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i2;
                }
                if (i17 != 0) {
                    o7lVar5 = o7lVar4;
                    ufxVar7 = ufxVar3;
                    i23 = i22;
                    ufxVar8 = ufxVar6;
                    tbiVar4 = tbiVar3;
                    z6 = z5;
                    uhyVar3 = uhyVar2;
                    bool4 = bool2;
                    i24 = 1;
                } else {
                    o7lVar5 = o7lVar4;
                    ufxVar7 = ufxVar3;
                    i23 = i22;
                    ufxVar8 = ufxVar6;
                    tbiVar4 = tbiVar3;
                    z6 = z5;
                    uhyVar3 = uhyVar2;
                    bool4 = bool2;
                    i24 = i3;
                }
            } else {
                if (i28 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i8 != 0) {
                    uhyVar2 = null;
                }
                if ((i6 & 16) != 0) {
                    mx8 mx8Var119 = zfx.a;
                    ufxVar3 = l29.d;
                    i7 &= -57345;
                }
                if ((i6 & 32) != 0) {
                    mx8 mx8Var1110 = zfx.a;
                    ufxVar6 = n29.d;
                    i7 &= -458753;
                } else {
                    ufxVar6 = ufxVar4;
                }
                tbiVar3 = tbi.d;
                i22 = i7 & (-3670017);
                if (i10 != 0) {
                    bool2 = null;
                }
                if (i12 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i14 != 0) {
                    i20 = Integer.MAX_VALUE;
                } else {
                    i20 = i2;
                }
                if (i17 != 0) {
                    o7lVar5 = o7lVar4;
                    ufxVar7 = ufxVar3;
                    i23 = i22;
                    ufxVar8 = ufxVar6;
                    tbiVar4 = tbiVar3;
                    z6 = z5;
                    uhyVar3 = uhyVar2;
                    bool4 = bool2;
                    i24 = 1;
                } else {
                    o7lVar5 = o7lVar4;
                    ufxVar7 = ufxVar3;
                    i23 = i22;
                    ufxVar8 = ufxVar6;
                    tbiVar4 = tbiVar3;
                    z6 = z5;
                    uhyVar3 = uhyVar2;
                    bool4 = bool2;
                    i24 = i3;
                }
            }
            wceVar.x();
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar);
            }
            lgl lglVar9 = (lgl) objO0;
            uhlVarO = e78.o(lglVar9, wceVar);
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(null, vlf.t);
                wceVar.R0(objO1);
            }
            uhlVar = (uhl) objO1;
            vlf vlfVar9 = vlf.u;
            o7l o7lVarB17 = androidx.compose.foundation.b.b(o7lVar5, lglVar9, (sig) wceVar.n(tig.a), z6, null, null, function0, 24);
            if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                ufxVar9 = ufxVar8;
            } else {
                ufxVar9 = ufxVar7;
            }
            enyVar = (eny) uhlVar.getValue();
            if (enyVar == null) {
                ndiVar = odi.a;
            } else {
                ndiVar = new ndi(enyVar);
            }
            o7l o7lVarB18 = u2j.B(e78.w(e78.p(o7lVarB17, new pk(ufxVar9, ndiVar, o7lVarB17, (byte) 29))), new mdi(cpyVar2.toString()), wceVar, 0);
            if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                ufxVar10 = ufxVar8;
            } else {
                ufxVar10 = ufxVar7;
            }
            objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new edc(uhlVar, HttpConstants.CR);
                wceVar.R0(objO2);
            }
            tbi tbiVar13 = tbi.d;
            vlfVar9.t(cpyVar, yiyVar, o7lVarB18, false, bool4, tbiVar4, uhyVar3, ufxVar10, null, (Function1) objO2, i24, i20, null, 0, wceVar, (i23 & 126) | ((i23 >> 9) & 57344) | ((i23 << 9) & 3670016), (i19 & SyslogConstants.LOG_ALERT) | 6 | ((i19 << 6) & 896), 25224);
            bool3 = bool4;
            tbiVar2 = tbiVar4;
            uhyVar2 = uhyVar3;
            i21 = i24;
            ufxVar3 = ufxVar7;
            ufxVar5 = ufxVar8;
            o7lVar3 = o7lVar5;
            z4 = z6;
        } else {
            wceVar.w0();
            tbiVar2 = tbiVar;
            z4 = z2;
            i20 = i2;
            ufxVar5 = ufxVar4;
            bool3 = bool2;
            o7lVar3 = o7lVar2;
            i21 = i3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: ldi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i4 | 1);
                    int iI1 = p45.i0(i5);
                    this.b.k(cpyVar, yiyVar, o7lVar3, uhyVar2, ufxVar3, ufxVar5, tbiVar2, bool3, z4, function0, i20, i21, (rk5) obj, iI0, iI1, i6);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.e0l
    public boolean l(dzk dzkVar) {
        return false;
    }

    @Override // defpackage.qcg
    public void m(rcg rcgVar, eua euaVar) {
        y.a("BubbleImage", "Error loading image for request: " + rcgVar + ", result: " + euaVar);
    }

    public void n(int i2, rk5 rk5Var, o7l o7lVar, cpy cpyVar, cpy cpyVar2) {
        o7l o7lVar2;
        l7l l7lVar;
        boolean z2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1694423842);
        int i3 = i2 | 6 | (wceVar.h(cpyVar) ? 32 : 16) | (wceVar.h(null) ? 256 : 128) | (wceVar.h(cpyVar2) ? 2048 : 1024) | (wceVar.h(null) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            zfx.b.getClass();
            float f2 = y29.C;
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            long jD = py8.d.d(wceVar);
            ejs ejsVar = bb20.k;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF0 = ut3.F0(yg8.n(l7lVar2, jD, ejsVar), f2);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (cpyVar == null) {
                wceVar.F0(1397347300);
                wceVar.w(false);
                z2 = false;
                l7lVar = l7lVar2;
            } else {
                wceVar.F0(1397347301);
                l7lVar = l7lVar2;
                z2 = false;
                vlf.u.y(cpyVar, null, null, l29.d, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 6, 998);
                wceVar.w(false);
            }
            wceVar.F0(1397617093);
            wceVar.w(z2);
            if (cpyVar2 == null) {
                wceVar.F0(1397883414);
            } else {
                wceVar.F0(1397883415);
                k.B(cpyVar2, l29.d, null, null, wceVar, 24576, 12);
            }
            wceVar.w(z2);
            wceVar.F0(1397975732);
            wceVar.w(z2);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa(this, o7lVar2, cpyVar, cpyVar2, i2);
        }
    }

    @Override // defpackage.qcg
    public void o(rcg rcgVar, rox roxVar) {
        y.a("BubbleImage", "Success loading image for request: " + rcgVar + ", result: " + roxVar);
    }

    public void p(x8g x8gVar, ik6 ik6Var, jk6 jk6Var, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        ik6 ik6Var2;
        jk6 jk6Var2;
        o7l o7lVar2;
        ufx leadingTextColor;
        x8gVar.getClass();
        ik6Var.getClass();
        jk6Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-140217359);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(x8gVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(ik6Var.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.f(jk6Var.ordinal()) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            ik6Var2 = ik6Var;
            if (ik6Var2 == ik6.Tint) {
                leadingTextColor = jk6Var.getLeadingTextColor();
                jk6Var2 = jk6Var;
            } else {
                jk6Var2 = jk6Var;
                leadingTextColor = jk6Var2 == jk6.Disabled ? jk6Var2.getLeadingTextColor() : null;
            }
            ufx ufxVar = leadingTextColor;
            l7l l7lVar = l7l.b;
            ofj.p.o(x8gVar, null, l7lVar, m8g.Small, ufxVar, wceVar, (i4 & 14) | 3120 | ((i4 >> 3) & 896), 0);
            o7lVar2 = l7lVar;
        } else {
            ik6Var2 = ik6Var;
            jk6Var2 = jk6Var;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob((Object) this, (Object) x8gVar, (Object) ik6Var2, (Object) jk6Var2, (Object) o7lVar2, i2, (byte) 9);
        }
    }

    public void q(apy apyVar, cpy cpyVar, gh5 gh5Var, boolean z2, p9 p9Var, boolean z3, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1625396179);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(apyVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(cpyVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(gh5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.i(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.h(p9Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.i(z3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar2.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar2.h(this) ? 8388608 : 4194304;
        }
        if (wceVar2.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            uiy uiyVar = uiy.Size200;
            int i4 = i3 << 6;
            wceVar = wceVar2;
            g(new q9(apyVar, uiyVar), cpyVar != null ? new q9(cpyVar, uiyVar) : null, gh5Var, z2, p9Var, z3, yg8.w(wceVar2, R.dimen.space_200), o7lVar, wceVar, ((i3 << 3) & 7168) | 24624 | (458752 & i4) | (3670016 & i4) | (i4 & 29360128) | ((i3 << 9) & 1879048192), (i3 >> 21) & 14);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i9((Object) this, (Object) apyVar, cpyVar, (b4e) gh5Var, z2, (Object) p9Var, z3, (Object) o7lVar, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x0108  */
    /* JADX WARN: Code duplicated, block: B:78:0x0113  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public void r(tfg tfgVar, o7l o7lVar, Function1 function1, bgg bggVar, e9g e9gVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        int i6;
        int i7;
        int i8;
        e9g e9gVar2;
        int i9;
        boolean z2;
        e9g e9gVar3;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        o7l o7lVar5;
        e9g e9gVar4;
        boolean z3;
        Object objO0;
        int i10;
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2046439371);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(tfgVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 == 0) {
            if ((i2 & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i5 = i4 | 384;
            if ((i2 & 3072) != 0) {
                if (wceVar.j(function1)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i5 |= i10;
            }
            if (wceVar.h(bggVar)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i7 = i5 | i6;
            i8 = i3 & 32;
            if (i8 != 0) {
                if ((196608 & i2) == 0) {
                    e9gVar2 = e9gVar;
                    if (wceVar.h(e9gVar2)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i7 |= i9;
                }
                if ((74899 & i7) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i7 & 1, z2)) {
                    wceVar.y0();
                    if ((i2 & 1) != 0 || wceVar.R()) {
                        if (i11 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i8 != 0) {
                            o7lVar5 = o7lVar4;
                            e9gVar4 = a9g.b;
                        } else {
                            o7lVar5 = o7lVar4;
                        }
                        wceVar.x();
                        z3 = (i7 & 14) == 4;
                        objO0 = wceVar.o0();
                        if (z3 || objO0 == qk5.a) {
                            objO0 = new wl(tfgVar, (byte) 3);
                            wceVar.R0(objO0);
                        }
                        o7lVar2 = o7lVar5;
                        c5q.g(yhv.c(o7lVar5, false, (Function1) objO0), new j42(8.0f, false, null), new j42(8.0f, false, null), null, 0, 0, szr.K(-1515832912, wceVar, new kzh((Object) tfgVar, (Object) bggVar, (Object) e9gVar4, (Object) function1, (byte) 4)), wceVar, 1573296, 56);
                        e9gVar3 = e9gVar4;
                    } else {
                        wceVar.w0();
                        o7lVar5 = o7lVar2;
                    }
                    e9gVar4 = e9gVar2;
                    wceVar.x();
                    if ((i7 & 14) == 4) {
                    }
                    objO0 = wceVar.o0();
                    if (z3) {
                        objO0 = new wl(tfgVar, (byte) 3);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new wl(tfgVar, (byte) 3);
                        wceVar.R0(objO0);
                    }
                    o7lVar2 = o7lVar5;
                    c5q.g(yhv.c(o7lVar5, false, (Function1) objO0), new j42(8.0f, false, null), new j42(8.0f, false, null), null, 0, 0, szr.K(-1515832912, wceVar, new kzh((Object) tfgVar, (Object) bggVar, (Object) e9gVar4, (Object) function1, (byte) 4)), wceVar, 1573296, 56);
                    e9gVar3 = e9gVar4;
                } else {
                    wceVar.w0();
                    e9gVar3 = e9gVar2;
                }
                o7lVar3 = o7lVar2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new zr(this, tfgVar, o7lVar3, function1, bggVar, e9gVar3, i2, i3, (byte) 3);
                }
            }
            i7 |= 196608;
            e9gVar2 = e9gVar;
            if ((74899 & i7) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i7 & 1, z2)) {
                wceVar.y0();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i8 != 0) {
                        o7lVar5 = o7lVar4;
                        e9gVar4 = a9g.b;
                    } else {
                        o7lVar5 = o7lVar4;
                        e9gVar4 = e9gVar2;
                    }
                } else {
                    if (i11 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i8 != 0) {
                        o7lVar5 = o7lVar4;
                        e9gVar4 = a9g.b;
                    } else {
                        o7lVar5 = o7lVar4;
                        e9gVar4 = e9gVar2;
                    }
                }
                wceVar.x();
                if ((i7 & 14) == 4) {
                }
                objO0 = wceVar.o0();
                if (z3) {
                    objO0 = new wl(tfgVar, (byte) 3);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new wl(tfgVar, (byte) 3);
                    wceVar.R0(objO0);
                }
                o7lVar2 = o7lVar5;
                c5q.g(yhv.c(o7lVar5, false, (Function1) objO0), new j42(8.0f, false, null), new j42(8.0f, false, null), null, 0, 0, szr.K(-1515832912, wceVar, new kzh((Object) tfgVar, (Object) bggVar, (Object) e9gVar4, (Object) function1, (byte) 4)), wceVar, 1573296, 56);
                e9gVar3 = e9gVar4;
            } else {
                wceVar.w0();
                e9gVar3 = e9gVar2;
            }
            o7lVar3 = o7lVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(this, tfgVar, o7lVar3, function1, bggVar, e9gVar3, i2, i3, (byte) 3);
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        i5 = i4 | 384;
        if ((i2 & 3072) != 0) {
            if (wceVar.j(function1)) {
                i10 = 2048;
            } else {
                i10 = 1024;
            }
            i5 |= i10;
        }
        if (wceVar.h(bggVar)) {
            i6 = 16384;
        } else {
            i6 = 8192;
        }
        i7 = i5 | i6;
        i8 = i3 & 32;
        if (i8 != 0) {
            if ((196608 & i2) == 0) {
                e9gVar2 = e9gVar;
                if (wceVar.h(e9gVar2)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i9;
            }
            if ((74899 & i7) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i7 & 1, z2)) {
                wceVar.y0();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i8 != 0) {
                        o7lVar5 = o7lVar4;
                        e9gVar4 = a9g.b;
                    } else {
                        o7lVar5 = o7lVar4;
                        e9gVar4 = e9gVar2;
                    }
                } else {
                    if (i11 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i8 != 0) {
                        o7lVar5 = o7lVar4;
                        e9gVar4 = a9g.b;
                    } else {
                        o7lVar5 = o7lVar4;
                        e9gVar4 = e9gVar2;
                    }
                }
                wceVar.x();
                if ((i7 & 14) == 4) {
                }
                objO0 = wceVar.o0();
                if (z3) {
                    objO0 = new wl(tfgVar, (byte) 3);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new wl(tfgVar, (byte) 3);
                    wceVar.R0(objO0);
                }
                o7lVar2 = o7lVar5;
                c5q.g(yhv.c(o7lVar5, false, (Function1) objO0), new j42(8.0f, false, null), new j42(8.0f, false, null), null, 0, 0, szr.K(-1515832912, wceVar, new kzh((Object) tfgVar, (Object) bggVar, (Object) e9gVar4, (Object) function1, (byte) 4)), wceVar, 1573296, 56);
                e9gVar3 = e9gVar4;
            } else {
                wceVar.w0();
                e9gVar3 = e9gVar2;
            }
            o7lVar3 = o7lVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zr(this, tfgVar, o7lVar3, function1, bggVar, e9gVar3, i2, i3, (byte) 3);
            }
        }
        i7 |= 196608;
        e9gVar2 = e9gVar;
        if ((74899 & i7) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i7 & 1, z2)) {
            wceVar.y0();
            if ((i2 & 1) != 0) {
                if (i11 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i8 != 0) {
                    o7lVar5 = o7lVar4;
                    e9gVar4 = a9g.b;
                } else {
                    o7lVar5 = o7lVar4;
                    e9gVar4 = e9gVar2;
                }
            } else {
                if (i11 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i8 != 0) {
                    o7lVar5 = o7lVar4;
                    e9gVar4 = a9g.b;
                } else {
                    o7lVar5 = o7lVar4;
                    e9gVar4 = e9gVar2;
                }
            }
            wceVar.x();
            if ((i7 & 14) == 4) {
            }
            objO0 = wceVar.o0();
            if (z3) {
                objO0 = new wl(tfgVar, (byte) 3);
                wceVar.R0(objO0);
            } else {
                objO0 = new wl(tfgVar, (byte) 3);
                wceVar.R0(objO0);
            }
            o7lVar2 = o7lVar5;
            c5q.g(yhv.c(o7lVar5, false, (Function1) objO0), new j42(8.0f, false, null), new j42(8.0f, false, null), null, 0, 0, szr.K(-1515832912, wceVar, new kzh((Object) tfgVar, (Object) bggVar, (Object) e9gVar4, (Object) function1, (byte) 4)), wceVar, 1573296, 56);
            e9gVar3 = e9gVar4;
        } else {
            wceVar.w0();
            e9gVar3 = e9gVar2;
        }
        o7lVar3 = o7lVar2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr(this, tfgVar, o7lVar3, function1, bggVar, e9gVar3, i2, i3, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x012c  */
    /* JADX WARN: Code duplicated, block: B:103:0x012f  */
    /* JADX WARN: Code duplicated, block: B:107:0x013a  */
    /* JADX WARN: Code duplicated, block: B:108:0x013d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0145  */
    /* JADX WARN: Code duplicated, block: B:111:0x0148  */
    /* JADX WARN: Code duplicated, block: B:115:0x0152  */
    /* JADX WARN: Code duplicated, block: B:116:0x0155  */
    /* JADX WARN: Code duplicated, block: B:118:0x015d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0160  */
    /* JADX WARN: Code duplicated, block: B:123:0x016c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0173  */
    /* JADX WARN: Code duplicated, block: B:127:0x017d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0180  */
    /* JADX WARN: Code duplicated, block: B:133:0x018c  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:140:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:145:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x01da  */
    /* JADX WARN: Code duplicated, block: B:151:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:157:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:159:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:160:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:168:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:169:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:172:0x0204  */
    /* JADX WARN: Code duplicated, block: B:174:0x020a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0217  */
    /* JADX WARN: Code duplicated, block: B:179:0x021f  */
    /* JADX WARN: Code duplicated, block: B:182:0x022e  */
    /* JADX WARN: Code duplicated, block: B:183:0x0230  */
    /* JADX WARN: Code duplicated, block: B:186:0x023c  */
    /* JADX WARN: Code duplicated, block: B:188:0x0242  */
    /* JADX WARN: Code duplicated, block: B:190:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:193:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:87:0x0102  */
    /* JADX WARN: Code duplicated, block: B:88:0x0105  */
    /* JADX WARN: Code duplicated, block: B:92:0x010f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0114  */
    /* JADX WARN: Code duplicated, block: B:96:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x011a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0121  */
    public void s(o7l o7lVar, final gh5 gh5Var, final gh5 gh5Var2, final Map map, y3e y3eVar, y3e y3eVar2, y3e y3eVar3, boolean z2, boolean z3, f7w f7wVar, Function1 function1, Function2 function2, Map map2, jxs jxsVar, rk5 rk5Var, final int i2, final int i3) {
        o7l o7lVar2;
        int i4;
        y3e y3eVar4;
        int i5;
        y3e y3eVar5;
        int i6;
        int i7;
        y3e y3eVar6;
        int i8;
        int i9;
        boolean z4;
        int i10;
        int i11;
        int i12;
        int i13;
        int iOrdinal;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z5;
        wce wceVar;
        final boolean z6;
        final Function1 function3;
        final Function2 function4;
        final jxs jxsVar2;
        final o7l o7lVar3;
        final y3e y3eVar7;
        final boolean z7;
        final f7w f7wVar2;
        final Map map3;
        final y3e y3eVar8;
        final y3e y3eVar9;
        f6s f6sVarE;
        o7l o7lVar4;
        y3e y3eVar10;
        y3e y3eVar11;
        y3e y3eVar12;
        f7w f7wVar3;
        pk5 pk5Var;
        Function1 function5;
        Object objO0;
        Map map4;
        o7l o7lVar5;
        Function1 function6;
        boolean z8;
        boolean z9;
        Object objO1;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(275859219);
        int i26 = i3 & 1;
        if (i26 != 0) {
            i4 = i2 | 6;
            o7lVar2 = o7lVar;
        } else if ((i2 & 6) == 0) {
            o7lVar2 = o7lVar;
            i4 = (wceVar2.h(o7lVar2) ? 4 : 2) | i2;
        } else {
            o7lVar2 = o7lVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.j(gh5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.j(gh5Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? wceVar2.h(map) : wceVar2.j(map) ? 2048 : 1024;
        }
        int i27 = i3 & 16;
        if (i27 == 0) {
            if ((i2 & 24576) == 0) {
                y3eVar4 = y3eVar;
                i4 |= wceVar2.j(y3eVar4) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                i4 |= 196608;
                y3eVar5 = y3eVar2;
            } else {
                y3eVar5 = y3eVar2;
                if ((i2 & 196608) == 0) {
                    if (wceVar2.j(y3eVar5)) {
                        i6 = 131072;
                    } else {
                        i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i6;
                }
            }
            i7 = i3 & 64;
            if (i7 != 0) {
                i4 |= 1572864;
                y3eVar6 = y3eVar3;
            } else {
                y3eVar6 = y3eVar3;
                if ((i2 & 1572864) == 0) {
                    if (wceVar2.j(y3eVar6)) {
                        i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                i4 |= 12582912;
                z4 = z2;
            } else {
                z4 = z2;
                if ((i2 & 12582912) == 0) {
                    if (wceVar2.i(z4)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (wceVar2.i(z3)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i4 |= i12;
            }
            i13 = i3 & 512;
            if (i13 != 0) {
                if ((i2 & 805306368) == 0) {
                    if (f7wVar == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = f7wVar.ordinal();
                    }
                    if (wceVar2.f(iOrdinal)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 1024;
                if (i15 != 0) {
                    i17 = 6;
                } else {
                    if (wceVar2.j(function1)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i17 = i16;
                }
                i18 = i17 | 48;
                i19 = i3 & 4096;
                if (i19 != 0) {
                    i21 = i17 | 432;
                } else {
                    if (wceVar2.h(map2)) {
                        i20 = 256;
                    } else {
                        i20 = 128;
                    }
                    i21 = i18 | i20;
                }
                i22 = i3 & 8192;
                if (i22 != 0) {
                    i24 = i21 | 3072;
                } else {
                    int i28 = i21;
                    if (wceVar2.h(jxsVar)) {
                        i23 = 2048;
                    } else {
                        i23 = 1024;
                    }
                    i24 = i28 | i23;
                }
                i25 = i24 | (wceVar2.h(this) ? 16384 : 8192);
                if ((i4 & 306783379) == 306783378 || (i25 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar2.t0(i4 & 1, z5)) {
                    wceVar2.y0();
                    if ((i2 & 1) != 0 || wceVar2.R()) {
                        if (i26 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i27 != 0) {
                            y3eVar10 = yqk.h;
                        } else {
                            y3eVar10 = y3eVar4;
                        }
                        if (i5 != 0) {
                            y3eVar11 = yqk.i;
                        } else {
                            y3eVar11 = y3eVar5;
                        }
                        if (i7 != 0) {
                            y3eVar12 = yqk.j;
                        } else {
                            y3eVar12 = y3eVar6;
                        }
                        if (i9 != 0) {
                            z4 = false;
                        }
                        boolean z10 = i11 == 0 ? z3 : true;
                        if (i13 != 0) {
                            f7wVar3 = null;
                        } else {
                            f7wVar3 = f7wVar;
                        }
                        pk5Var = qk5.a;
                        if (i15 != 0) {
                            objO1 = wceVar2.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new qhv((byte) 17);
                                wceVar2.R0(objO1);
                            }
                            function5 = (Function1) objO1;
                        } else {
                            function5 = function1;
                        }
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new lus((byte) 29);
                            wceVar2.R0(objO0);
                        }
                        Function2 function7 = (Function2) objO0;
                        if (i19 != 0) {
                            map4 = null;
                        } else {
                            map4 = map2;
                        }
                        y3e y3eVar13 = y3eVar12;
                        o7lVar5 = o7lVar4;
                        function6 = function5;
                        z8 = z4;
                        map3 = map4;
                        function4 = function7;
                        y3eVar6 = y3eVar13;
                        if (i22 != 0) {
                            jxsVar2 = null;
                        } else {
                            jxsVar2 = jxsVar;
                        }
                        z9 = z10;
                    } else {
                        wceVar2.w0();
                        z9 = z3;
                        function4 = function2;
                        jxsVar2 = jxsVar;
                        y3eVar10 = y3eVar4;
                        y3eVar11 = y3eVar5;
                        o7lVar5 = o7lVar2;
                        z8 = z4;
                        f7wVar3 = f7wVar;
                        function6 = function1;
                        map3 = map2;
                    }
                    wceVar2.x();
                    int i29 = i4 >> 9;
                    int i30 = i4 << 3;
                    int i31 = i4;
                    int i32 = i31 << 12;
                    int i33 = (i30 & 7168) | (i30 & 896) | (i29 & 14) | ((i4 >> 21) & SyslogConstants.LOG_ALERT) | (i32 & 57344) | (i29 & 3670016) | ((i25 << 21) & 29360128) | (234881024 & i32) | (i32 & 1879048192);
                    int i34 = i25 << 3;
                    wceVar = wceVar2;
                    c(map, z9, gh5Var, gh5Var2, o7lVar5, null, f7wVar3, function6, y3eVar10, y3eVar11, y3eVar6, z8, function4, map3, jxsVar2, null, wceVar, i33, ((i31 >> 18) & 126) | 384 | (i34 & 7168) | (i34 & 57344) | ((i25 << 6) & 3670016), 32800);
                    y3eVar9 = y3eVar10;
                    z7 = z8;
                    function3 = function6;
                    y3eVar7 = y3eVar6;
                    f7wVar2 = f7wVar3;
                    y3eVar8 = y3eVar11;
                    z6 = z9;
                    o7lVar3 = o7lVar5;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    z6 = z3;
                    function3 = function1;
                    function4 = function2;
                    jxsVar2 = jxsVar;
                    o7lVar3 = o7lVar2;
                    y3eVar7 = y3eVar6;
                    z7 = z4;
                    f7wVar2 = f7wVar;
                    map3 = map2;
                    y3eVar8 = y3eVar5;
                    y3eVar9 = y3eVar4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: z5w
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            this.b.s(o7lVar3, gh5Var, gh5Var2, map, y3eVar9, y3eVar8, y3eVar7, z7, z6, f7wVar2, function3, function4, map3, jxsVar2, (rk5) obj, iI0, i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 805306368;
            i15 = i3 & 1024;
            if (i15 != 0) {
                i17 = 6;
            } else {
                if (wceVar2.j(function1)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i17 = i16;
            }
            i18 = i17 | 48;
            i19 = i3 & 4096;
            if (i19 != 0) {
                i21 = i17 | 432;
            } else {
                if (wceVar2.h(map2)) {
                    i20 = 256;
                } else {
                    i20 = 128;
                }
                i21 = i18 | i20;
            }
            i22 = i3 & 8192;
            if (i22 != 0) {
                i24 = i21 | 3072;
            } else {
                int i210 = i21;
                if (wceVar2.h(jxsVar)) {
                    i23 = 2048;
                } else {
                    i23 = 1024;
                }
                i24 = i210 | i23;
            }
            i25 = i24 | (wceVar2.h(this) ? 16384 : 8192);
            if ((i4 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (wceVar2.t0(i4 & 1, z5)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i26 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i27 != 0) {
                        y3eVar10 = yqk.h;
                    } else {
                        y3eVar10 = y3eVar4;
                    }
                    if (i5 != 0) {
                        y3eVar11 = yqk.i;
                    } else {
                        y3eVar11 = y3eVar5;
                    }
                    if (i7 != 0) {
                        y3eVar12 = yqk.j;
                    } else {
                        y3eVar12 = y3eVar6;
                    }
                    if (i9 != 0) {
                        z4 = false;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f7wVar3 = null;
                    } else {
                        f7wVar3 = f7wVar;
                    }
                    pk5Var = qk5.a;
                    if (i15 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new qhv((byte) 17);
                            wceVar2.R0(objO1);
                        }
                        function5 = (Function1) objO1;
                    } else {
                        function5 = function1;
                    }
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new lus((byte) 29);
                        wceVar2.R0(objO0);
                    }
                    Function2 function8 = (Function2) objO0;
                    if (i19 != 0) {
                        map4 = null;
                    } else {
                        map4 = map2;
                    }
                    y3e y3eVar14 = y3eVar12;
                    o7lVar5 = o7lVar4;
                    function6 = function5;
                    z8 = z4;
                    map3 = map4;
                    function4 = function8;
                    y3eVar6 = y3eVar14;
                    if (i22 != 0) {
                        jxsVar2 = null;
                    } else {
                        jxsVar2 = jxsVar;
                    }
                    z9 = z10;
                } else {
                    if (i26 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i27 != 0) {
                        y3eVar10 = yqk.h;
                    } else {
                        y3eVar10 = y3eVar4;
                    }
                    if (i5 != 0) {
                        y3eVar11 = yqk.i;
                    } else {
                        y3eVar11 = y3eVar5;
                    }
                    if (i7 != 0) {
                        y3eVar12 = yqk.j;
                    } else {
                        y3eVar12 = y3eVar6;
                    }
                    if (i9 != 0) {
                        z4 = false;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f7wVar3 = null;
                    } else {
                        f7wVar3 = f7wVar;
                    }
                    pk5Var = qk5.a;
                    if (i15 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new qhv((byte) 17);
                            wceVar2.R0(objO1);
                        }
                        function5 = (Function1) objO1;
                    } else {
                        function5 = function1;
                    }
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new lus((byte) 29);
                        wceVar2.R0(objO0);
                    }
                    Function2 function9 = (Function2) objO0;
                    if (i19 != 0) {
                        map4 = null;
                    } else {
                        map4 = map2;
                    }
                    y3e y3eVar15 = y3eVar12;
                    o7lVar5 = o7lVar4;
                    function6 = function5;
                    z8 = z4;
                    map3 = map4;
                    function4 = function9;
                    y3eVar6 = y3eVar15;
                    if (i22 != 0) {
                        jxsVar2 = null;
                    } else {
                        jxsVar2 = jxsVar;
                    }
                    z9 = z10;
                }
                wceVar2.x();
                int i211 = i4 >> 9;
                int i35 = i4 << 3;
                int i36 = i4;
                int i37 = i36 << 12;
                int i38 = (i35 & 7168) | (i35 & 896) | (i211 & 14) | ((i4 >> 21) & SyslogConstants.LOG_ALERT) | (i37 & 57344) | (i211 & 3670016) | ((i25 << 21) & 29360128) | (234881024 & i37) | (i37 & 1879048192);
                int i39 = i25 << 3;
                wceVar = wceVar2;
                c(map, z9, gh5Var, gh5Var2, o7lVar5, null, f7wVar3, function6, y3eVar10, y3eVar11, y3eVar6, z8, function4, map3, jxsVar2, null, wceVar, i38, ((i36 >> 18) & 126) | 384 | (i39 & 7168) | (i39 & 57344) | ((i25 << 6) & 3670016), 32800);
                y3eVar9 = y3eVar10;
                z7 = z8;
                function3 = function6;
                y3eVar7 = y3eVar6;
                f7wVar2 = f7wVar3;
                y3eVar8 = y3eVar11;
                z6 = z9;
                o7lVar3 = o7lVar5;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                z6 = z3;
                function3 = function1;
                function4 = function2;
                jxsVar2 = jxsVar;
                o7lVar3 = o7lVar2;
                y3eVar7 = y3eVar6;
                z7 = z4;
                f7wVar2 = f7wVar;
                map3 = map2;
                y3eVar8 = y3eVar5;
                y3eVar9 = y3eVar4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: z5w
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        this.b.s(o7lVar3, gh5Var, gh5Var2, map, y3eVar9, y3eVar8, y3eVar7, z7, z6, f7wVar2, function3, function4, map3, jxsVar2, (rk5) obj, iI0, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 24576;
        y3eVar4 = y3eVar;
        i5 = i3 & 32;
        if (i5 != 0) {
            i4 |= 196608;
            y3eVar5 = y3eVar2;
        } else {
            y3eVar5 = y3eVar2;
            if ((i2 & 196608) == 0) {
                if (wceVar2.j(y3eVar5)) {
                    i6 = 131072;
                } else {
                    i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i6;
            }
        }
        i7 = i3 & 64;
        if (i7 != 0) {
            i4 |= 1572864;
            y3eVar6 = y3eVar3;
        } else {
            y3eVar6 = y3eVar3;
            if ((i2 & 1572864) == 0) {
                if (wceVar2.j(y3eVar6)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i4 |= i8;
            }
        }
        i9 = i3 & 128;
        if (i9 != 0) {
            i4 |= 12582912;
            z4 = z2;
        } else {
            z4 = z2;
            if ((i2 & 12582912) == 0) {
                if (wceVar2.i(z4)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
        }
        i11 = i3 & 256;
        if (i11 != 0) {
            i4 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (wceVar2.i(z3)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i4 |= i12;
        }
        i13 = i3 & 512;
        if (i13 != 0) {
            if ((i2 & 805306368) == 0) {
                if (f7wVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = f7wVar.ordinal();
                }
                if (wceVar2.f(iOrdinal)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i4 |= i14;
            }
            i15 = i3 & 1024;
            if (i15 != 0) {
                i17 = 6;
            } else {
                if (wceVar2.j(function1)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i17 = i16;
            }
            i18 = i17 | 48;
            i19 = i3 & 4096;
            if (i19 != 0) {
                i21 = i17 | 432;
            } else {
                if (wceVar2.h(map2)) {
                    i20 = 256;
                } else {
                    i20 = 128;
                }
                i21 = i18 | i20;
            }
            i22 = i3 & 8192;
            if (i22 != 0) {
                i24 = i21 | 3072;
            } else {
                int i212 = i21;
                if (wceVar2.h(jxsVar)) {
                    i23 = 2048;
                } else {
                    i23 = 1024;
                }
                i24 = i212 | i23;
            }
            i25 = i24 | (wceVar2.h(this) ? 16384 : 8192);
            if ((i4 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (wceVar2.t0(i4 & 1, z5)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i26 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i27 != 0) {
                        y3eVar10 = yqk.h;
                    } else {
                        y3eVar10 = y3eVar4;
                    }
                    if (i5 != 0) {
                        y3eVar11 = yqk.i;
                    } else {
                        y3eVar11 = y3eVar5;
                    }
                    if (i7 != 0) {
                        y3eVar12 = yqk.j;
                    } else {
                        y3eVar12 = y3eVar6;
                    }
                    if (i9 != 0) {
                        z4 = false;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f7wVar3 = null;
                    } else {
                        f7wVar3 = f7wVar;
                    }
                    pk5Var = qk5.a;
                    if (i15 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new qhv((byte) 17);
                            wceVar2.R0(objO1);
                        }
                        function5 = (Function1) objO1;
                    } else {
                        function5 = function1;
                    }
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new lus((byte) 29);
                        wceVar2.R0(objO0);
                    }
                    Function2 function10 = (Function2) objO0;
                    if (i19 != 0) {
                        map4 = null;
                    } else {
                        map4 = map2;
                    }
                    y3e y3eVar16 = y3eVar12;
                    o7lVar5 = o7lVar4;
                    function6 = function5;
                    z8 = z4;
                    map3 = map4;
                    function4 = function10;
                    y3eVar6 = y3eVar16;
                    if (i22 != 0) {
                        jxsVar2 = null;
                    } else {
                        jxsVar2 = jxsVar;
                    }
                    z9 = z10;
                } else {
                    if (i26 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i27 != 0) {
                        y3eVar10 = yqk.h;
                    } else {
                        y3eVar10 = y3eVar4;
                    }
                    if (i5 != 0) {
                        y3eVar11 = yqk.i;
                    } else {
                        y3eVar11 = y3eVar5;
                    }
                    if (i7 != 0) {
                        y3eVar12 = yqk.j;
                    } else {
                        y3eVar12 = y3eVar6;
                    }
                    if (i9 != 0) {
                        z4 = false;
                    }
                    if (i11 == 0) {
                    }
                    if (i13 != 0) {
                        f7wVar3 = null;
                    } else {
                        f7wVar3 = f7wVar;
                    }
                    pk5Var = qk5.a;
                    if (i15 != 0) {
                        objO1 = wceVar2.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new qhv((byte) 17);
                            wceVar2.R0(objO1);
                        }
                        function5 = (Function1) objO1;
                    } else {
                        function5 = function1;
                    }
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new lus((byte) 29);
                        wceVar2.R0(objO0);
                    }
                    Function2 function11 = (Function2) objO0;
                    if (i19 != 0) {
                        map4 = null;
                    } else {
                        map4 = map2;
                    }
                    y3e y3eVar17 = y3eVar12;
                    o7lVar5 = o7lVar4;
                    function6 = function5;
                    z8 = z4;
                    map3 = map4;
                    function4 = function11;
                    y3eVar6 = y3eVar17;
                    if (i22 != 0) {
                        jxsVar2 = null;
                    } else {
                        jxsVar2 = jxsVar;
                    }
                    z9 = z10;
                }
                wceVar2.x();
                int i213 = i4 >> 9;
                int i310 = i4 << 3;
                int i311 = i4;
                int i312 = i311 << 12;
                int i313 = (i310 & 7168) | (i310 & 896) | (i213 & 14) | ((i4 >> 21) & SyslogConstants.LOG_ALERT) | (i312 & 57344) | (i213 & 3670016) | ((i25 << 21) & 29360128) | (234881024 & i312) | (i312 & 1879048192);
                int i314 = i25 << 3;
                wceVar = wceVar2;
                c(map, z9, gh5Var, gh5Var2, o7lVar5, null, f7wVar3, function6, y3eVar10, y3eVar11, y3eVar6, z8, function4, map3, jxsVar2, null, wceVar, i313, ((i311 >> 18) & 126) | 384 | (i314 & 7168) | (i314 & 57344) | ((i25 << 6) & 3670016), 32800);
                y3eVar9 = y3eVar10;
                z7 = z8;
                function3 = function6;
                y3eVar7 = y3eVar6;
                f7wVar2 = f7wVar3;
                y3eVar8 = y3eVar11;
                z6 = z9;
                o7lVar3 = o7lVar5;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                z6 = z3;
                function3 = function1;
                function4 = function2;
                jxsVar2 = jxsVar;
                o7lVar3 = o7lVar2;
                y3eVar7 = y3eVar6;
                z7 = z4;
                f7wVar2 = f7wVar;
                map3 = map2;
                y3eVar8 = y3eVar5;
                y3eVar9 = y3eVar4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: z5w
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        this.b.s(o7lVar3, gh5Var, gh5Var2, map, y3eVar9, y3eVar8, y3eVar7, z7, z6, f7wVar2, function3, function4, map3, jxsVar2, (rk5) obj, iI0, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 805306368;
        i15 = i3 & 1024;
        if (i15 != 0) {
            i17 = 6;
        } else {
            if (wceVar2.j(function1)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i17 = i16;
        }
        i18 = i17 | 48;
        i19 = i3 & 4096;
        if (i19 != 0) {
            i21 = i17 | 432;
        } else {
            if (wceVar2.h(map2)) {
                i20 = 256;
            } else {
                i20 = 128;
            }
            i21 = i18 | i20;
        }
        i22 = i3 & 8192;
        if (i22 != 0) {
            i24 = i21 | 3072;
        } else {
            int i214 = i21;
            if (wceVar2.h(jxsVar)) {
                i23 = 2048;
            } else {
                i23 = 1024;
            }
            i24 = i214 | i23;
        }
        i25 = i24 | (wceVar2.h(this) ? 16384 : 8192);
        if ((i4 & 306783379) == 306783378) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (wceVar2.t0(i4 & 1, z5)) {
            wceVar2.y0();
            if ((i2 & 1) != 0) {
                if (i26 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i27 != 0) {
                    y3eVar10 = yqk.h;
                } else {
                    y3eVar10 = y3eVar4;
                }
                if (i5 != 0) {
                    y3eVar11 = yqk.i;
                } else {
                    y3eVar11 = y3eVar5;
                }
                if (i7 != 0) {
                    y3eVar12 = yqk.j;
                } else {
                    y3eVar12 = y3eVar6;
                }
                if (i9 != 0) {
                    z4 = false;
                }
                if (i11 == 0) {
                }
                if (i13 != 0) {
                    f7wVar3 = null;
                } else {
                    f7wVar3 = f7wVar;
                }
                pk5Var = qk5.a;
                if (i15 != 0) {
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new qhv((byte) 17);
                        wceVar2.R0(objO1);
                    }
                    function5 = (Function1) objO1;
                } else {
                    function5 = function1;
                }
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new lus((byte) 29);
                    wceVar2.R0(objO0);
                }
                Function2 function12 = (Function2) objO0;
                if (i19 != 0) {
                    map4 = null;
                } else {
                    map4 = map2;
                }
                y3e y3eVar18 = y3eVar12;
                o7lVar5 = o7lVar4;
                function6 = function5;
                z8 = z4;
                map3 = map4;
                function4 = function12;
                y3eVar6 = y3eVar18;
                if (i22 != 0) {
                    jxsVar2 = null;
                } else {
                    jxsVar2 = jxsVar;
                }
                z9 = z10;
            } else {
                if (i26 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i27 != 0) {
                    y3eVar10 = yqk.h;
                } else {
                    y3eVar10 = y3eVar4;
                }
                if (i5 != 0) {
                    y3eVar11 = yqk.i;
                } else {
                    y3eVar11 = y3eVar5;
                }
                if (i7 != 0) {
                    y3eVar12 = yqk.j;
                } else {
                    y3eVar12 = y3eVar6;
                }
                if (i9 != 0) {
                    z4 = false;
                }
                if (i11 == 0) {
                }
                if (i13 != 0) {
                    f7wVar3 = null;
                } else {
                    f7wVar3 = f7wVar;
                }
                pk5Var = qk5.a;
                if (i15 != 0) {
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new qhv((byte) 17);
                        wceVar2.R0(objO1);
                    }
                    function5 = (Function1) objO1;
                } else {
                    function5 = function1;
                }
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new lus((byte) 29);
                    wceVar2.R0(objO0);
                }
                Function2 function13 = (Function2) objO0;
                if (i19 != 0) {
                    map4 = null;
                } else {
                    map4 = map2;
                }
                y3e y3eVar19 = y3eVar12;
                o7lVar5 = o7lVar4;
                function6 = function5;
                z8 = z4;
                map3 = map4;
                function4 = function13;
                y3eVar6 = y3eVar19;
                if (i22 != 0) {
                    jxsVar2 = null;
                } else {
                    jxsVar2 = jxsVar;
                }
                z9 = z10;
            }
            wceVar2.x();
            int i215 = i4 >> 9;
            int i315 = i4 << 3;
            int i316 = i4;
            int i317 = i316 << 12;
            int i318 = (i315 & 7168) | (i315 & 896) | (i215 & 14) | ((i4 >> 21) & SyslogConstants.LOG_ALERT) | (i317 & 57344) | (i215 & 3670016) | ((i25 << 21) & 29360128) | (234881024 & i317) | (i317 & 1879048192);
            int i319 = i25 << 3;
            wceVar = wceVar2;
            c(map, z9, gh5Var, gh5Var2, o7lVar5, null, f7wVar3, function6, y3eVar10, y3eVar11, y3eVar6, z8, function4, map3, jxsVar2, null, wceVar, i318, ((i316 >> 18) & 126) | 384 | (i319 & 7168) | (i319 & 57344) | ((i25 << 6) & 3670016), 32800);
            y3eVar9 = y3eVar10;
            z7 = z8;
            function3 = function6;
            y3eVar7 = y3eVar6;
            f7wVar2 = f7wVar3;
            y3eVar8 = y3eVar11;
            z6 = z9;
            o7lVar3 = o7lVar5;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            z6 = z3;
            function3 = function1;
            function4 = function2;
            jxsVar2 = jxsVar;
            o7lVar3 = o7lVar2;
            y3eVar7 = y3eVar6;
            z7 = z4;
            f7wVar2 = f7wVar;
            map3 = map2;
            y3eVar8 = y3eVar5;
            y3eVar9 = y3eVar4;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: z5w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    this.b.s(o7lVar3, gh5Var, gh5Var2, map, y3eVar9, y3eVar8, y3eVar7, z7, z6, f7wVar2, function3, function4, map3, jxsVar2, (rk5) obj, iI0, i3);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:85:0x012b  */
    /* JADX WARN: Code duplicated, block: B:88:0x013b  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public void t(final cpy cpyVar, o7l o7lVar, uhy uhyVar, yiy yiyVar, final Function0 function0, int i2, int i3, rk5 rk5Var, final int i4, final int i5) {
        int i6;
        final o7l o7lVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        final int i12;
        int i13;
        egc egcVar;
        boolean z2;
        final uhy uhyVar2;
        final int i14;
        final yiy yiyVar2;
        wce wceVar;
        f6s f6sVarE;
        o7l o7lVar3;
        uhy uhyVar3;
        int i15;
        yiy yiyVar3;
        o7l o7lVar4;
        uhy uhyVar4;
        int i16;
        int i17;
        egc egcVar2;
        int i18;
        int i19;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1830956165);
        if ((i4 & 6) == 0) {
            i6 = (wceVar2.h(cpyVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i20 = i5 & 2;
        if (i20 == 0) {
            if ((i4 & 48) == 0) {
                o7lVar2 = o7lVar;
                i6 |= wceVar2.h(o7lVar2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                i6 |= 128;
            }
            i7 = i6 | 3072;
            if ((i4 & 24576) == 0) {
                if (wceVar2.j(function0)) {
                    i19 = 16384;
                } else {
                    i19 = 8192;
                }
                i7 |= i19;
            }
            i8 = i5 & 32;
            if (i8 != 0) {
                if ((196608 & i4) == 0) {
                    i9 = i2;
                    if (wceVar2.f(i9)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i7 |= i10;
                }
                i11 = i5 & 64;
                if (i11 != 0) {
                    if ((1572864 & i4) == 0) {
                        i12 = i3;
                        if (wceVar2.f(i12)) {
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i13 = 524288;
                        }
                        i7 |= i13;
                    }
                    if ((12582912 & i4) == 0) {
                        egcVar2 = this;
                        if (wceVar2.h(egcVar2)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i7 |= i18;
                        egcVar = egcVar2;
                    } else {
                        egcVar = this;
                    }
                    if ((4793491 & i7) != 4793490) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (wceVar2.t0(i7 & 1, z2)) {
                        wceVar2.y0();
                        if ((i4 & 1) != 0 || wceVar2.R()) {
                            if (i20 != 0) {
                                o7lVar3 = l7l.b;
                            } else {
                                o7lVar3 = o7lVar2;
                            }
                            uhyVar3 = new uhy(5);
                            i15 = i7 & (-897);
                            yiyVar3 = siy.Size200;
                            if (i8 != 0) {
                                i9 = Integer.MAX_VALUE;
                            }
                            o7lVar4 = o7lVar3;
                            if (i11 != 0) {
                                i16 = i9;
                                i17 = 1;
                                uhyVar4 = uhyVar3;
                            } else {
                                uhyVar4 = uhyVar3;
                            }
                            wceVar2.x();
                            mx8 mx8Var = zfx.a;
                            wce wceVar3 = wceVar2;
                            egcVar.k(cpyVar, yiyVar3, o7lVar4, uhyVar4, l29.d, n29.d, null, null, false, function0, i16, i17, wceVar3, (i15 & 14) | ((i15 >> 6) & SyslogConstants.LOG_ALERT) | ((i15 << 3) & 896) | ((i15 << 15) & 1879048192), (i15 >> 15) & 1022, 448);
                            yiyVar2 = yiyVar3;
                            o7lVar2 = o7lVar4;
                            uhyVar2 = uhyVar4;
                            i14 = i16;
                            i12 = i17;
                            wceVar = wceVar3;
                        } else {
                            wceVar2.w0();
                            i15 = i7 & (-897);
                            uhyVar4 = uhyVar;
                            yiyVar3 = yiyVar;
                            o7lVar4 = o7lVar2;
                        }
                        i16 = i9;
                        i17 = i12;
                        wceVar2.x();
                        mx8 mx8Var2 = zfx.a;
                        wce wceVar4 = wceVar2;
                        egcVar.k(cpyVar, yiyVar3, o7lVar4, uhyVar4, l29.d, n29.d, null, null, false, function0, i16, i17, wceVar4, (i15 & 14) | ((i15 >> 6) & SyslogConstants.LOG_ALERT) | ((i15 << 3) & 896) | ((i15 << 15) & 1879048192), (i15 >> 15) & 1022, 448);
                        yiyVar2 = yiyVar3;
                        o7lVar2 = o7lVar4;
                        uhyVar2 = uhyVar4;
                        i14 = i16;
                        i12 = i17;
                        wceVar = wceVar4;
                    } else {
                        wce wceVar5 = wceVar2;
                        wceVar5.w0();
                        uhyVar2 = uhyVar;
                        i14 = i9;
                        yiyVar2 = yiyVar;
                        wceVar = wceVar5;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: jdi
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                this.b.t(cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i14, i12, (rk5) obj, p45.i0(i4 | 1), i5);
                                return Unit.a;
                            }
                        };
                    }
                }
                i7 |= 1572864;
                i12 = i3;
                if ((12582912 & i4) == 0) {
                    egcVar2 = this;
                    if (wceVar2.h(egcVar2)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i7 |= i18;
                    egcVar = egcVar2;
                } else {
                    egcVar = this;
                }
                if ((4793491 & i7) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar2.t0(i7 & 1, z2)) {
                    wceVar2.y0();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        uhyVar3 = new uhy(5);
                        i15 = i7 & (-897);
                        yiyVar3 = siy.Size200;
                        if (i8 != 0) {
                            i9 = Integer.MAX_VALUE;
                        }
                        o7lVar4 = o7lVar3;
                        if (i11 != 0) {
                            i16 = i9;
                            i17 = 1;
                            uhyVar4 = uhyVar3;
                        } else {
                            uhyVar4 = uhyVar3;
                            i16 = i9;
                            i17 = i12;
                        }
                    } else {
                        if (i20 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        uhyVar3 = new uhy(5);
                        i15 = i7 & (-897);
                        yiyVar3 = siy.Size200;
                        if (i8 != 0) {
                            i9 = Integer.MAX_VALUE;
                        }
                        o7lVar4 = o7lVar3;
                        if (i11 != 0) {
                            i16 = i9;
                            i17 = 1;
                            uhyVar4 = uhyVar3;
                        } else {
                            uhyVar4 = uhyVar3;
                            i16 = i9;
                            i17 = i12;
                        }
                    }
                    wceVar2.x();
                    mx8 mx8Var3 = zfx.a;
                    wce wceVar6 = wceVar2;
                    egcVar.k(cpyVar, yiyVar3, o7lVar4, uhyVar4, l29.d, n29.d, null, null, false, function0, i16, i17, wceVar6, (i15 & 14) | ((i15 >> 6) & SyslogConstants.LOG_ALERT) | ((i15 << 3) & 896) | ((i15 << 15) & 1879048192), (i15 >> 15) & 1022, 448);
                    yiyVar2 = yiyVar3;
                    o7lVar2 = o7lVar4;
                    uhyVar2 = uhyVar4;
                    i14 = i16;
                    i12 = i17;
                    wceVar = wceVar6;
                } else {
                    wce wceVar7 = wceVar2;
                    wceVar7.w0();
                    uhyVar2 = uhyVar;
                    i14 = i9;
                    yiyVar2 = yiyVar;
                    wceVar = wceVar7;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: jdi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.t(cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i14, i12, (rk5) obj, p45.i0(i4 | 1), i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 196608;
            i9 = i2;
            i11 = i5 & 64;
            if (i11 != 0) {
                if ((1572864 & i4) == 0) {
                    i12 = i3;
                    if (wceVar2.f(i12)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i7 |= i13;
                }
                if ((12582912 & i4) == 0) {
                    egcVar2 = this;
                    if (wceVar2.h(egcVar2)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i7 |= i18;
                    egcVar = egcVar2;
                } else {
                    egcVar = this;
                }
                if ((4793491 & i7) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar2.t0(i7 & 1, z2)) {
                    wceVar2.y0();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        uhyVar3 = new uhy(5);
                        i15 = i7 & (-897);
                        yiyVar3 = siy.Size200;
                        if (i8 != 0) {
                            i9 = Integer.MAX_VALUE;
                        }
                        o7lVar4 = o7lVar3;
                        if (i11 != 0) {
                            i16 = i9;
                            i17 = 1;
                            uhyVar4 = uhyVar3;
                        } else {
                            uhyVar4 = uhyVar3;
                            i16 = i9;
                            i17 = i12;
                        }
                    } else {
                        if (i20 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        uhyVar3 = new uhy(5);
                        i15 = i7 & (-897);
                        yiyVar3 = siy.Size200;
                        if (i8 != 0) {
                            i9 = Integer.MAX_VALUE;
                        }
                        o7lVar4 = o7lVar3;
                        if (i11 != 0) {
                            i16 = i9;
                            i17 = 1;
                            uhyVar4 = uhyVar3;
                        } else {
                            uhyVar4 = uhyVar3;
                            i16 = i9;
                            i17 = i12;
                        }
                    }
                    wceVar2.x();
                    mx8 mx8Var4 = zfx.a;
                    wce wceVar8 = wceVar2;
                    egcVar.k(cpyVar, yiyVar3, o7lVar4, uhyVar4, l29.d, n29.d, null, null, false, function0, i16, i17, wceVar8, (i15 & 14) | ((i15 >> 6) & SyslogConstants.LOG_ALERT) | ((i15 << 3) & 896) | ((i15 << 15) & 1879048192), (i15 >> 15) & 1022, 448);
                    yiyVar2 = yiyVar3;
                    o7lVar2 = o7lVar4;
                    uhyVar2 = uhyVar4;
                    i14 = i16;
                    i12 = i17;
                    wceVar = wceVar8;
                } else {
                    wce wceVar9 = wceVar2;
                    wceVar9.w0();
                    uhyVar2 = uhyVar;
                    i14 = i9;
                    yiyVar2 = yiyVar;
                    wceVar = wceVar9;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: jdi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.t(cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i14, i12, (rk5) obj, p45.i0(i4 | 1), i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 1572864;
            i12 = i3;
            if ((12582912 & i4) == 0) {
                egcVar2 = this;
                if (wceVar2.h(egcVar2)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i7 |= i18;
                egcVar = egcVar2;
            } else {
                egcVar = this;
            }
            if ((4793491 & i7) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar2.t0(i7 & 1, z2)) {
                wceVar2.y0();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    uhyVar3 = new uhy(5);
                    i15 = i7 & (-897);
                    yiyVar3 = siy.Size200;
                    if (i8 != 0) {
                        i9 = Integer.MAX_VALUE;
                    }
                    o7lVar4 = o7lVar3;
                    if (i11 != 0) {
                        i16 = i9;
                        i17 = 1;
                        uhyVar4 = uhyVar3;
                    } else {
                        uhyVar4 = uhyVar3;
                        i16 = i9;
                        i17 = i12;
                    }
                } else {
                    if (i20 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    uhyVar3 = new uhy(5);
                    i15 = i7 & (-897);
                    yiyVar3 = siy.Size200;
                    if (i8 != 0) {
                        i9 = Integer.MAX_VALUE;
                    }
                    o7lVar4 = o7lVar3;
                    if (i11 != 0) {
                        i16 = i9;
                        i17 = 1;
                        uhyVar4 = uhyVar3;
                    } else {
                        uhyVar4 = uhyVar3;
                        i16 = i9;
                        i17 = i12;
                    }
                }
                wceVar2.x();
                mx8 mx8Var5 = zfx.a;
                wce wceVar10 = wceVar2;
                egcVar.k(cpyVar, yiyVar3, o7lVar4, uhyVar4, l29.d, n29.d, null, null, false, function0, i16, i17, wceVar10, (i15 & 14) | ((i15 >> 6) & SyslogConstants.LOG_ALERT) | ((i15 << 3) & 896) | ((i15 << 15) & 1879048192), (i15 >> 15) & 1022, 448);
                yiyVar2 = yiyVar3;
                o7lVar2 = o7lVar4;
                uhyVar2 = uhyVar4;
                i14 = i16;
                i12 = i17;
                wceVar = wceVar10;
            } else {
                wce wceVar11 = wceVar2;
                wceVar11.w0();
                uhyVar2 = uhyVar;
                i14 = i9;
                yiyVar2 = yiyVar;
                wceVar = wceVar11;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: jdi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.t(cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i14, i12, (rk5) obj, p45.i0(i4 | 1), i5);
                        return Unit.a;
                    }
                };
            }
        }
        i6 |= 48;
        o7lVar2 = o7lVar;
        if ((i4 & 384) == 0) {
            i6 |= 128;
        }
        i7 = i6 | 3072;
        if ((i4 & 24576) == 0) {
            if (wceVar2.j(function0)) {
                i19 = 16384;
            } else {
                i19 = 8192;
            }
            i7 |= i19;
        }
        i8 = i5 & 32;
        if (i8 != 0) {
            if ((196608 & i4) == 0) {
                i9 = i2;
                if (wceVar2.f(i9)) {
                    i10 = 131072;
                } else {
                    i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i10;
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                if ((1572864 & i4) == 0) {
                    i12 = i3;
                    if (wceVar2.f(i12)) {
                        i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i13 = 524288;
                    }
                    i7 |= i13;
                }
                if ((12582912 & i4) == 0) {
                    egcVar2 = this;
                    if (wceVar2.h(egcVar2)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i7 |= i18;
                    egcVar = egcVar2;
                } else {
                    egcVar = this;
                }
                if ((4793491 & i7) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar2.t0(i7 & 1, z2)) {
                    wceVar2.y0();
                    if ((i4 & 1) != 0) {
                        if (i20 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        uhyVar3 = new uhy(5);
                        i15 = i7 & (-897);
                        yiyVar3 = siy.Size200;
                        if (i8 != 0) {
                            i9 = Integer.MAX_VALUE;
                        }
                        o7lVar4 = o7lVar3;
                        if (i11 != 0) {
                            i16 = i9;
                            i17 = 1;
                            uhyVar4 = uhyVar3;
                        } else {
                            uhyVar4 = uhyVar3;
                            i16 = i9;
                            i17 = i12;
                        }
                    } else {
                        if (i20 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        uhyVar3 = new uhy(5);
                        i15 = i7 & (-897);
                        yiyVar3 = siy.Size200;
                        if (i8 != 0) {
                            i9 = Integer.MAX_VALUE;
                        }
                        o7lVar4 = o7lVar3;
                        if (i11 != 0) {
                            i16 = i9;
                            i17 = 1;
                            uhyVar4 = uhyVar3;
                        } else {
                            uhyVar4 = uhyVar3;
                            i16 = i9;
                            i17 = i12;
                        }
                    }
                    wceVar2.x();
                    mx8 mx8Var6 = zfx.a;
                    wce wceVar12 = wceVar2;
                    egcVar.k(cpyVar, yiyVar3, o7lVar4, uhyVar4, l29.d, n29.d, null, null, false, function0, i16, i17, wceVar12, (i15 & 14) | ((i15 >> 6) & SyslogConstants.LOG_ALERT) | ((i15 << 3) & 896) | ((i15 << 15) & 1879048192), (i15 >> 15) & 1022, 448);
                    yiyVar2 = yiyVar3;
                    o7lVar2 = o7lVar4;
                    uhyVar2 = uhyVar4;
                    i14 = i16;
                    i12 = i17;
                    wceVar = wceVar12;
                } else {
                    wce wceVar13 = wceVar2;
                    wceVar13.w0();
                    uhyVar2 = uhyVar;
                    i14 = i9;
                    yiyVar2 = yiyVar;
                    wceVar = wceVar13;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: jdi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.t(cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i14, i12, (rk5) obj, p45.i0(i4 | 1), i5);
                            return Unit.a;
                        }
                    };
                }
            }
            i7 |= 1572864;
            i12 = i3;
            if ((12582912 & i4) == 0) {
                egcVar2 = this;
                if (wceVar2.h(egcVar2)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i7 |= i18;
                egcVar = egcVar2;
            } else {
                egcVar = this;
            }
            if ((4793491 & i7) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar2.t0(i7 & 1, z2)) {
                wceVar2.y0();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    uhyVar3 = new uhy(5);
                    i15 = i7 & (-897);
                    yiyVar3 = siy.Size200;
                    if (i8 != 0) {
                        i9 = Integer.MAX_VALUE;
                    }
                    o7lVar4 = o7lVar3;
                    if (i11 != 0) {
                        i16 = i9;
                        i17 = 1;
                        uhyVar4 = uhyVar3;
                    } else {
                        uhyVar4 = uhyVar3;
                        i16 = i9;
                        i17 = i12;
                    }
                } else {
                    if (i20 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    uhyVar3 = new uhy(5);
                    i15 = i7 & (-897);
                    yiyVar3 = siy.Size200;
                    if (i8 != 0) {
                        i9 = Integer.MAX_VALUE;
                    }
                    o7lVar4 = o7lVar3;
                    if (i11 != 0) {
                        i16 = i9;
                        i17 = 1;
                        uhyVar4 = uhyVar3;
                    } else {
                        uhyVar4 = uhyVar3;
                        i16 = i9;
                        i17 = i12;
                    }
                }
                wceVar2.x();
                mx8 mx8Var7 = zfx.a;
                wce wceVar14 = wceVar2;
                egcVar.k(cpyVar, yiyVar3, o7lVar4, uhyVar4, l29.d, n29.d, null, null, false, function0, i16, i17, wceVar14, (i15 & 14) | ((i15 >> 6) & SyslogConstants.LOG_ALERT) | ((i15 << 3) & 896) | ((i15 << 15) & 1879048192), (i15 >> 15) & 1022, 448);
                yiyVar2 = yiyVar3;
                o7lVar2 = o7lVar4;
                uhyVar2 = uhyVar4;
                i14 = i16;
                i12 = i17;
                wceVar = wceVar14;
            } else {
                wce wceVar15 = wceVar2;
                wceVar15.w0();
                uhyVar2 = uhyVar;
                i14 = i9;
                yiyVar2 = yiyVar;
                wceVar = wceVar15;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: jdi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.t(cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i14, i12, (rk5) obj, p45.i0(i4 | 1), i5);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 196608;
        i9 = i2;
        i11 = i5 & 64;
        if (i11 != 0) {
            if ((1572864 & i4) == 0) {
                i12 = i3;
                if (wceVar2.f(i12)) {
                    i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i13 = 524288;
                }
                i7 |= i13;
            }
            if ((12582912 & i4) == 0) {
                egcVar2 = this;
                if (wceVar2.h(egcVar2)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i7 |= i18;
                egcVar = egcVar2;
            } else {
                egcVar = this;
            }
            if ((4793491 & i7) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar2.t0(i7 & 1, z2)) {
                wceVar2.y0();
                if ((i4 & 1) != 0) {
                    if (i20 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    uhyVar3 = new uhy(5);
                    i15 = i7 & (-897);
                    yiyVar3 = siy.Size200;
                    if (i8 != 0) {
                        i9 = Integer.MAX_VALUE;
                    }
                    o7lVar4 = o7lVar3;
                    if (i11 != 0) {
                        i16 = i9;
                        i17 = 1;
                        uhyVar4 = uhyVar3;
                    } else {
                        uhyVar4 = uhyVar3;
                        i16 = i9;
                        i17 = i12;
                    }
                } else {
                    if (i20 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    uhyVar3 = new uhy(5);
                    i15 = i7 & (-897);
                    yiyVar3 = siy.Size200;
                    if (i8 != 0) {
                        i9 = Integer.MAX_VALUE;
                    }
                    o7lVar4 = o7lVar3;
                    if (i11 != 0) {
                        i16 = i9;
                        i17 = 1;
                        uhyVar4 = uhyVar3;
                    } else {
                        uhyVar4 = uhyVar3;
                        i16 = i9;
                        i17 = i12;
                    }
                }
                wceVar2.x();
                mx8 mx8Var8 = zfx.a;
                wce wceVar16 = wceVar2;
                egcVar.k(cpyVar, yiyVar3, o7lVar4, uhyVar4, l29.d, n29.d, null, null, false, function0, i16, i17, wceVar16, (i15 & 14) | ((i15 >> 6) & SyslogConstants.LOG_ALERT) | ((i15 << 3) & 896) | ((i15 << 15) & 1879048192), (i15 >> 15) & 1022, 448);
                yiyVar2 = yiyVar3;
                o7lVar2 = o7lVar4;
                uhyVar2 = uhyVar4;
                i14 = i16;
                i12 = i17;
                wceVar = wceVar16;
            } else {
                wce wceVar17 = wceVar2;
                wceVar17.w0();
                uhyVar2 = uhyVar;
                i14 = i9;
                yiyVar2 = yiyVar;
                wceVar = wceVar17;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: jdi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.t(cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i14, i12, (rk5) obj, p45.i0(i4 | 1), i5);
                        return Unit.a;
                    }
                };
            }
        }
        i7 |= 1572864;
        i12 = i3;
        if ((12582912 & i4) == 0) {
            egcVar2 = this;
            if (wceVar2.h(egcVar2)) {
                i18 = 8388608;
            } else {
                i18 = 4194304;
            }
            i7 |= i18;
            egcVar = egcVar2;
        } else {
            egcVar = this;
        }
        if ((4793491 & i7) != 4793490) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar2.t0(i7 & 1, z2)) {
            wceVar2.y0();
            if ((i4 & 1) != 0) {
                if (i20 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                uhyVar3 = new uhy(5);
                i15 = i7 & (-897);
                yiyVar3 = siy.Size200;
                if (i8 != 0) {
                    i9 = Integer.MAX_VALUE;
                }
                o7lVar4 = o7lVar3;
                if (i11 != 0) {
                    i16 = i9;
                    i17 = 1;
                    uhyVar4 = uhyVar3;
                } else {
                    uhyVar4 = uhyVar3;
                    i16 = i9;
                    i17 = i12;
                }
            } else {
                if (i20 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                uhyVar3 = new uhy(5);
                i15 = i7 & (-897);
                yiyVar3 = siy.Size200;
                if (i8 != 0) {
                    i9 = Integer.MAX_VALUE;
                }
                o7lVar4 = o7lVar3;
                if (i11 != 0) {
                    i16 = i9;
                    i17 = 1;
                    uhyVar4 = uhyVar3;
                } else {
                    uhyVar4 = uhyVar3;
                    i16 = i9;
                    i17 = i12;
                }
            }
            wceVar2.x();
            mx8 mx8Var9 = zfx.a;
            wce wceVar18 = wceVar2;
            egcVar.k(cpyVar, yiyVar3, o7lVar4, uhyVar4, l29.d, n29.d, null, null, false, function0, i16, i17, wceVar18, (i15 & 14) | ((i15 >> 6) & SyslogConstants.LOG_ALERT) | ((i15 << 3) & 896) | ((i15 << 15) & 1879048192), (i15 >> 15) & 1022, 448);
            yiyVar2 = yiyVar3;
            o7lVar2 = o7lVar4;
            uhyVar2 = uhyVar4;
            i14 = i16;
            i12 = i17;
            wceVar = wceVar18;
        } else {
            wce wceVar19 = wceVar2;
            wceVar19.w0();
            uhyVar2 = uhyVar;
            i14 = i9;
            yiyVar2 = yiyVar;
            wceVar = wceVar19;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: jdi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.t(cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i14, i12, (rk5) obj, p45.i0(i4 | 1), i5);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x0104  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public void u(cpy cpyVar, o7l o7lVar, uhy uhyVar, yiy yiyVar, Function0 function0, int i2, int i3, rk5 rk5Var, int i4, int i5) {
        int i6;
        o7l o7lVar2;
        int i7;
        int i8;
        boolean z2;
        wce wceVar;
        uhy uhyVar2;
        yiy yiyVar2;
        int i9;
        int i10;
        f6s f6sVarE;
        o7l o7lVar3;
        int i11;
        o7l o7lVar4;
        uhy uhyVar3;
        yiy yiyVar3;
        int i12;
        int i13;
        int i14;
        int i15;
        cpyVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1578521701);
        if ((i4 & 6) == 0) {
            i6 = (wceVar2.h(cpyVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i16 = i5 & 2;
        if (i16 == 0) {
            if ((i4 & 48) == 0) {
                o7lVar2 = o7lVar;
                i6 |= wceVar2.h(o7lVar2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                i6 |= 128;
            }
            i7 = i6 | 3072;
            if ((i4 & 24576) == 0) {
                if (wceVar2.j(function0)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i7 |= i15;
            }
            i8 = i7 | 1769472;
            if ((12582912 & i4) == 0) {
                if (wceVar2.h(this)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i8 |= i14;
            }
            if ((4793491 & i8) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar2.t0(i8 & 1, z2)) {
                wceVar2.y0();
                if ((i4 & 1) != 0 || wceVar2.R()) {
                    if (i16 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    i11 = i8 & (-897);
                    o7lVar4 = o7lVar3;
                    uhyVar3 = new uhy(5);
                    yiyVar3 = siy.Size100;
                    i12 = Integer.MAX_VALUE;
                    i13 = 1;
                } else {
                    wceVar2.w0();
                    i11 = i8 & (-897);
                    uhyVar3 = uhyVar;
                    yiyVar3 = yiyVar;
                    i12 = i2;
                    i13 = i3;
                    o7lVar4 = o7lVar2;
                }
                wceVar2.x();
                mx8 mx8Var = zfx.a;
                wceVar = wceVar2;
                k(cpyVar, yiyVar3, o7lVar4, uhyVar3, l29.d, n29.d, null, null, false, function0, i12, i13, wceVar, (i11 & 14) | ((i11 >> 6) & SyslogConstants.LOG_ALERT) | ((i11 << 3) & 896) | ((i11 << 15) & 1879048192), (i11 >> 15) & 1022, 448);
                yiyVar2 = yiyVar3;
                o7lVar2 = o7lVar4;
                uhyVar2 = uhyVar3;
                i9 = i12;
                i10 = i13;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                uhyVar2 = uhyVar;
                yiyVar2 = yiyVar;
                i9 = i2;
                i10 = i3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new kdi(this, cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i9, i10, i4, i5, (byte) 1);
            }
        }
        i6 |= 48;
        o7lVar2 = o7lVar;
        if ((i4 & 384) == 0) {
            i6 |= 128;
        }
        i7 = i6 | 3072;
        if ((i4 & 24576) == 0) {
            if (wceVar2.j(function0)) {
                i15 = 16384;
            } else {
                i15 = 8192;
            }
            i7 |= i15;
        }
        i8 = i7 | 1769472;
        if ((12582912 & i4) == 0) {
            if (wceVar2.h(this)) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i8 |= i14;
        }
        if ((4793491 & i8) != 4793490) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar2.t0(i8 & 1, z2)) {
            wceVar2.y0();
            if ((i4 & 1) != 0) {
                if (i16 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                i11 = i8 & (-897);
                o7lVar4 = o7lVar3;
                uhyVar3 = new uhy(5);
                yiyVar3 = siy.Size100;
                i12 = Integer.MAX_VALUE;
                i13 = 1;
            } else {
                if (i16 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                i11 = i8 & (-897);
                o7lVar4 = o7lVar3;
                uhyVar3 = new uhy(5);
                yiyVar3 = siy.Size100;
                i12 = Integer.MAX_VALUE;
                i13 = 1;
            }
            wceVar2.x();
            mx8 mx8Var2 = zfx.a;
            wceVar = wceVar2;
            k(cpyVar, yiyVar3, o7lVar4, uhyVar3, l29.d, n29.d, null, null, false, function0, i12, i13, wceVar, (i11 & 14) | ((i11 >> 6) & SyslogConstants.LOG_ALERT) | ((i11 << 3) & 896) | ((i11 << 15) & 1879048192), (i11 >> 15) & 1022, 448);
            yiyVar2 = yiyVar3;
            o7lVar2 = o7lVar4;
            uhyVar2 = uhyVar3;
            i9 = i12;
            i10 = i13;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            uhyVar2 = uhyVar;
            yiyVar2 = yiyVar;
            i9 = i2;
            i10 = i3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kdi(this, cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i9, i10, i4, i5, (byte) 1);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void v(o7l o7lVar, ufx ufxVar, float f2, Function0 function0, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-223397896);
        int i3 = i2 | 6 | (wceVar.h(ufxVar) ? 32 : 16) | (wceVar.e(f2) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                o7lVar2 = l7l.b;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
            }
            wceVar.x();
            String strResolve = l8.BottomSheet.resolve(wceVar, 6);
            String strResolve2 = l8.BottomSheetDismissAction.resolve(wceVar, 6);
            o7l o7lVarD = phw.d(o7lVar2, 1.0f);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar);
            }
            o7l o7lVarN = yg8.n(a930.k(androidx.compose.foundation.b.b(o7lVarD, (lgl) objO0, null, false, strResolve2, null, function0, 20), f2), ufxVar.a(wceVar, (i3 >> 3) & 14).a, bb20.k);
            boolean zH = wceVar.h(strResolve);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new nln(strResolve, (byte) 19);
                wceVar.R0(objO1);
            }
            rj3.a(yhv.c(o7lVarN, false, (Function1) objO1), wceVar, 0);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qqi(this, o7lVar2, ufxVar, f2, function0, i2);
        }
    }

    public void w(cpy cpyVar, uhy uhyVar, yiy yiyVar, Function0 function0, int i2, int i3, rk5 rk5Var, int i4) {
        uhy uhyVar2;
        yiy yiyVar2;
        int i5;
        int i6;
        int i7;
        yiy yiyVar3;
        int i8;
        int i9;
        cpyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-878336301);
        int i10 = i4 | (wceVar.h(cpyVar) ? 4 : 2) | 3200 | (wceVar.j(function0) ? 16384 : 8192) | 1769472 | (wceVar.h(this) ? 8388608 : 4194304);
        if (wceVar.t0(i10 & 1, (4793491 & i10) != 4793490)) {
            wceVar.y0();
            if ((i4 & 1) == 0 || wceVar.R()) {
                uhy uhyVar3 = new uhy(5);
                i7 = i10 & (-897);
                yiyVar3 = siy.Size200;
                i8 = 1;
                i9 = Integer.MAX_VALUE;
                uhyVar2 = uhyVar3;
            } else {
                wceVar.w0();
                i7 = i10 & (-897);
                uhyVar2 = uhyVar;
                yiyVar3 = yiyVar;
                i9 = i2;
                i8 = i3;
            }
            wceVar.x();
            mx8 mx8Var = zfx.a;
            k(cpyVar, yiyVar3, l7l.b, uhyVar2, o29.d, p29.d, null, null, false, function0, i9, i8, wceVar, (i7 & 14) | 432 | ((i7 << 15) & 1879048192), (i7 >> 15) & 1022, 448);
            yiyVar2 = yiyVar3;
            i5 = i9;
            i6 = i8;
        } else {
            wceVar.w0();
            uhyVar2 = uhyVar;
            yiyVar2 = yiyVar;
            i5 = i2;
            i6 = i3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq(this, cpyVar, uhyVar2, yiyVar2, function0, i5, i6, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x010b  */
    /* JADX WARN: Code duplicated, block: B:73:0x011d  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public void x(cpy cpyVar, o7l o7lVar, uhy uhyVar, yiy yiyVar, Function0 function0, int i2, int i3, rk5 rk5Var, int i4, int i5) {
        int i6;
        o7l o7lVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2;
        wce wceVar;
        uhy uhyVar2;
        int i12;
        int i13;
        yiy yiyVar2;
        f6s f6sVarE;
        o7l o7lVar3;
        int i14;
        o7l o7lVar4;
        uhy uhyVar3;
        int i15;
        yiy yiyVar3;
        int i16;
        int i17;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-418992243);
        if ((i4 & 6) == 0) {
            i6 = (wceVar2.h(cpyVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i18 = i5 & 2;
        if (i18 == 0) {
            if ((i4 & 48) == 0) {
                o7lVar2 = o7lVar;
                i6 |= wceVar2.h(o7lVar2) ? 32 : 16;
            }
            if ((i4 & 384) == 0) {
                i6 |= 128;
            }
            i7 = i6 | 3072;
            if ((i4 & 24576) == 0) {
                if (wceVar2.j(function0)) {
                    i17 = 16384;
                } else {
                    i17 = 8192;
                }
                i7 |= i17;
            }
            i8 = i5 & 32;
            if (i8 != 0) {
                if ((196608 & i4) == 0) {
                    i9 = i2;
                    if (wceVar2.f(i9)) {
                        i10 = 131072;
                    } else {
                        i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i7 |= i10;
                }
                i11 = i7 | 1572864;
                if ((12582912 & i4) == 0) {
                    if (wceVar2.h(this)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i11 |= i16;
                }
                if ((4793491 & i11) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar2.t0(i11 & 1, z2)) {
                    wceVar2.y0();
                    if ((i4 & 1) != 0 || wceVar2.R()) {
                        if (i18 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        uhy uhyVar4 = new uhy(5);
                        i14 = i11 & (-897);
                        yiy yiyVar4 = siy.Size100;
                        if (i8 != 0) {
                            i9 = Integer.MAX_VALUE;
                        }
                        o7lVar4 = o7lVar3;
                        uhyVar3 = uhyVar4;
                        i15 = 1;
                        yiyVar3 = yiyVar4;
                    } else {
                        wceVar2.w0();
                        i14 = i11 & (-897);
                        uhyVar3 = uhyVar;
                        yiyVar3 = yiyVar;
                        i15 = i3;
                        o7lVar4 = o7lVar2;
                    }
                    int i19 = i9;
                    wceVar2.x();
                    mx8 mx8Var = zfx.a;
                    wceVar = wceVar2;
                    k(cpyVar, yiyVar3, o7lVar4, uhyVar3, o29.d, p29.d, null, null, false, function0, i19, i15, wceVar, (i14 & 14) | ((i14 >> 6) & SyslogConstants.LOG_ALERT) | ((i14 << 3) & 896) | ((i14 << 15) & 1879048192), (i14 >> 15) & 1022, 448);
                    yiyVar2 = yiyVar3;
                    o7lVar2 = o7lVar4;
                    uhyVar2 = uhyVar3;
                    i13 = i19;
                    i12 = i15;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    uhyVar2 = uhyVar;
                    i12 = i3;
                    i13 = i9;
                    yiyVar2 = yiyVar;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new kdi(this, cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i13, i12, i4, i5, (byte) 0);
                }
            }
            i7 |= 196608;
            i9 = i2;
            i11 = i7 | 1572864;
            if ((12582912 & i4) == 0) {
                if (wceVar2.h(this)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i11 |= i16;
            }
            if ((4793491 & i11) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar2.t0(i11 & 1, z2)) {
                wceVar2.y0();
                if ((i4 & 1) != 0) {
                    if (i18 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    uhy uhyVar5 = new uhy(5);
                    i14 = i11 & (-897);
                    yiy yiyVar5 = siy.Size100;
                    if (i8 != 0) {
                        i9 = Integer.MAX_VALUE;
                    }
                    o7lVar4 = o7lVar3;
                    uhyVar3 = uhyVar5;
                    i15 = 1;
                    yiyVar3 = yiyVar5;
                } else {
                    if (i18 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    uhy uhyVar6 = new uhy(5);
                    i14 = i11 & (-897);
                    yiy yiyVar6 = siy.Size100;
                    if (i8 != 0) {
                        i9 = Integer.MAX_VALUE;
                    }
                    o7lVar4 = o7lVar3;
                    uhyVar3 = uhyVar6;
                    i15 = 1;
                    yiyVar3 = yiyVar6;
                }
                int i110 = i9;
                wceVar2.x();
                mx8 mx8Var2 = zfx.a;
                wceVar = wceVar2;
                k(cpyVar, yiyVar3, o7lVar4, uhyVar3, o29.d, p29.d, null, null, false, function0, i110, i15, wceVar, (i14 & 14) | ((i14 >> 6) & SyslogConstants.LOG_ALERT) | ((i14 << 3) & 896) | ((i14 << 15) & 1879048192), (i14 >> 15) & 1022, 448);
                yiyVar2 = yiyVar3;
                o7lVar2 = o7lVar4;
                uhyVar2 = uhyVar3;
                i13 = i110;
                i12 = i15;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                uhyVar2 = uhyVar;
                i12 = i3;
                i13 = i9;
                yiyVar2 = yiyVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new kdi(this, cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i13, i12, i4, i5, (byte) 0);
            }
        }
        i6 |= 48;
        o7lVar2 = o7lVar;
        if ((i4 & 384) == 0) {
            i6 |= 128;
        }
        i7 = i6 | 3072;
        if ((i4 & 24576) == 0) {
            if (wceVar2.j(function0)) {
                i17 = 16384;
            } else {
                i17 = 8192;
            }
            i7 |= i17;
        }
        i8 = i5 & 32;
        if (i8 != 0) {
            if ((196608 & i4) == 0) {
                i9 = i2;
                if (wceVar2.f(i9)) {
                    i10 = 131072;
                } else {
                    i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i7 |= i10;
            }
            i11 = i7 | 1572864;
            if ((12582912 & i4) == 0) {
                if (wceVar2.h(this)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i11 |= i16;
            }
            if ((4793491 & i11) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar2.t0(i11 & 1, z2)) {
                wceVar2.y0();
                if ((i4 & 1) != 0) {
                    if (i18 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    uhy uhyVar7 = new uhy(5);
                    i14 = i11 & (-897);
                    yiy yiyVar7 = siy.Size100;
                    if (i8 != 0) {
                        i9 = Integer.MAX_VALUE;
                    }
                    o7lVar4 = o7lVar3;
                    uhyVar3 = uhyVar7;
                    i15 = 1;
                    yiyVar3 = yiyVar7;
                } else {
                    if (i18 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    uhy uhyVar8 = new uhy(5);
                    i14 = i11 & (-897);
                    yiy yiyVar8 = siy.Size100;
                    if (i8 != 0) {
                        i9 = Integer.MAX_VALUE;
                    }
                    o7lVar4 = o7lVar3;
                    uhyVar3 = uhyVar8;
                    i15 = 1;
                    yiyVar3 = yiyVar8;
                }
                int i111 = i9;
                wceVar2.x();
                mx8 mx8Var3 = zfx.a;
                wceVar = wceVar2;
                k(cpyVar, yiyVar3, o7lVar4, uhyVar3, o29.d, p29.d, null, null, false, function0, i111, i15, wceVar, (i14 & 14) | ((i14 >> 6) & SyslogConstants.LOG_ALERT) | ((i14 << 3) & 896) | ((i14 << 15) & 1879048192), (i14 >> 15) & 1022, 448);
                yiyVar2 = yiyVar3;
                o7lVar2 = o7lVar4;
                uhyVar2 = uhyVar3;
                i13 = i111;
                i12 = i15;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                uhyVar2 = uhyVar;
                i12 = i3;
                i13 = i9;
                yiyVar2 = yiyVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new kdi(this, cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i13, i12, i4, i5, (byte) 0);
            }
        }
        i7 |= 196608;
        i9 = i2;
        i11 = i7 | 1572864;
        if ((12582912 & i4) == 0) {
            if (wceVar2.h(this)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i11 |= i16;
        }
        if ((4793491 & i11) != 4793490) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar2.t0(i11 & 1, z2)) {
            wceVar2.y0();
            if ((i4 & 1) != 0) {
                if (i18 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                uhy uhyVar9 = new uhy(5);
                i14 = i11 & (-897);
                yiy yiyVar9 = siy.Size100;
                if (i8 != 0) {
                    i9 = Integer.MAX_VALUE;
                }
                o7lVar4 = o7lVar3;
                uhyVar3 = uhyVar9;
                i15 = 1;
                yiyVar3 = yiyVar9;
            } else {
                if (i18 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                uhy uhyVar10 = new uhy(5);
                i14 = i11 & (-897);
                yiy yiyVar10 = siy.Size100;
                if (i8 != 0) {
                    i9 = Integer.MAX_VALUE;
                }
                o7lVar4 = o7lVar3;
                uhyVar3 = uhyVar10;
                i15 = 1;
                yiyVar3 = yiyVar10;
            }
            int i112 = i9;
            wceVar2.x();
            mx8 mx8Var4 = zfx.a;
            wceVar = wceVar2;
            k(cpyVar, yiyVar3, o7lVar4, uhyVar3, o29.d, p29.d, null, null, false, function0, i112, i15, wceVar, (i14 & 14) | ((i14 >> 6) & SyslogConstants.LOG_ALERT) | ((i14 << 3) & 896) | ((i14 << 15) & 1879048192), (i14 >> 15) & 1022, 448);
            yiyVar2 = yiyVar3;
            o7lVar2 = o7lVar4;
            uhyVar2 = uhyVar3;
            i13 = i112;
            i12 = i15;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            uhyVar2 = uhyVar;
            i12 = i3;
            i13 = i9;
            yiyVar2 = yiyVar;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kdi(this, cpyVar, o7lVar2, uhyVar2, yiyVar2, function0, i13, i12, i4, i5, (byte) 0);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void y(final cpy cpyVar, final Function0 function0, o7l o7lVar, final jk6 jk6Var, final ik6 ik6Var, final ik6 ik6Var2, final x8g x8gVar, final Function2 function2, final x8g x8gVar2, Function2 function3, final float f2, final float f3, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        int i5;
        final o7l o7lVar2;
        final Function2 function4;
        l7l l7lVar;
        o7l o7lVarM;
        boolean z2;
        o7l o7lVarN;
        wa1 wa1Var;
        boolean z3;
        boolean z4;
        Function2 function5;
        Function2 function6 = function3;
        cpyVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1793730696);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(cpyVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.j(function0) ? 32 : 16;
        }
        int i6 = i4 | 384;
        if ((i2 & 3072) == 0) {
            i6 |= wceVar.f(jk6Var.ordinal()) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i6 |= wceVar.f(ik6Var == null ? -1 : ik6Var.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i6 |= wceVar.f(ik6Var2 != null ? ik6Var2.ordinal() : -1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i6 |= wceVar.h(x8gVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i6 |= wceVar.j(function2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i6 |= wceVar.h(x8gVar2) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i6 |= wceVar.h(null) ? 536870912 : 268435456;
        }
        int i7 = i6;
        if ((i3 & 6) == 0) {
            i5 = (wceVar.j(function6) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar.e(f2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar.e(f3) ? 256 : 128;
        }
        if (wceVar.t0(i7 & 1, ((i7 & 306783379) == 306783378 && (i5 & 147) == 146) ? false : true)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = u.d(wceVar);
            }
            lgl lglVar = (lgl) objO0;
            uhl uhlVarT = jq6.t(lglVar, wceVar, 6);
            uhl uhlVarO = e78.o(lglVar, wceVar);
            zfx.b.getClass();
            float f4 = y29.C;
            j42 j42Var = new j42(f4, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            wceVar.F0(-1493243880);
            wceVar.F0(-1493263322);
            jk6 jk6Var2 = jk6.Disabled;
            l7l l7lVar2 = l7l.b;
            if (jk6Var != jk6Var2) {
                o7lVarM = androidx.compose.foundation.b.b(l7lVar2, lglVar, null, false, null, new put(6), new kk6(function0, (byte) 0), 12);
                l7lVar = l7lVar2;
            } else {
                l7lVar = l7lVar2;
                o7lVarM = l7lVar;
            }
            if (((Boolean) uhlVarT.getValue()).booleanValue()) {
                wceVar.F0(1008537754);
                o7lVarM = uq50.m(o7lVarM, 1.0f, l29.d.d(wceVar), nk6.c);
                z2 = false;
                wceVar.w(false);
            } else {
                wceVar.F0(1008465400);
                z2 = false;
                wceVar.w(false);
            }
            wceVar.w(z2);
            if (((Boolean) uhlVarO.getValue()).booleanValue()) {
                wceVar.F0(1093118712);
                o7lVarN = yg8.n(o7lVarM, qy8.d.d(wceVar), nk6.c);
                wceVar.w(z2);
            } else {
                wceVar.F0(1093372509);
                o7lVarN = yg8.n(o7lVarM, py8.d.d(wceVar), bb20.k);
                wceVar.w(z2);
            }
            wceVar.w(z2);
            o7l o7lVarF0 = ut3.F0(o7lVarN, f4);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var2 = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var2);
            wa1 wa1Var3 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var4 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var4);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var5 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var5);
            qa0 qa0Var2 = qa0Var;
            egc egcVar = k;
            if (function2 != null) {
                wceVar.F0(-893164807);
                function2.invoke(wceVar, Integer.valueOf((i7 >> 21) & 14));
                wceVar.w(false);
                Unit unit = Unit.a;
                qa0Var2 = qa0Var2;
                wa1Var4 = wa1Var4;
                vuhVar = vuhVar;
                wa1Var2 = wa1Var2;
                wa1Var = wa1Var5;
                z3 = false;
                i5 = i5;
            } else {
                wceVar.F0(-893071218);
                if (x8gVar == null) {
                    wceVar.F0(-893071219);
                    wceVar.w(false);
                    wa1Var = wa1Var5;
                    z3 = false;
                } else {
                    wceVar.F0(-893071218);
                    wa1Var = wa1Var5;
                    z3 = false;
                    egcVar.p(x8gVar, ik6Var, jk6Var, null, wceVar, ((i7 >> 9) & SyslogConstants.LOG_ALERT) | 24576 | ((i7 >> 3) & 896));
                    Unit unit2 = Unit.a;
                    wceVar.w(false);
                }
                wceVar.w(z3);
            }
            egcVar.B(cpyVar, jk6Var.getLeadingTextColor(), new uvh(1.0f, true), null, wceVar, (i7 & 14) | 24576, 8);
            ka3 ka3Var = jy9.h;
            o7l o7lVarR = phw.r(l7lVar, f2);
            mok mokVarC = rj3.c(ka3Var, z3);
            wa1 wa1Var6 = wa1Var4;
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarR);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var2);
            h7z.f(wceVar, q2qVarP2, wa1Var3);
            u.A(iHashCode2, wceVar, wa1Var6, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF2, wa1Var);
            wceVar.F0(1538037185);
            wceVar.w(false);
            wceVar.w(true);
            o7l o7lVarR2 = phw.r(l7lVar, f3);
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarR2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var2);
            h7z.f(wceVar, q2qVarP3, wa1Var3);
            u.A(iHashCode3, wceVar, wa1Var6, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF3, wa1Var);
            if (x8gVar2 == null) {
                wceVar.F0(1531412307);
                z4 = false;
                wceVar.w(false);
            } else {
                wceVar.F0(1531412308);
                egcVar.p(x8gVar2, ik6Var2, jk6Var, null, wceVar, ((i7 >> 24) & 14) | 24576 | ((i7 >> 12) & SyslogConstants.LOG_ALERT) | ((i7 >> 3) & 896));
                Unit unit3 = Unit.a;
                z4 = false;
                wceVar.w(false);
            }
            wceVar.w(true);
            if (function3 == null) {
                wceVar.F0(-892188091);
                wceVar.w(z4);
                function5 = function3;
            } else {
                wceVar.F0(1079598396);
                Function2 function7 = function3;
                function7.invoke(wceVar, Integer.valueOf(i5 & 14));
                wceVar.w(z4);
                Unit unit4 = Unit.a;
                function5 = function7;
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
            function4 = function5;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            function4 = function6;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: hk6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    int iI1 = p45.i0(i3);
                    this.b.y(cpyVar, function0, o7lVar2, jk6Var, ik6Var, ik6Var2, x8gVar, function2, x8gVar2, function4, f2, f3, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ed A[PHI: r8
  0x02ed: PHI (r8v28 java.util.Map) = (r8v26 java.util.Map), (r8v29 java.util.Map) binds: [B:99:0x02eb, B:95:0x02e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:101:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:104:0x02f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:109:0x034a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0362  */
    /* JADX WARN: Code duplicated, block: B:113:0x0384 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x0386  */
    /* JADX WARN: Code duplicated, block: B:116:0x039c  */
    /* JADX WARN: Code duplicated, block: B:121:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:123:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:129:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:131:0x03db  */
    /* JADX WARN: Code duplicated, block: B:137:0x03e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:147:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x0344 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x02d4 A[PHI: r3
  0x02d4: PHI (r3v18 s6w) = (r3v16 s6w), (r3v19 s6w) binds: [B:89:0x02d2, B:85:0x02cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x02de  */
    /* JADX WARN: Code duplicated, block: B:97:0x02e7  */
    /* JADX WARN: Multi-variable type inference failed */
    public void z(final o7l o7lVar, final float f2, Map map, final e21 e21Var, final lgl lglVar, s6w s6wVar, s6w s6wVar2, final ufx ufxVar, final jxs jxsVar, gh5 gh5Var, rk5 rk5Var, final int i2) {
        final gh5 gh5Var2;
        s6w s6wVar3;
        s6w s6wVar4;
        Map map2;
        boolean z2;
        lgl lglVar2;
        e21 e21Var2;
        byte b2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objO0;
        Function1 function1;
        ArrayList arrayList;
        boolean z6;
        Object objO1;
        f7w f7wVar;
        u6w u6wVar;
        r47 r47Var;
        boolean zH;
        Object objO2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1390357772);
        int i3 = i2 | (wceVar.h(o7lVar) ? 4 : 2) | (wceVar.e(f2) ? 32 : 16) | (wceVar.h(map) ? 256 : 128) | (wceVar.j(s6wVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(s6wVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.h(ufxVar) ? 8388608 : 4194304) | (wceVar.h(jxsVar) ? 67108864 : 33554432) | (wceVar.j(gh5Var) ? 536870912 : 268435456);
        if (wceVar.t0(i3 & 1, (306783379 & i3) != 306783378)) {
            r5w r5wVarG = s6wVar.g();
            f7w f7wVar2 = r5wVarG.a;
            f7w f7wVar3 = r5wVarG.b;
            h7w h7wVar = h7w.h;
            h7w h7wVar2 = (h7w) map.getOrDefault(f7wVar2, h7wVar);
            h7w h7wVar3 = (h7w) map.getOrDefault(f7wVar3, h7wVar);
            float fD = s6wVar.d();
            h7w h7wVar4 = (h7w) map.getOrDefault(f7wVar3, h7wVar);
            h7w h7wVar5 = (h7w) map.getOrDefault(f7wVar2, h7wVar);
            boolean z7 = h7wVar4.g;
            float f3 = h7wVar4.f;
            float f4 = h7wVar4.d;
            float f5 = h7wVar4.b;
            float f6 = h7wVar4.a;
            q5w q5wVar = z7 ? new q5w(p45.V(h7wVar5.a, f6, fD), p45.V(h7wVar5.b, f5, fD), p45.V(h7wVar5.d, f4, fD), p45.V(h7wVar5.f, f3, fD)) : new q5w(f6, p45.V(h7wVar5.b, f5, fD), p45.V(h7wVar5.d, f4, fD), p45.V(h7wVar5.f, f3, fD));
            float fB = 2.0f * gmk.b(ln1.r0(q5wVar.b, wceVar) / 2.0f);
            float fA = h7wVar2.c.a(s6wVar.e(), wceVar);
            float fA2 = h7wVar3.c.a(s6wVar.e(), wceVar);
            Object objO3 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO3 == pk5Var) {
                objO3 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO3);
            }
            uhl uhlVar = (uhl) objO3;
            if (f7wVar2 != f7wVar3) {
                uhlVar.setValue(Boolean.TRUE);
            }
            if (((Boolean) uhlVar.getValue()).booleanValue() && fA == s6wVar.e() && fA2 == s6wVar.e()) {
                s6wVar.b.invoke();
            }
            if (jxsVar == null) {
                wceVar.F0(-513859762);
                z2 = false;
                wceVar.w(false);
                lglVar2 = lglVar;
            } else {
                z2 = false;
                wceVar.F0(-513859761);
                els elsVar = new els();
                isg.f(Unit.a, new f3b(elsVar, (byte) 3), wceVar);
                lglVar2 = lglVar;
                isg.k(wceVar, lglVar2, new wxo(lglVar2, s6wVar2, jxsVar, elsVar, (Continuation) null, HttpConstants.CR));
                wceVar.w(false);
            }
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                e21Var2 = e21Var;
                b2 = 1;
                objO4 = new h4l(e21Var2, b2);
                wceVar.R0(objO4);
            } else {
                e21Var2 = e21Var;
                b2 = 1;
            }
            o7l o7lVarV = j62.v(hzg.i(ln1.o0(o7lVar, (Function1) objO4), pwt.d(fB, fB, 0.0f, 0.0f, 12)), e21Var2, lbo.Vertical, e21Var2.d().c > b2 ? b2 : z2, lglVar2, null, 48);
            mok mokVarC = rj3.c(jy9.c, z2);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarV);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            int i4 = i3 >> 3;
            float fR0 = ln1.r0(f2, wceVar);
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(phw.e(phw.g(l7lVar, fR0), 1.0f), ufxVar.a(wceVar, (i3 >> 21) & 14).a, bb20.k);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            if (h7wVar2.e) {
                wceVar.F0(-874839824);
                o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, v6w.a, 0.0f, v6w.b, 5);
                float f7 = q5wVar.c;
                boolean zE = wceVar.e(f7);
                Object objO5 = wceVar.o0();
                if (zE || objO5 == pk5Var) {
                    objO5 = new x48(f7, (byte) 10);
                    wceVar.R0(objO5);
                }
                o7l o7lVarZ = ln1.Z(o7lVarJ0, (Function1) objO5);
                int i5 = ((i3 >> 6) & 14) | 448 | ((i3 >> 12) & SyslogConstants.LOG_ALERT);
                if (((i5 & SyslogConstants.LOG_ALERT) ^ 48) > 32) {
                    s6wVar3 = s6wVar;
                    if (wceVar.j(s6wVar3)) {
                        z3 = true;
                    }
                    if (((i5 & 14) ^ 6) > 4) {
                        map2 = map;
                        if (!wceVar.j(map2)) {
                            z4 = true;
                        }
                        z5 = z4 | z3;
                        objO0 = wceVar.o0();
                        if (z5 || objO0 == pk5Var) {
                            objO0 = new suu((Object) s6wVar3, (Object) map2, (byte) 28);
                            wceVar.R0(objO0);
                        }
                        function1 = (Function1) objO0;
                        Map mapE = sjk.e(new Pair(f7w.Hidden, u6w.Dismiss), new Pair(f7w.Collapsed, u6w.Collapse), new Pair(f7w.MidExpanded, u6w.HalfExpand), new Pair(f7w.Expanded, u6w.Expand));
                        wceVar.F0(-609245539);
                        arrayList = new ArrayList();
                        for (Map.Entry entry : mapE.entrySet()) {
                            f7wVar = (f7w) entry.getKey();
                            u6wVar = (u6w) entry.getValue();
                            if (map2.containsKey(f7wVar)) {
                                wceVar.F0(-1136120860);
                                String strResolve = u6wVar.getAccessibilityString().resolve(wceVar, 0);
                                zH = wceVar.h(function1) | wceVar.f(u6wVar.ordinal());
                                objO2 = wceVar.o0();
                                if (zH || objO2 == pk5Var) {
                                    objO2 = new ycv((Object) function1, (Object) u6wVar, (byte) 8);
                                    wceVar.R0(objO2);
                                }
                                r47Var = new r47(strResolve, (Function0) objO2);
                                wceVar.w(false);
                            } else {
                                wceVar.F0(-1135928071);
                                wceVar.w(false);
                                r47Var = null;
                            }
                            if (r47Var != null) {
                                arrayList.add(r47Var);
                            }
                        }
                        wceVar.w(false);
                        int i6 = ((i3 >> 15) & 14) | 392 | (i4 & SyslogConstants.LOG_ALERT);
                        z6 = ((((i6 & 14) ^ 6) <= 4 && wceVar.j(s6wVar3)) || (i6 & 6) == 4) | ((((i6 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 && wceVar.j(map2)) || (i6 & 48) == 32);
                        objO1 = wceVar.o0();
                        if (z6 || objO1 == pk5Var) {
                            objO1 = new ycv((Object) s6wVar3, (Object) map2, (byte) 7);
                            wceVar.R0(objO1);
                        }
                        mcj.z(arrayList, (Function0) objO1, o7lVarZ, wceVar, 0);
                        wceVar.w(false);
                    } else {
                        map2 = map;
                    }
                    if ((i5 & 6) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objO0 = wceVar.o0();
                    if (z5) {
                        objO0 = new suu((Object) s6wVar3, (Object) map2, (byte) 28);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new suu((Object) s6wVar3, (Object) map2, (byte) 28);
                        wceVar.R0(objO0);
                    }
                    function1 = (Function1) objO0;
                    Map mapE2 = sjk.e(new Pair(f7w.Hidden, u6w.Dismiss), new Pair(f7w.Collapsed, u6w.Collapse), new Pair(f7w.MidExpanded, u6w.HalfExpand), new Pair(f7w.Expanded, u6w.Expand));
                    wceVar.F0(-609245539);
                    arrayList = new ArrayList();
                    while (r2.hasNext()) {
                        f7wVar = (f7w) entry.getKey();
                        u6wVar = (u6w) entry.getValue();
                        if (map2.containsKey(f7wVar)) {
                            wceVar.F0(-1136120860);
                            String strResolve2 = u6wVar.getAccessibilityString().resolve(wceVar, 0);
                            zH = wceVar.h(function1) | wceVar.f(u6wVar.ordinal());
                            objO2 = wceVar.o0();
                            if (zH) {
                                objO2 = new ycv((Object) function1, (Object) u6wVar, (byte) 8);
                                wceVar.R0(objO2);
                            } else {
                                objO2 = new ycv((Object) function1, (Object) u6wVar, (byte) 8);
                                wceVar.R0(objO2);
                            }
                            r47Var = new r47(strResolve2, (Function0) objO2);
                            wceVar.w(false);
                        } else {
                            wceVar.F0(-1135928071);
                            wceVar.w(false);
                            r47Var = null;
                        }
                        if (r47Var != null) {
                            arrayList.add(r47Var);
                        }
                    }
                    wceVar.w(false);
                    int i7 = ((i3 >> 15) & 14) | 392 | (i4 & SyslogConstants.LOG_ALERT);
                    if (((i7 & SyslogConstants.LOG_ALERT) ^ 48) <= 32) {
                    }
                    z6 = ((((i7 & 14) ^ 6) <= 4 && wceVar.j(s6wVar3)) || (i7 & 6) == 4) | ((((i7 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 && wceVar.j(map2)) || (i7 & 48) == 32);
                    objO1 = wceVar.o0();
                    if (z6) {
                        objO1 = new ycv((Object) s6wVar3, (Object) map2, (byte) 7);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new ycv((Object) s6wVar3, (Object) map2, (byte) 7);
                        wceVar.R0(objO1);
                    }
                    mcj.z(arrayList, (Function0) objO1, o7lVarZ, wceVar, 0);
                    wceVar.w(false);
                } else {
                    s6wVar3 = s6wVar;
                }
                if ((i5 & 48) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (((i5 & 14) ^ 6) > 4) {
                    map2 = map;
                    if (!wceVar.j(map2)) {
                        z4 = true;
                    }
                    z5 = z4 | z3;
                    objO0 = wceVar.o0();
                    if (z5) {
                        objO0 = new suu((Object) s6wVar3, (Object) map2, (byte) 28);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new suu((Object) s6wVar3, (Object) map2, (byte) 28);
                        wceVar.R0(objO0);
                    }
                    function1 = (Function1) objO0;
                    Map mapE3 = sjk.e(new Pair(f7w.Hidden, u6w.Dismiss), new Pair(f7w.Collapsed, u6w.Collapse), new Pair(f7w.MidExpanded, u6w.HalfExpand), new Pair(f7w.Expanded, u6w.Expand));
                    wceVar.F0(-609245539);
                    arrayList = new ArrayList();
                    while (r2.hasNext()) {
                        f7wVar = (f7w) entry.getKey();
                        u6wVar = (u6w) entry.getValue();
                        if (map2.containsKey(f7wVar)) {
                            wceVar.F0(-1136120860);
                            String strResolve3 = u6wVar.getAccessibilityString().resolve(wceVar, 0);
                            zH = wceVar.h(function1) | wceVar.f(u6wVar.ordinal());
                            objO2 = wceVar.o0();
                            if (zH) {
                                objO2 = new ycv((Object) function1, (Object) u6wVar, (byte) 8);
                                wceVar.R0(objO2);
                            } else {
                                objO2 = new ycv((Object) function1, (Object) u6wVar, (byte) 8);
                                wceVar.R0(objO2);
                            }
                            r47Var = new r47(strResolve3, (Function0) objO2);
                            wceVar.w(false);
                        } else {
                            wceVar.F0(-1135928071);
                            wceVar.w(false);
                            r47Var = null;
                        }
                        if (r47Var != null) {
                            arrayList.add(r47Var);
                        }
                    }
                    wceVar.w(false);
                    int i8 = ((i3 >> 15) & 14) | 392 | (i4 & SyslogConstants.LOG_ALERT);
                    if (((i8 & SyslogConstants.LOG_ALERT) ^ 48) <= 32) {
                    }
                    z6 = ((((i8 & 14) ^ 6) <= 4 && wceVar.j(s6wVar3)) || (i8 & 6) == 4) | ((((i8 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 && wceVar.j(map2)) || (i8 & 48) == 32);
                    objO1 = wceVar.o0();
                    if (z6) {
                        objO1 = new ycv((Object) s6wVar3, (Object) map2, (byte) 7);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new ycv((Object) s6wVar3, (Object) map2, (byte) 7);
                        wceVar.R0(objO1);
                    }
                    mcj.z(arrayList, (Function0) objO1, o7lVarZ, wceVar, 0);
                    wceVar.w(false);
                } else {
                    map2 = map;
                }
                if ((i5 & 6) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objO0 = wceVar.o0();
                if (z5) {
                    objO0 = new suu((Object) s6wVar3, (Object) map2, (byte) 28);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new suu((Object) s6wVar3, (Object) map2, (byte) 28);
                    wceVar.R0(objO0);
                }
                function1 = (Function1) objO0;
                Map mapE4 = sjk.e(new Pair(f7w.Hidden, u6w.Dismiss), new Pair(f7w.Collapsed, u6w.Collapse), new Pair(f7w.MidExpanded, u6w.HalfExpand), new Pair(f7w.Expanded, u6w.Expand));
                wceVar.F0(-609245539);
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    f7wVar = (f7w) entry.getKey();
                    u6wVar = (u6w) entry.getValue();
                    if (map2.containsKey(f7wVar)) {
                        wceVar.F0(-1136120860);
                        String strResolve4 = u6wVar.getAccessibilityString().resolve(wceVar, 0);
                        zH = wceVar.h(function1) | wceVar.f(u6wVar.ordinal());
                        objO2 = wceVar.o0();
                        if (zH) {
                            objO2 = new ycv((Object) function1, (Object) u6wVar, (byte) 8);
                            wceVar.R0(objO2);
                        } else {
                            objO2 = new ycv((Object) function1, (Object) u6wVar, (byte) 8);
                            wceVar.R0(objO2);
                        }
                        r47Var = new r47(strResolve4, (Function0) objO2);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1135928071);
                        wceVar.w(false);
                        r47Var = null;
                    }
                    if (r47Var != null) {
                        arrayList.add(r47Var);
                    }
                }
                wceVar.w(false);
                int i9 = ((i3 >> 15) & 14) | 392 | (i4 & SyslogConstants.LOG_ALERT);
                if (((i9 & SyslogConstants.LOG_ALERT) ^ 48) <= 32) {
                }
                z6 = ((((i9 & 14) ^ 6) <= 4 && wceVar.j(s6wVar3)) || (i9 & 6) == 4) | ((((i9 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 && wceVar.j(map2)) || (i9 & 48) == 32);
                objO1 = wceVar.o0();
                if (z6) {
                    objO1 = new ycv((Object) s6wVar3, (Object) map2, (byte) 7);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new ycv((Object) s6wVar3, (Object) map2, (byte) 7);
                    wceVar.R0(objO1);
                }
                mcj.z(arrayList, (Function0) objO1, o7lVarZ, wceVar, 0);
                wceVar.w(false);
            } else {
                map2 = map;
                s6wVar3 = s6wVar;
                wceVar.F0(-874174254);
                wceVar.w(false);
            }
            e78.d(wceVar, phw.g(l7lVar, ln1.r0(q5wVar.d, wceVar)));
            s6wVar4 = s6wVar2;
            gh5Var2 = gh5Var;
            gh5Var2.invoke(s6wVar4, wceVar, Integer.valueOf(((i3 >> 18) & 14) | ((i3 >> 24) & SyslogConstants.LOG_ALERT)));
            wceVar.w(true);
            wceVar.w(true);
        } else {
            gh5Var2 = gh5Var;
            s6wVar3 = s6wVar;
            s6wVar4 = s6wVar2;
            map2 = map;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final s6w s6wVar5 = s6wVar3;
            final Map map3 = map2;
            final s6w s6wVar6 = s6wVar4;
            f6sVarE.d = new Function2(o7lVar, f2, map3, e21Var, lglVar, s6wVar5, s6wVar6, ufxVar, jxsVar, gh5Var2, i2) { // from class: a6w
                public final /* synthetic */ o7l c;
                public final /* synthetic */ float d;
                public final /* synthetic */ Map e;
                public final /* synthetic */ e21 f;
                public final /* synthetic */ lgl g;
                public final /* synthetic */ s6w h;
                public final /* synthetic */ s6w i;
                public final /* synthetic */ ufx j;
                public final /* synthetic */ jxs k;
                public final /* synthetic */ gh5 l;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(2386945);
                    this.b.z(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public egc() {
    }

    @Override // defpackage.qcg
    public void onCancel() {
    }

    @Override // defpackage.e0l
    public void f(dzk dzkVar, boolean z2) {
    }
}
