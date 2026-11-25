package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import ch.qos.logback.core.joran.action.Action;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzben;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ph50 implements ng50 {
    public final vu40 a;
    public final pp40 b;
    public final mxt c;
    public final pq50 d;
    public final y850 e;
    public final ia50 f;

    public ph50(vu40 vu40Var, pp40 pp40Var, mxt mxtVar, pq50 pq50Var, y850 y850Var, ia50 ia50Var) {
        this.a = vu40Var;
        this.b = pp40Var;
        this.c = mxtVar;
        this.d = pq50Var;
        this.e = y850Var;
        this.f = ia50Var;
    }

    @Override // defpackage.ng50
    public final lpi a(zp50 zp50Var, fp50 fp50Var) {
        lpi lpiVarA = this.d.a();
        df40 df40Var = new df40(this, fp50Var, (byte) 10);
        pp40 pp40Var = this.b;
        return ha50.h(ha50.h(lpiVarA, df40Var, pp40Var), new zt30(this, zp50Var, fp50Var, (byte) 8), pp40Var);
    }

    @Override // defpackage.ng50
    public final boolean b(zp50 zp50Var, fp50 fp50Var) {
        ip50 ip50Var = fp50Var.s;
        return (ip50Var == null || ip50Var.c == null) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x031c  */
    /* JADX WARN: Code duplicated, block: B:102:0x032e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0334  */
    /* JADX WARN: Code duplicated, block: B:105:0x0355  */
    /* JADX WARN: Code duplicated, block: B:116:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:117:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:122:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:30:0x0142  */
    /* JADX WARN: Code duplicated, block: B:31:0x0146  */
    /* JADX WARN: Code duplicated, block: B:37:0x017a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0187  */
    /* JADX WARN: Code duplicated, block: B:41:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:42:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:47:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:49:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:54:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:57:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0201  */
    /* JADX WARN: Code duplicated, block: B:64:0x024b  */
    /* JADX WARN: Code duplicated, block: B:85:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:88:0x02da  */
    /* JADX WARN: Code duplicated, block: B:89:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:91:0x02ef  */
    public final x560 c(final zp50 zp50Var, final fp50 fp50Var, final JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        lpi lpiVar;
        int i;
        zzr zzrVar;
        String str;
        ey7 ey7Var;
        zzben zzbenVar;
        lpi lpiVarH;
        lpi lpiVarN;
        lpi lpiVarN2;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectOptJSONObject2;
        pp40 pp40Var;
        z460 z460VarG;
        lpi lpiVarC;
        hp50 hp50Var;
        String[] strArr;
        JSONObject jSONObjectM;
        JSONObject jSONObjectOptJSONObject3;
        lpi lpiVar2;
        wa40 wa40Var;
        lpi lpiVarE;
        f000 f000Var;
        pp40 pp40Var2;
        JSONArray jSONArrayOptJSONArray3;
        ArrayList arrayList;
        int length;
        int i2;
        int i3;
        lpi lpiVarG;
        JSONObject jSONObjectOptJSONObject4;
        String strOptString;
        JSONArray jSONArray;
        String strOptString2;
        int i4;
        Future futureG;
        JSONObject jSONObjectOptJSONObject5;
        String strOptString3;
        lpi lpiVarH2;
        ArrayList arrayList2;
        JSONArray jSONArrayOptJSONArray4;
        JSONObject jSONObjectOptJSONObject6;
        String strOptString4;
        boolean z;
        y460 y460VarH;
        fp50 fp50Var2 = fp50Var;
        lpi lpiVarP = f660.c;
        qa40 qa40Var = xa40.d2;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            n830.k(g470.A, this.f.c, fa50.RENDERING_WEBVIEW_CREATION_START.zza());
        }
        lpi lpiVarA = this.d.a();
        yq30 yq30Var = new yq30(zp50Var, fp50Var2, jSONObject, (byte) 5);
        final mxt mxtVar = this.c;
        pp40 pp40Var3 = (pp40) mxtVar.b;
        final lpi lpiVarB = pp40Var3.b(yq30Var);
        ey7 ey7Var2 = (ey7) mxtVar.c;
        zzben zzbenVar2 = (zzben) ey7Var2.d;
        final lpi lpiVarO = ey7Var2.o(jSONObject.optJSONArray("images"), zzbenVar2.c, zzbenVar2.e);
        hp50 hp50Var2 = (hp50) zp50Var.b.d;
        qa40 qa40Var2 = xa40.G9;
        wa40 wa40Var2 = qb40Var.c;
        if (((Boolean) wa40Var2.a(qa40Var2)).booleanValue() && (jSONArrayOptJSONArray = jSONObject.optJSONArray("images")) != null && jSONArrayOptJSONArray.length() > 0) {
            lpiVar = lpiVarA;
            JSONObject jSONObjectOptJSONObject7 = jSONArrayOptJSONArray.optJSONObject(0);
            if (jSONObjectOptJSONObject7 != null) {
                String strOptString5 = jSONObjectOptJSONObject7.optString("base_url");
                String strOptString6 = jSONObjectOptJSONObject7.optString("html");
                int iOptInt = jSONObjectOptJSONObject7.optInt("width", 0);
                int iOptInt2 = jSONObjectOptJSONObject7.optInt("height", 0);
                if (iOptInt == 0) {
                    if (iOptInt2 != 0) {
                        i = 0;
                    } else {
                        zzrVar = zzr.e0();
                    }
                    if (TextUtils.isEmpty(strOptString6)) {
                        fp50Var2 = fp50Var;
                        lpiVarH = lpiVarP;
                        ey7Var = ey7Var2;
                        str = "html";
                        zzbenVar = zzbenVar2;
                    } else {
                        str = "html";
                        ey7Var = ey7Var2;
                        zzbenVar = zzbenVar2;
                        fp50Var2 = fp50Var;
                        y460 y460VarH2 = ha50.h(lpiVarP, new q750(ey7Var, zzrVar, fp50Var, hp50Var2, strOptString5, strOptString6, (byte) 0), qp40.f);
                        lpiVarH = ha50.h(y460VarH2, new p750(y460VarH2, (byte) 1), qp40.g);
                    }
                } else {
                    i = iOptInt;
                }
                zzrVar = new zzr((Context) ey7Var2.n, new wo(i, iOptInt2));
                if (TextUtils.isEmpty(strOptString6)) {
                    fp50Var2 = fp50Var;
                    lpiVarH = lpiVarP;
                    ey7Var = ey7Var2;
                    str = "html";
                    zzbenVar = zzbenVar2;
                } else {
                    str = "html";
                    ey7Var = ey7Var2;
                    zzbenVar = zzbenVar2;
                    fp50Var2 = fp50Var;
                    y460 y460VarH3 = ha50.h(lpiVarP, new q750(ey7Var, zzrVar, fp50Var, hp50Var2, strOptString5, strOptString6, (byte) 0), qp40.f);
                    lpiVarH = ha50.h(y460VarH3, new p750(y460VarH3, (byte) 1), qp40.g);
                }
            }
            lpiVarN = ey7Var.n(jSONObject.optJSONObject("secondary_image"), zzbenVar.c);
            lpiVarN2 = ey7Var.n(jSONObject.optJSONObject("app_icon"), zzbenVar.c);
            jSONObjectOptJSONObject = jSONObject.optJSONObject("attribution");
            if (jSONObjectOptJSONObject == null) {
                lpiVarC = lpiVarP;
                pp40Var = pp40Var3;
            } else {
                jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("images");
                jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(ContentType.Image.TYPE);
                if (jSONArrayOptJSONArray2 == null && jSONObjectOptJSONObject2 != null) {
                    jSONArrayOptJSONArray2 = new JSONArray();
                    jSONArrayOptJSONArray2.put(jSONObjectOptJSONObject2);
                }
                pp40Var = pp40Var3;
                z460VarG = ha50.g(ey7Var.o(jSONArrayOptJSONArray2, false, true), new et30(ey7Var, jSONObjectOptJSONObject, (byte) 2), (pp40) ey7Var.s);
                if (jSONObjectOptJSONObject.optBoolean("require")) {
                    lpiVarC = ha50.h(z460VarG, new jg40((Object) z460VarG, (byte) 6), qp40.g);
                } else {
                    lpiVarC = ha50.c(z460VarG, Exception.class, new ry30((byte) 2), qp40.g);
                }
            }
            hp50Var = (hp50) zp50Var.b.d;
            strArr = new String[]{"html_containers", "instream"};
            jSONObjectM = al40.m(jSONObject, strArr);
            if (jSONObjectM == null) {
                jSONObjectOptJSONObject3 = null;
            } else {
                jSONObjectOptJSONObject3 = jSONObjectM.optJSONObject(strArr[1]);
            }
            if (jSONObjectOptJSONObject3 == null) {
                jSONObjectOptJSONObject6 = jSONObject.optJSONObject(ContentType.Video.TYPE);
                if (jSONObjectOptJSONObject6 == null) {
                    lpiVar2 = lpiVarC;
                    wa40Var = wa40Var2;
                } else {
                    strOptString4 = jSONObjectOptJSONObject6.optString("vast_xml");
                    lpiVar2 = lpiVarC;
                    wa40Var = wa40Var2;
                    if (((Boolean) wa40Var.a(xa40.F9)).booleanValue() || !jSONObjectOptJSONObject6.has(str)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (TextUtils.isEmpty(strOptString4)) {
                        if (!z) {
                            a850 a850Var = (a850) ey7Var.e;
                            a850Var.getClass();
                            jg40 jg40Var = new jg40((Object) a850Var, (byte) 7);
                            Executor executor = a850Var.b;
                            y460VarH = ha50.h(ha50.h(lpiVarP, jg40Var, executor), new df40(a850Var, jSONObjectOptJSONObject6, (byte) 5), executor);
                        }
                        lpiVarP = ha50.c(ha50.i(y460VarH, ((Integer) wa40Var.a(xa40.K3)).intValue(), TimeUnit.SECONDS, (ScheduledExecutorService) ey7Var.g), Exception.class, new ry30((byte) 2), qp40.g);
                    } else if (!z) {
                        zvz.W("Required field 'vast_xml' or 'html' is missing");
                    }
                    y460VarH = ey7Var.p(jSONObjectOptJSONObject6, fp50Var2, hp50Var);
                    lpiVarP = ha50.c(ha50.i(y460VarH, ((Integer) wa40Var.a(xa40.K3)).intValue(), TimeUnit.SECONDS, (ScheduledExecutorService) ey7Var.g), Exception.class, new ry30((byte) 2), qp40.g);
                }
                lpiVarN = lpiVarN;
            } else {
                lpiVar2 = lpiVarC;
                lpiVarN2 = lpiVarN2;
                wa40Var = wa40Var2;
                lpiVarN = lpiVarN;
                lpiVarP = ey7Var.p(jSONObjectOptJSONObject3, fp50Var2, hp50Var);
            }
            if (((Boolean) wa40Var.a(xa40.Ac)).booleanValue() && jSONObject.has(ContentType.Video.TYPE)) {
                JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject(ContentType.Video.TYPE);
                if (jSONObjectOptJSONObject8.has("flags") && (jSONArrayOptJSONArray4 = jSONObjectOptJSONObject8.optJSONArray("flags")) != null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 < jSONArrayOptJSONArray4.length()) {
                            JSONObject jSONObjectOptJSONObject9 = jSONArrayOptJSONArray4.optJSONObject(i5);
                            if (jSONObjectOptJSONObject9 == null || !jSONObjectOptJSONObject9.optString(Action.KEY_ATTRIBUTE).equals("afma_video_player_type")) {
                                i5++;
                            } else {
                                try {
                                    if (Integer.parseInt(jSONObjectOptJSONObject9.optString("value")) == 3) {
                                        lpiVarE = new sp40();
                                        lpiVarP.k(new d660(lpiVarP, new gfz(lpiVarE, (byte) 18), (byte) 0), qp40.f);
                                        break;
                                    }
                                } catch (NumberFormatException unused) {
                                }
                            }
                        }
                        lpiVarE = ha50.e(new Bundle());
                        break;
                    }
                }
                lpiVarE = ha50.e(new Bundle());
                break;
            }
            lpiVarE = ha50.e(new Bundle());
            break;
            f000Var = (f000) mxtVar.d;
            pp40Var2 = (pp40) f000Var.c;
            jSONArrayOptJSONArray3 = jSONObject.optJSONArray("custom_assets");
            if (jSONArrayOptJSONArray3 == null) {
                lpiVarG = ha50.e(Collections.EMPTY_LIST);
                i3 = 2;
            } else {
                arrayList = new ArrayList();
                length = jSONArrayOptJSONArray3.length();
                i2 = 0;
                while (i2 < length) {
                    jSONObjectOptJSONObject4 = jSONArrayOptJSONArray3.optJSONObject(i2);
                    if (jSONObjectOptJSONObject4 == null && (strOptString = jSONObjectOptJSONObject4.optString("name")) != null) {
                        jSONArray = jSONArrayOptJSONArray3;
                        strOptString2 = jSONObjectOptJSONObject4.optString(LinkHeader.Parameters.Type);
                        i4 = length;
                        if ("string".equals(strOptString2)) {
                            futureG = ha50.e(new w750(strOptString, jSONObjectOptJSONObject4.optString("string_value")));
                        } else if (ContentType.Image.TYPE.equals(strOptString2)) {
                            ey7 ey7Var3 = (ey7) f000Var.d;
                            f000Var = f000Var;
                            futureG = ha50.g(ey7Var3.n(jSONObjectOptJSONObject4.optJSONObject("image_value"), ((zzben) ey7Var3.d).c), new af40(strOptString, (byte) 2), pp40Var2);
                        } else {
                            f000Var = f000Var;
                            futureG = f660.c;
                        }
                    } else {
                        futureG = f660.c;
                        jSONArray = jSONArrayOptJSONArray3;
                        i4 = length;
                    }
                    arrayList.add(futureG);
                    i2++;
                    jSONArrayOptJSONArray3 = jSONArray;
                    length = i4;
                    f000Var = f000Var;
                }
                i3 = 2;
                lpiVarG = ha50.g(new h560(o160.t(arrayList), true), new ew30((byte) 10), pp40Var2);
            }
            if (jSONObject.optBoolean("enable_omid") || (jSONObjectOptJSONObject5 = jSONObject.optJSONObject("omid_settings")) == null) {
                lpiVarH2 = f660.c;
            } else {
                strOptString3 = jSONObjectOptJSONObject5.optString("omid_html");
                if (TextUtils.isEmpty(strOptString3)) {
                    lpiVarH2 = f660.c;
                } else {
                    lpiVarH2 = ha50.h(f660.c, new df40(ey7Var, strOptString3, (byte) 4), qp40.f);
                }
            }
            arrayList2 = new ArrayList();
            arrayList2.add(lpiVarB);
            arrayList2.add(lpiVarO);
            arrayList2.add(lpiVarH);
            final lpi lpiVar3 = lpiVarN;
            arrayList2.add(lpiVar3);
            final lpi lpiVar4 = lpiVarN2;
            arrayList2.add(lpiVar4);
            final lpi lpiVar5 = lpiVar2;
            arrayList2.add(lpiVar5);
            arrayList2.add(lpiVarP);
            arrayList2.add(lpiVarE);
            arrayList2.add(lpiVarG);
            if (((Boolean) qb40.d.c.a(xa40.b5)).booleanValue() || jSONObject.optInt("template_id") == 3) {
                arrayList2.add(lpiVarH2);
            }
            o160 o160VarT = o160.t(arrayList2);
            final lpi lpiVar6 = lpiVarH2;
            final lpi lpiVar7 = lpiVarG;
            final lpi lpiVar8 = lpiVarH;
            final lpi lpiVar9 = lpiVarE;
            final lpi lpiVar10 = lpiVarP;
            Callable callable = new Callable(mxtVar, lpiVarB, lpiVarO, lpiVar4, lpiVar3, lpiVar5, jSONObject, lpiVar10, lpiVar9, lpiVar8, lpiVar6, lpiVar7) { // from class: n750
                public final /* synthetic */ lpi b;
                public final /* synthetic */ lpi c;
                public final /* synthetic */ lpi d;
                public final /* synthetic */ lpi e;
                public final /* synthetic */ lpi f;
                public final /* synthetic */ JSONObject g;
                public final /* synthetic */ lpi h;
                public final /* synthetic */ lpi i;
                public final /* synthetic */ lpi j;
                public final /* synthetic */ lpi k;
                public final /* synthetic */ lpi l;

                {
                    this.b = lpiVarB;
                    this.c = lpiVarO;
                    this.d = lpiVar4;
                    this.e = lpiVar3;
                    this.f = lpiVar5;
                    this.g = jSONObject;
                    this.h = lpiVar10;
                    this.i = lpiVar9;
                    this.j = lpiVar8;
                    this.k = lpiVar6;
                    this.l = lpiVar7;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    JSONArray jSONArrayOptJSONArray5;
                    List listT;
                    JSONObject jSONObjectOptJSONObject10;
                    lpi lpiVar11 = this.b;
                    lpi lpiVar12 = this.c;
                    lpi lpiVar13 = this.d;
                    lpi lpiVar14 = this.e;
                    lpi lpiVar15 = this.f;
                    JSONObject jSONObject2 = this.g;
                    lpi lpiVar16 = this.h;
                    lpi lpiVar17 = this.i;
                    lpi lpiVar18 = this.j;
                    lpi lpiVar19 = this.k;
                    lpi lpiVar20 = this.l;
                    b650 b650Var = (b650) lpiVar11.get();
                    List list = (List) lpiVar12.get();
                    synchronized (b650Var) {
                        b650Var.e = list;
                    }
                    hd40 hd40Var = (hd40) lpiVar13.get();
                    synchronized (b650Var) {
                        b650Var.s = hd40Var;
                    }
                    hd40 hd40Var2 = (hd40) lpiVar14.get();
                    synchronized (b650Var) {
                        b650Var.t = hd40Var2;
                    }
                    dd40 dd40Var = (dd40) lpiVar15.get();
                    synchronized (b650Var) {
                        b650Var.c = dd40Var;
                    }
                    JSONObject jSONObjectOptJSONObject11 = jSONObject2.optJSONObject("mute");
                    if (jSONObjectOptJSONObject11 == null || (jSONArrayOptJSONArray5 = jSONObjectOptJSONObject11.optJSONArray("reasons")) == null || jSONArrayOptJSONArray5.length() <= 0) {
                        m160 m160Var = o160.c;
                        listT = g260.f;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i6 = 0; i6 < jSONArrayOptJSONArray5.length(); i6++) {
                            yn50 yn50VarR = ey7.r(jSONArrayOptJSONArray5.optJSONObject(i6));
                            if (yn50VarR != null) {
                                arrayList3.add(yn50VarR);
                            }
                        }
                        listT = o160.t(arrayList3);
                    }
                    synchronized (b650Var) {
                        b650Var.f = listT;
                    }
                    JSONObject jSONObjectOptJSONObject12 = jSONObject2.optJSONObject("mute");
                    yn50 yn50VarR2 = (jSONObjectOptJSONObject12 == null || (jSONObjectOptJSONObject10 = jSONObjectOptJSONObject12.optJSONObject("default_reason")) == null) ? null : ey7.r(jSONObjectOptJSONObject10);
                    synchronized (b650Var) {
                        b650Var.g = yn50VarR2;
                    }
                    gt40 gt40Var = (gt40) lpiVar16.get();
                    if (gt40Var != null) {
                        synchronized (b650Var) {
                            b650Var.i = gt40Var;
                        }
                        View viewK = gt40Var.K();
                        synchronized (b650Var) {
                            b650Var.o = viewK;
                        }
                        ut40 ut40VarQ = gt40Var.q();
                        synchronized (b650Var) {
                            b650Var.b = ut40VarQ;
                        }
                    }
                    b650Var.h().putAll((Bundle) lpiVar17.get());
                    gt40 gt40Var2 = (gt40) lpiVar18.get();
                    if (gt40Var2 != null) {
                        synchronized (b650Var) {
                            b650Var.j = gt40Var2;
                        }
                        View viewK2 = gt40Var2.K();
                        synchronized (b650Var) {
                            b650Var.p = viewK2;
                        }
                    }
                    if (!((Boolean) qb40.d.c.a(xa40.b5)).booleanValue() || jSONObject2.optInt("template_id") == 3) {
                        gt40 gt40Var3 = (gt40) lpiVar19.get();
                        if (gt40Var3 != null) {
                            synchronized (b650Var) {
                                b650Var.k = gt40Var3;
                            }
                        }
                    } else {
                        synchronized (b650Var) {
                            b650Var.m = lpiVar19;
                        }
                        sp40 sp40Var = new sp40();
                        synchronized (b650Var) {
                            b650Var.n = sp40Var;
                        }
                    }
                    for (w750 w750Var : (List) lpiVar20.get()) {
                        byte b = w750Var.a;
                        String str2 = w750Var.b;
                        if (b != 1) {
                            yc40 yc40Var = w750Var.d;
                            synchronized (b650Var) {
                                obw obwVar = b650Var.v;
                                if (yc40Var == null) {
                                    obwVar.remove(str2);
                                } else {
                                    obwVar.put(str2, yc40Var);
                                }
                            }
                        } else {
                            b650Var.d(str2, w750Var.c);
                        }
                    }
                    return b650Var;
                }
            };
            final x560 x560Var = new x560(o160VarT, false, false);
            x560Var.q = new w560(x560Var, callable, pp40Var);
            x560Var.w();
            lpi[] lpiVarArr = new lpi[i3];
            lpiVarArr[0] = lpiVar;
            lpiVarArr[1] = x560Var;
            g260 g260VarU = o160.u(lpiVarArr);
            final lpi lpiVar11 = lpiVar;
            Callable callable2 = new Callable() { // from class: oh50
                /* JADX WARN: Code duplicated, block: B:53:0x0905  */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ph50 ph50Var;
                    final byte b;
                    gt40 gt40Var;
                    final byte b2;
                    ph50 ph50Var2 = this.b;
                    x560 x560Var2 = x560Var;
                    lpi lpiVar12 = lpiVar11;
                    zp50 zp50Var2 = zp50Var;
                    fp50 fp50Var3 = fp50Var;
                    JSONObject jSONObject2 = jSONObject;
                    b650 b650Var = (b650) x560Var2.get();
                    t850 t850Var = (t850) lpiVar12.get();
                    qa40 qa40Var3 = xa40.d2;
                    qb40 qb40Var2 = qb40.d;
                    if (((Boolean) qb40Var2.c.a(qa40Var3)).booleanValue()) {
                        n830.k(g470.A, ph50Var2.f.c, fa50.RENDERING_WEBVIEW_CREATION_END.zza());
                    }
                    vu40 vu40Var = ph50Var2.a;
                    tnt tntVar = new tnt(zp50Var2, fp50Var3, (String) null);
                    vp40 vp40Var = new vp40(b650Var, (byte) 5);
                    g620 g620Var = new g620((Object) jSONObject2, (Object) t850Var, (byte) 18);
                    av40 av40Var = vu40Var.b;
                    vu40 vu40Var2 = vu40Var.c;
                    rl60 rl60VarB = rl60.b(new tv40((wl60) av40Var.C0, (byte) 9));
                    lz40 lz40Var = new lz40(tntVar, (byte) 0);
                    p550 p550Var = new p550(g620Var, (byte) 0);
                    b050 b050Var = new b050(rl60.b(new ho40(lz40Var, p550Var, HttpConstants.CR)), (byte) 23);
                    rl60 rl60VarB2 = rl60.b(new sf40(b050Var, (byte) 11));
                    su40 su40Var = av40Var.j;
                    v540 v540Var = coj.i;
                    rl60 rl60VarB3 = rl60.b(new sx40(su40Var, rl60VarB2, v540Var));
                    byte b3 = 0;
                    rl60 rl60VarB4 = rl60.b(new ar40(rl60VarB, rl60.b(new kx40(av40Var.g, rl60VarB3, b3)), av40Var.c, rl60.b(new rx40(rl60VarB3, rl60VarB, b3)), av40Var.f));
                    rl60 rl60VarB5 = rl60.b(new rx40(rl60VarB4, rl60VarB2, (byte) 2));
                    rl60 rl60VarB6 = rl60.b(new bx40(vu40Var2.u, lz40Var, (byte) 1));
                    rl60 rl60VarB7 = rl60.b(new b050(rl60VarB6, (byte) 4));
                    int i6 = xl60.c;
                    ArrayList arrayList3 = new ArrayList(1);
                    ArrayList arrayList4 = new ArrayList(3);
                    arrayList4.add(vu40Var2.C);
                    arrayList4.add(vu40Var2.D);
                    arrayList4.add(rl60VarB5);
                    arrayList3.add(rl60VarB7);
                    rl60 rl60VarB8 = rl60.b(new x050(new xl60(arrayList3, arrayList4), (byte) 3));
                    rl60 rl60VarB9 = rl60.b(b0f.l);
                    rl60 rl60VarB10 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 4));
                    lz40 lz40Var2 = new lz40(tntVar, (byte) 3);
                    lz40 lz40Var3 = new lz40(tntVar, (byte) 2);
                    iu40 iu40Var = av40Var.g;
                    rl60 rl60VarB11 = rl60.b(new ya50(iu40Var, (byte) 12));
                    rl60 rl60VarB12 = rl60.b(iym.n);
                    hu40 hu40Var = av40Var.R;
                    rl60 rl60Var = av40Var.w0;
                    rl60 rl60Var2 = av40Var.d;
                    rl60 rl60VarB13 = rl60.b(new zw40(iu40Var, hu40Var, rl60VarB11, rl60VarB12, rl60Var, rl60Var2));
                    rl60 rl60VarB14 = rl60.b(new gx40(iu40Var, av40Var.c, rl60Var2, lz40Var2, lz40Var, vu40Var2.y, rl60.b(new zw40(av40Var.G, av40Var.F, lz40Var, lz40Var3, rl60VarB13, vu40Var2.e)), new i650((byte) 1), new v540((byte) 29), av40Var.C, vu40Var2.z, vu40Var2.e, vu40Var2.H));
                    ou40 ou40Var = new ou40(rl60VarB14, (byte) 23);
                    b050 b050Var2 = new b050(rl60.b(new bx40(lz40Var, av40Var.P, (byte) 0)), (byte) 8);
                    ArrayList arrayList5 = new ArrayList(4);
                    ArrayList arrayList6 = new ArrayList(2);
                    arrayList5.add(vu40Var2.E);
                    arrayList6.add(vu40Var2.F);
                    arrayList6.add(vu40Var2.G);
                    arrayList5.add(rl60VarB10);
                    arrayList5.add(ou40Var);
                    arrayList5.add(b050Var2);
                    rl60 rl60VarB15 = rl60.b(new x050(new xl60(arrayList5, arrayList6), (byte) 4));
                    rl60 rl60VarB16 = rl60.b(new da50(av40Var.g, av40Var.v0, av40Var.x, lz40Var2, lz40Var, av40Var.E, v540Var));
                    rl60 rl60VarB17 = rl60.b(new b050(rl60VarB16, (byte) 2));
                    rl60 rl60VarB18 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 3));
                    rl60 rl60VarB19 = rl60.b(new b050(rl60.b(new iy40(av40Var.r0, vu40Var2.d, (byte) 1)), (byte) 0));
                    ou40 ou40Var2 = new ou40(rl60VarB14, (byte) 22);
                    ArrayList arrayList7 = new ArrayList(5);
                    ArrayList arrayList8 = new ArrayList(3);
                    arrayList7.add(vu40Var2.I);
                    arrayList7.add(vu40Var2.J);
                    arrayList8.add(vu40Var2.K);
                    arrayList8.add(vu40Var2.L);
                    arrayList7.add(rl60VarB17);
                    arrayList7.add(rl60VarB18);
                    arrayList8.add(rl60VarB19);
                    arrayList7.add(ou40Var2);
                    rl60 rl60VarB20 = rl60.b(new x050(new xl60(arrayList7, arrayList8), (byte) 0));
                    rl60 rl60VarB21 = rl60.b(new rx40(rl60VarB4, rl60VarB2, (byte) 1));
                    rl60 rl60VarB22 = rl60.b(new b050(rl60VarB16, (byte) 3));
                    rl60 rl60VarB23 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 6));
                    rl60 rl60VarB24 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 9));
                    rl60 rl60VarB25 = rl60.b(doj.j);
                    b050 b050Var3 = new b050(rl60VarB25, (byte) 26);
                    ArrayList arrayList9 = new ArrayList(2);
                    ArrayList arrayList10 = new ArrayList(1);
                    arrayList10.add(vu40Var2.Q);
                    arrayList9.add(rl60VarB24);
                    arrayList9.add(b050Var3);
                    ou40 ou40Var3 = new ou40(rl60.b(new ho40(new xl60(arrayList9, arrayList10), lz40Var, (byte) 9)), HttpConstants.CR);
                    ou40 ou40Var4 = new ou40(rl60VarB14, (byte) 25);
                    sf40 sf40Var = new sf40(vp40Var, HttpConstants.CR);
                    b050 b050Var4 = new b050(rl60.b(new bi40((sl60) sf40Var, (sl60) b050Var, (wl60) av40Var.c, (byte) 6)), (byte) 25);
                    ArrayList arrayList11 = new ArrayList(7);
                    ArrayList arrayList12 = new ArrayList(3);
                    arrayList11.add(vu40Var2.M);
                    arrayList11.add(vu40Var2.N);
                    arrayList12.add(vu40Var2.O);
                    arrayList12.add(vu40Var2.P);
                    arrayList12.add(rl60VarB21);
                    arrayList11.add(rl60VarB22);
                    arrayList11.add(rl60VarB23);
                    arrayList11.add(ou40Var3);
                    arrayList11.add(ou40Var4);
                    arrayList11.add(b050Var4);
                    rl60 rl60VarB26 = rl60.b(new x050(new xl60(arrayList11, arrayList12), (byte) 2));
                    ou40 ou40Var5 = new ou40(rl60VarB14, (byte) 27);
                    ArrayList arrayList13 = new ArrayList(1);
                    ArrayList arrayList14 = new ArrayList(1);
                    arrayList14.add(vu40Var2.R);
                    arrayList13.add(ou40Var5);
                    rl60 rl60VarB27 = rl60.b(new x050(new xl60(arrayList13, arrayList14), (byte) 18));
                    ou40 ou40Var6 = new ou40(rl60.b(new bx40(lz40Var, av40Var.G, (byte) 2)), (byte) 21);
                    ArrayList arrayList15 = new ArrayList(1);
                    new ArrayList(1).add(vu40Var2.S);
                    arrayList15.add(ou40Var6);
                    rl60 rl60VarB28 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 10));
                    ArrayList arrayList16 = new ArrayList(1);
                    ArrayList arrayList17 = new ArrayList(1);
                    arrayList17.add(vu40Var2.T);
                    arrayList16.add(rl60VarB28);
                    rl60 rl60VarB29 = rl60.b(new x050(new xl60(arrayList16, arrayList17), (byte) 19));
                    rl60 rl60VarB30 = rl60.b(new b050(rl60VarB6, (byte) 5));
                    ou40 ou40Var7 = new ou40(rl60VarB14, (byte) 26);
                    ArrayList arrayList18 = new ArrayList(7);
                    ArrayList arrayList19 = new ArrayList(4);
                    arrayList18.add(vu40Var2.U);
                    arrayList19.add(vu40Var2.V);
                    arrayList18.add(vu40Var2.W);
                    arrayList18.add(vu40Var2.X);
                    arrayList19.add(vu40Var2.Y);
                    arrayList19.add(vu40Var2.Z);
                    arrayList19.add(vu40Var2.a0);
                    arrayList18.add(vu40Var2.b0);
                    arrayList18.add(vu40Var2.c0);
                    arrayList18.add(rl60VarB30);
                    arrayList18.add(ou40Var7);
                    rl60 rl60VarB31 = rl60.b(new x050(new xl60(arrayList18, arrayList19), (byte) 5));
                    ou40 ou40Var8 = new ou40(rl60.b(new ou40(rl60VarB15, (byte) 12)), (byte) 29);
                    rl60 rl60VarB32 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 8));
                    ArrayList arrayList20 = new ArrayList(2);
                    ArrayList arrayList21 = new ArrayList(1);
                    arrayList21.add(vu40Var2.e0);
                    arrayList20.add(ou40Var8);
                    arrayList20.add(rl60VarB32);
                    rl60 rl60VarB33 = rl60.b(new x050(new xl60(arrayList20, arrayList21), (byte) 9));
                    List list = Collections.EMPTY_LIST;
                    new ArrayList(1).add(vu40Var2.f0);
                    rl60 rl60VarB34 = rl60.b(new b050(rl60VarB16, (byte) 1));
                    ArrayList arrayList22 = new ArrayList(1);
                    List list2 = Collections.EMPTY_LIST;
                    arrayList22.add(rl60VarB34);
                    rl60 rl60VarB35 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 5));
                    ou40 ou40Var9 = new ou40(rl60VarB14, (byte) 24);
                    ArrayList arrayList23 = new ArrayList(2);
                    new ArrayList(1).add(vu40Var2.g0);
                    arrayList23.add(rl60VarB35);
                    arrayList23.add(ou40Var9);
                    rl60 rl60VarB36 = rl60.b(new ou40(rl60VarB16, (byte) 28));
                    ArrayList arrayList24 = new ArrayList(1);
                    List list3 = Collections.EMPTY_LIST;
                    arrayList24.add(rl60VarB36);
                    lz40 lz40Var4 = new lz40(tntVar, (byte) 1);
                    ar40 ar40Var = new ar40((wl60) lz40Var, (wl60) lz40Var4, (wl60) vu40Var2.v, (wl60) lz40Var3, (wl60) vu40Var2.f, (byte) 3);
                    ArrayList arrayList25 = new ArrayList(1);
                    ArrayList arrayList26 = new ArrayList(1);
                    arrayList26.add(vu40Var2.i0);
                    arrayList25.add(vu40Var2.j0);
                    ae40 ae40Var = new ae40(lz40Var2, lz40Var, rl60VarB8, rl60VarB31, vu40Var2.h0, ar40Var, rl60VarB9, new x050(new xl60(arrayList25, arrayList26), (byte) 6), rl60VarB27);
                    p550 p550Var2 = new p550(g620Var, (byte) 1);
                    rl60 rl60VarB37 = rl60.b(new s650(p550Var2, av40Var.f));
                    rl60 rl60VarB38 = rl60.b(new rx40(rl60VarB4, rl60VarB2, (byte) 3));
                    List list4 = Collections.EMPTY_LIST;
                    ArrayList arrayList27 = new ArrayList(2);
                    arrayList27.add(vu40Var2.k0);
                    arrayList27.add(rl60VarB38);
                    rl60 rl60VarB39 = rl60.b(new bi40((wl60) vu40Var2.u, (wl60) new xl60(list4, arrayList27), (wl60) lz40Var, (byte) 5));
                    rl60 rl60Var3 = vu40Var2.u;
                    l550 l550Var = vu40Var2.w;
                    rl60 rl60Var4 = av40Var.C;
                    su40 su40Var2 = av40Var.j;
                    q050 q050Var = vu40Var2.d;
                    rl60 rl60Var5 = av40Var.f;
                    b050 b050Var5 = new b050(rl60.b(new o550(rl60Var3, l550Var, p550Var, p550Var2, sf40Var, rl60Var4, rl60VarB26, rl60VarB20, rl60VarB29, lz40Var, su40Var2, q050Var, rl60VarB4, rl60VarB37, rl60Var5, rl60VarB39, av40Var.G, vu40Var2.e, av40Var.H, rl60VarB12, av40Var.H0)), (byte) 24);
                    rl60 rl60VarB40 = rl60.b(new tv40((wl60) su40Var2, (byte) 16));
                    rl60 rl60Var6 = av40Var.c;
                    rl60 rl60VarB41 = rl60.b(new kb40(rl60VarB40, rl60Var6, rl60Var3, rl60Var5, (byte) 5));
                    rl60 rl60Var7 = vu40Var2.A;
                    kb40 kb40Var = new kb40(rl60Var7, p550Var2, rl60VarB41, b050Var5);
                    s650 s650Var = new s650(rl60Var7, p550Var2);
                    rl60 rl60VarB42 = rl60.b(new sf40(new t550(sf40Var, (byte) 0), (byte) 12));
                    o650 o650Var = new o650(av40Var.R, vu40Var2.d, b050Var, sf40Var, kb40Var, s650Var, rl60Var6, rl60VarB42);
                    bn50 bn50Var = new bn50();
                    rl60 rl60VarB43 = rl60.b(new f850(lz40Var4, bn50Var, sf40Var, (byte) 1));
                    rl60 rl60VarB44 = rl60.b(new f850(lz40Var4, bn50Var, sf40Var, (byte) 0));
                    rl60 rl60VarB45 = rl60.b(new kb40(lz40Var4, bn50Var, sf40Var, av40Var.x, (byte) 8));
                    rl60 rl60VarB46 = rl60.b(new ho40(bn50Var, sf40Var, (byte) 16));
                    iu40 iu40Var2 = av40Var.g;
                    rl60 rl60VarB47 = rl60.b(new kb40(iu40Var2, sf40Var, o650Var, bn50Var, (byte) 7));
                    bn50.a(bn50Var, rl60.b(new y550(ae40Var, rl60Var6, sf40Var, b050Var5, o650Var, b050Var, l550Var, rl60VarB43, rl60VarB44, rl60VarB45, rl60VarB46, rl60VarB47, new iy40(iu40Var2, vu40Var2.d, (byte) 3), av40Var.C, su40Var2, iu40Var2, rl60VarB42, rl60VarB25, av40Var.I0)));
                    rl60 rl60Var8 = vu40Var2.l0;
                    rl60 rl60Var9 = vu40Var2.d0;
                    rl60 rl60VarB48 = rl60.b(new o650(rl60VarB20, rl60VarB15, rl60Var8, rl60VarB33, rl60Var9, lz40Var, lz40Var3, rl60VarB13));
                    rl60 rl60VarB49 = rl60.b(new b850(av40Var.c, rl60VarB41, rl60.b(new bx40(vu40Var2.u, lz40Var, (byte) 3)), rl60VarB13, (byte) 0));
                    rl60 rl60VarB50 = rl60.b(new dy40(rl60VarB20, rl60VarB15, vu40Var2.l0, rl60VarB33, rl60Var9, rl60VarB29, av40Var.x, av40Var.G, av40Var.E, rl60VarB13));
                    if (((Boolean) qb40Var2.c.a(qa40Var3)).booleanValue()) {
                        g470.A.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ph50Var = ph50Var2;
                        ph50Var.f.c.putLong(fa50.RENDERING_AD_COMPONENT_CREATION_END.zza(), jCurrentTimeMillis);
                        ph50Var.f.c.putLong(fa50.RENDERING_CONFIGURE_WEBVIEW_START.zza(), jCurrentTimeMillis);
                    } else {
                        ph50Var = ph50Var2;
                    }
                    h650 h650Var = (h650) vu40Var2.a.c;
                    av50.b(h650Var);
                    av50.b(b650Var);
                    av50.b(t850Var);
                    th40 th40Var = new th40(h650Var, b650Var, t850Var, rl60.a(rl60VarB47));
                    if (((ce40) th40Var.c) != null) {
                        ((t850) th40Var.d).c("/nativeAdCustomClick", th40Var);
                    }
                    q850 q850Var = (q850) rl60VarB48.g();
                    n150 n150Var = q850Var.b;
                    o850 o850Var = t850Var.a;
                    Objects.requireNonNull(n150Var);
                    p850 p850Var = new p850(n150Var, (byte) 0);
                    w050 w050Var = q850Var.a;
                    t150 t150Var = q850Var.c;
                    y150 y150Var = q850Var.d;
                    t250 t250Var = q850Var.e;
                    synchronized (o850Var) {
                        o850Var.b = w050Var;
                        o850Var.c = t150Var;
                        o850Var.d = y150Var;
                        o850Var.e = t250Var;
                        o850Var.f = p850Var;
                    }
                    fp50 fp50Var4 = q850Var.f;
                    hp50 hp50Var3 = q850Var.g;
                    yw40 yw40Var = q850Var.h;
                    synchronized (t850Var) {
                        z460 z460Var = t850Var.m;
                        if (z460Var == null) {
                            b = 1;
                        } else {
                            b = 1;
                            gi40 gi40Var = new gi40(t850Var, fp50Var4, hp50Var3, yw40Var, (byte) 7);
                            z460Var.k(new d660(z460Var, gi40Var, (byte) 0), t850Var.e);
                        }
                    }
                    final z750 z750Var = (z750) rl60VarB49.g();
                    gt40 gt40VarM = b650Var.m();
                    yw40 yw40Var2 = z750Var.d;
                    tx40 tx40Var = z750Var.b;
                    Executor executor2 = z750Var.a;
                    j450 j450Var = z750Var.c;
                    if (gt40VarM != null) {
                        j450Var.V1(gt40VarM.K());
                        j450Var.O1(new x750(gt40VarM, (byte) 0), executor2);
                        j450Var.O1(new x750(gt40VarM, b), executor2);
                        j450Var.O1(tx40Var, executor2);
                        tx40Var.b = gt40VarM;
                        wt40 wt40VarW = gt40VarM.W();
                        if (!((Boolean) qb40Var2.c.a(xa40.M9)).booleanValue() || wt40VarW == null) {
                            b2 = 0;
                        } else {
                            wt40VarW.i("/click");
                            o450 o450Var = wt40VarW.l;
                            ze40 ze40Var = if40.a;
                            b2 = 0;
                            wt40VarW.b("/click", new bf40(o450Var, yw40Var2, (byte) 0));
                            wt40VarW.g(yw40Var2, null, null);
                        }
                        gt40VarM.c1("/trackActiveViewUnit", new jf40() { // from class: y750
                            @Override // defpackage.jf40
                            public final void f(Object obj, Map map) {
                                byte b4 = b2;
                                z750 z750Var2 = z750Var;
                                switch (b4) {
                                    case 0:
                                        tx40 tx40Var2 = z750Var2.b;
                                        tx40Var2.f = true;
                                        tx40Var2.a();
                                        break;
                                    default:
                                        z750Var2.b.f = false;
                                        break;
                                }
                            }
                        });
                        gt40VarM.c1("/untrackActiveViewUnit", new jf40() { // from class: y750
                            @Override // defpackage.jf40
                            public final void f(Object obj, Map map) {
                                byte b4 = b;
                                z750 z750Var2 = z750Var;
                                switch (b4) {
                                    case 0:
                                        tx40 tx40Var2 = z750Var2.b;
                                        tx40Var2.f = true;
                                        tx40Var2.a();
                                        break;
                                    default:
                                        z750Var2.b.f = false;
                                        break;
                                }
                            }
                        });
                    }
                    v850 v850Var = (v850) rl60VarB50.g();
                    y850 y850Var = ph50Var.e;
                    synchronized (b650Var) {
                        gt40Var = b650Var.j;
                    }
                    v850Var.getClass();
                    u850 u850Var = y850Var.a;
                    n150 n150Var2 = v850Var.b;
                    Objects.requireNonNull(n150Var2);
                    p850 p850Var2 = new p850(n150Var2, b);
                    w050 w050Var2 = v850Var.a;
                    t150 t150Var2 = v850Var.c;
                    y150 y150Var2 = v850Var.d;
                    t250 t250Var2 = v850Var.e;
                    n450 n450Var = v850Var.f;
                    synchronized (u850Var) {
                        synchronized (u850Var) {
                            u850Var.b = w050Var2;
                            u850Var.c = t150Var2;
                            u850Var.d = y150Var2;
                            u850Var.e = t250Var2;
                            u850Var.f = p850Var2;
                        }
                        if (((Boolean) qb40Var2.c.a(xa40.N9)).booleanValue() && gt40Var != null && gt40Var.W() != null) {
                            wt40 wt40VarW2 = gt40Var.W();
                            wt40VarW2.c(v850Var.j, v850Var.i, v850Var.h);
                            wt40VarW2.g(v850Var.j, v850Var.i, v850Var.g);
                        }
                        if (((Boolean) qb40Var2.c.a(qa40Var3)).booleanValue()) {
                            n830.k(g470.A, ph50Var.f.c, fa50.RENDERING_CONFIGURE_WEBVIEW_END.zza());
                        }
                        return (x550) bn50Var.g();
                    }
                    u850Var.g = n450Var;
                    if (((Boolean) qb40Var2.c.a(xa40.N9)).booleanValue()) {
                        wt40 wt40VarW3 = gt40Var.W();
                        wt40VarW3.c(v850Var.j, v850Var.i, v850Var.h);
                        wt40VarW3.g(v850Var.j, v850Var.i, v850Var.g);
                    }
                    if (((Boolean) qb40Var2.c.a(qa40Var3)).booleanValue()) {
                        n830.k(g470.A, ph50Var.f.c, fa50.RENDERING_CONFIGURE_WEBVIEW_END.zza());
                    }
                    return (x550) bn50Var.g();
                }
            };
            x560 x560Var2 = new x560(g260VarU, true, false);
            x560Var2.q = new w560(x560Var2, callable2, this.b);
            x560Var2.w();
            return x560Var2;
        }
        lpiVar = lpiVarA;
        ey7Var = ey7Var2;
        zzbenVar = zzbenVar2;
        str = "html";
        lpiVarH = lpiVarP;
        lpiVarN = ey7Var.n(jSONObject.optJSONObject("secondary_image"), zzbenVar.c);
        lpiVarN2 = ey7Var.n(jSONObject.optJSONObject("app_icon"), zzbenVar.c);
        jSONObjectOptJSONObject = jSONObject.optJSONObject("attribution");
        if (jSONObjectOptJSONObject == null) {
            lpiVarC = lpiVarP;
            pp40Var = pp40Var3;
        } else {
            jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("images");
            jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(ContentType.Image.TYPE);
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
                jSONArrayOptJSONArray2.put(jSONObjectOptJSONObject2);
            }
            pp40Var = pp40Var3;
            z460VarG = ha50.g(ey7Var.o(jSONArrayOptJSONArray2, false, true), new et30(ey7Var, jSONObjectOptJSONObject, (byte) 2), (pp40) ey7Var.s);
            if (jSONObjectOptJSONObject.optBoolean("require")) {
                lpiVarC = ha50.h(z460VarG, new jg40((Object) z460VarG, (byte) 6), qp40.g);
            } else {
                lpiVarC = ha50.c(z460VarG, Exception.class, new ry30((byte) 2), qp40.g);
            }
        }
        hp50Var = (hp50) zp50Var.b.d;
        strArr = new String[]{"html_containers", "instream"};
        jSONObjectM = al40.m(jSONObject, strArr);
        if (jSONObjectM == null) {
            jSONObjectOptJSONObject3 = null;
        } else {
            jSONObjectOptJSONObject3 = jSONObjectM.optJSONObject(strArr[1]);
        }
        if (jSONObjectOptJSONObject3 == null) {
            jSONObjectOptJSONObject6 = jSONObject.optJSONObject(ContentType.Video.TYPE);
            if (jSONObjectOptJSONObject6 == null) {
                lpiVar2 = lpiVarC;
                wa40Var = wa40Var2;
            } else {
                strOptString4 = jSONObjectOptJSONObject6.optString("vast_xml");
                lpiVar2 = lpiVarC;
                wa40Var = wa40Var2;
                if (((Boolean) wa40Var.a(xa40.F9)).booleanValue()) {
                    z = false;
                } else {
                    z = false;
                }
                if (TextUtils.isEmpty(strOptString4)) {
                    if (!z) {
                        a850 a850Var2 = (a850) ey7Var.e;
                        a850Var2.getClass();
                        jg40 jg40Var2 = new jg40((Object) a850Var2, (byte) 7);
                        Executor executor2 = a850Var2.b;
                        y460VarH = ha50.h(ha50.h(lpiVarP, jg40Var2, executor2), new df40(a850Var2, jSONObjectOptJSONObject6, (byte) 5), executor2);
                    }
                    lpiVarP = ha50.c(ha50.i(y460VarH, ((Integer) wa40Var.a(xa40.K3)).intValue(), TimeUnit.SECONDS, (ScheduledExecutorService) ey7Var.g), Exception.class, new ry30((byte) 2), qp40.g);
                } else if (!z) {
                    zvz.W("Required field 'vast_xml' or 'html' is missing");
                }
                y460VarH = ey7Var.p(jSONObjectOptJSONObject6, fp50Var2, hp50Var);
                lpiVarP = ha50.c(ha50.i(y460VarH, ((Integer) wa40Var.a(xa40.K3)).intValue(), TimeUnit.SECONDS, (ScheduledExecutorService) ey7Var.g), Exception.class, new ry30((byte) 2), qp40.g);
            }
            lpiVarN = lpiVarN;
        } else {
            lpiVar2 = lpiVarC;
            lpiVarN2 = lpiVarN2;
            wa40Var = wa40Var2;
            lpiVarN = lpiVarN;
            lpiVarP = ey7Var.p(jSONObjectOptJSONObject3, fp50Var2, hp50Var);
        }
        if (((Boolean) wa40Var.a(xa40.Ac)).booleanValue()) {
            lpiVarE = ha50.e(new Bundle());
            break;
        }
        lpiVarE = ha50.e(new Bundle());
        break;
        f000Var = (f000) mxtVar.d;
        pp40Var2 = (pp40) f000Var.c;
        jSONArrayOptJSONArray3 = jSONObject.optJSONArray("custom_assets");
        if (jSONArrayOptJSONArray3 == null) {
            lpiVarG = ha50.e(Collections.EMPTY_LIST);
            i3 = 2;
        } else {
            arrayList = new ArrayList();
            length = jSONArrayOptJSONArray3.length();
            i2 = 0;
            while (i2 < length) {
                jSONObjectOptJSONObject4 = jSONArrayOptJSONArray3.optJSONObject(i2);
                if (jSONObjectOptJSONObject4 == null) {
                    futureG = f660.c;
                } else {
                    jSONArray = jSONArrayOptJSONArray3;
                    strOptString2 = jSONObjectOptJSONObject4.optString(LinkHeader.Parameters.Type);
                    i4 = length;
                    if ("string".equals(strOptString2)) {
                        futureG = ha50.e(new w750(strOptString, jSONObjectOptJSONObject4.optString("string_value")));
                    } else if (ContentType.Image.TYPE.equals(strOptString2)) {
                        ey7 ey7Var4 = (ey7) f000Var.d;
                        f000Var = f000Var;
                        futureG = ha50.g(ey7Var4.n(jSONObjectOptJSONObject4.optJSONObject("image_value"), ((zzben) ey7Var4.d).c), new af40(strOptString, (byte) 2), pp40Var2);
                    } else {
                        f000Var = f000Var;
                        futureG = f660.c;
                    }
                    arrayList.add(futureG);
                    i2++;
                    jSONArrayOptJSONArray3 = jSONArray;
                    length = i4;
                    f000Var = f000Var;
                }
                jSONArray = jSONArrayOptJSONArray3;
                i4 = length;
                arrayList.add(futureG);
                i2++;
                jSONArrayOptJSONArray3 = jSONArray;
                length = i4;
                f000Var = f000Var;
            }
            i3 = 2;
            lpiVarG = ha50.g(new h560(o160.t(arrayList), true), new ew30((byte) 10), pp40Var2);
        }
        if (jSONObject.optBoolean("enable_omid")) {
            lpiVarH2 = f660.c;
        } else {
            strOptString3 = jSONObjectOptJSONObject5.optString("omid_html");
            if (TextUtils.isEmpty(strOptString3)) {
                lpiVarH2 = f660.c;
            } else {
                lpiVarH2 = ha50.h(f660.c, new df40(ey7Var, strOptString3, (byte) 4), qp40.f);
            }
        }
        arrayList2 = new ArrayList();
        arrayList2.add(lpiVarB);
        arrayList2.add(lpiVarO);
        arrayList2.add(lpiVarH);
        final lpi lpiVar12 = lpiVarN;
        arrayList2.add(lpiVar12);
        final lpi lpiVar13 = lpiVarN2;
        arrayList2.add(lpiVar13);
        final lpi lpiVar14 = lpiVar2;
        arrayList2.add(lpiVar14);
        arrayList2.add(lpiVarP);
        arrayList2.add(lpiVarE);
        arrayList2.add(lpiVarG);
        if (((Boolean) qb40.d.c.a(xa40.b5)).booleanValue()) {
            arrayList2.add(lpiVarH2);
        } else {
            arrayList2.add(lpiVarH2);
        }
        o160 o160VarT2 = o160.t(arrayList2);
        final lpi lpiVar15 = lpiVarH2;
        final lpi lpiVar16 = lpiVarG;
        final lpi lpiVar17 = lpiVarH;
        final lpi lpiVar18 = lpiVarE;
        final lpi lpiVar19 = lpiVarP;
        Callable callable3 = new Callable(mxtVar, lpiVarB, lpiVarO, lpiVar13, lpiVar12, lpiVar14, jSONObject, lpiVar19, lpiVar18, lpiVar17, lpiVar15, lpiVar16) { // from class: n750
            public final /* synthetic */ lpi b;
            public final /* synthetic */ lpi c;
            public final /* synthetic */ lpi d;
            public final /* synthetic */ lpi e;
            public final /* synthetic */ lpi f;
            public final /* synthetic */ JSONObject g;
            public final /* synthetic */ lpi h;
            public final /* synthetic */ lpi i;
            public final /* synthetic */ lpi j;
            public final /* synthetic */ lpi k;
            public final /* synthetic */ lpi l;

            {
                this.b = lpiVarB;
                this.c = lpiVarO;
                this.d = lpiVar13;
                this.e = lpiVar12;
                this.f = lpiVar14;
                this.g = jSONObject;
                this.h = lpiVar19;
                this.i = lpiVar18;
                this.j = lpiVar17;
                this.k = lpiVar15;
                this.l = lpiVar16;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                JSONArray jSONArrayOptJSONArray5;
                List listT;
                JSONObject jSONObjectOptJSONObject10;
                lpi lpiVar110 = this.b;
                lpi lpiVar111 = this.c;
                lpi lpiVar112 = this.d;
                lpi lpiVar113 = this.e;
                lpi lpiVar114 = this.f;
                JSONObject jSONObject2 = this.g;
                lpi lpiVar115 = this.h;
                lpi lpiVar116 = this.i;
                lpi lpiVar117 = this.j;
                lpi lpiVar118 = this.k;
                lpi lpiVar20 = this.l;
                b650 b650Var = (b650) lpiVar110.get();
                List list = (List) lpiVar111.get();
                synchronized (b650Var) {
                    b650Var.e = list;
                }
                hd40 hd40Var = (hd40) lpiVar112.get();
                synchronized (b650Var) {
                    b650Var.s = hd40Var;
                }
                hd40 hd40Var2 = (hd40) lpiVar113.get();
                synchronized (b650Var) {
                    b650Var.t = hd40Var2;
                }
                dd40 dd40Var = (dd40) lpiVar114.get();
                synchronized (b650Var) {
                    b650Var.c = dd40Var;
                }
                JSONObject jSONObjectOptJSONObject11 = jSONObject2.optJSONObject("mute");
                if (jSONObjectOptJSONObject11 == null || (jSONArrayOptJSONArray5 = jSONObjectOptJSONObject11.optJSONArray("reasons")) == null || jSONArrayOptJSONArray5.length() <= 0) {
                    m160 m160Var = o160.c;
                    listT = g260.f;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i6 = 0; i6 < jSONArrayOptJSONArray5.length(); i6++) {
                        yn50 yn50VarR = ey7.r(jSONArrayOptJSONArray5.optJSONObject(i6));
                        if (yn50VarR != null) {
                            arrayList3.add(yn50VarR);
                        }
                    }
                    listT = o160.t(arrayList3);
                }
                synchronized (b650Var) {
                    b650Var.f = listT;
                }
                JSONObject jSONObjectOptJSONObject12 = jSONObject2.optJSONObject("mute");
                yn50 yn50VarR2 = (jSONObjectOptJSONObject12 == null || (jSONObjectOptJSONObject10 = jSONObjectOptJSONObject12.optJSONObject("default_reason")) == null) ? null : ey7.r(jSONObjectOptJSONObject10);
                synchronized (b650Var) {
                    b650Var.g = yn50VarR2;
                }
                gt40 gt40Var = (gt40) lpiVar115.get();
                if (gt40Var != null) {
                    synchronized (b650Var) {
                        b650Var.i = gt40Var;
                    }
                    View viewK = gt40Var.K();
                    synchronized (b650Var) {
                        b650Var.o = viewK;
                    }
                    ut40 ut40VarQ = gt40Var.q();
                    synchronized (b650Var) {
                        b650Var.b = ut40VarQ;
                    }
                }
                b650Var.h().putAll((Bundle) lpiVar116.get());
                gt40 gt40Var2 = (gt40) lpiVar117.get();
                if (gt40Var2 != null) {
                    synchronized (b650Var) {
                        b650Var.j = gt40Var2;
                    }
                    View viewK2 = gt40Var2.K();
                    synchronized (b650Var) {
                        b650Var.p = viewK2;
                    }
                }
                if (!((Boolean) qb40.d.c.a(xa40.b5)).booleanValue() || jSONObject2.optInt("template_id") == 3) {
                    gt40 gt40Var3 = (gt40) lpiVar118.get();
                    if (gt40Var3 != null) {
                        synchronized (b650Var) {
                            b650Var.k = gt40Var3;
                        }
                    }
                } else {
                    synchronized (b650Var) {
                        b650Var.m = lpiVar118;
                    }
                    sp40 sp40Var = new sp40();
                    synchronized (b650Var) {
                        b650Var.n = sp40Var;
                    }
                }
                for (w750 w750Var : (List) lpiVar20.get()) {
                    byte b = w750Var.a;
                    String str2 = w750Var.b;
                    if (b != 1) {
                        yc40 yc40Var = w750Var.d;
                        synchronized (b650Var) {
                            obw obwVar = b650Var.v;
                            if (yc40Var == null) {
                                obwVar.remove(str2);
                            } else {
                                obwVar.put(str2, yc40Var);
                            }
                        }
                    } else {
                        b650Var.d(str2, w750Var.c);
                    }
                }
                return b650Var;
            }
        };
        final x560 x560Var3 = new x560(o160VarT2, false, false);
        x560Var3.q = new w560(x560Var3, callable3, pp40Var);
        x560Var3.w();
        lpi[] lpiVarArr2 = new lpi[i3];
        lpiVarArr2[0] = lpiVar;
        lpiVarArr2[1] = x560Var3;
        g260 g260VarU2 = o160.u(lpiVarArr2);
        final lpi lpiVar110 = lpiVar;
        Callable callable4 = new Callable() { // from class: oh50
            /* JADX WARN: Code duplicated, block: B:53:0x0905  */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ph50 ph50Var;
                final byte b;
                gt40 gt40Var;
                final byte b2;
                ph50 ph50Var2 = this.b;
                x560 x560Var4 = x560Var3;
                lpi lpiVar111 = lpiVar110;
                zp50 zp50Var2 = zp50Var;
                fp50 fp50Var3 = fp50Var;
                JSONObject jSONObject2 = jSONObject;
                b650 b650Var = (b650) x560Var4.get();
                t850 t850Var = (t850) lpiVar111.get();
                qa40 qa40Var3 = xa40.d2;
                qb40 qb40Var2 = qb40.d;
                if (((Boolean) qb40Var2.c.a(qa40Var3)).booleanValue()) {
                    n830.k(g470.A, ph50Var2.f.c, fa50.RENDERING_WEBVIEW_CREATION_END.zza());
                }
                vu40 vu40Var = ph50Var2.a;
                tnt tntVar = new tnt(zp50Var2, fp50Var3, (String) null);
                vp40 vp40Var = new vp40(b650Var, (byte) 5);
                g620 g620Var = new g620((Object) jSONObject2, (Object) t850Var, (byte) 18);
                av40 av40Var = vu40Var.b;
                vu40 vu40Var2 = vu40Var.c;
                rl60 rl60VarB = rl60.b(new tv40((wl60) av40Var.C0, (byte) 9));
                lz40 lz40Var = new lz40(tntVar, (byte) 0);
                p550 p550Var = new p550(g620Var, (byte) 0);
                b050 b050Var = new b050(rl60.b(new ho40(lz40Var, p550Var, HttpConstants.CR)), (byte) 23);
                rl60 rl60VarB2 = rl60.b(new sf40(b050Var, (byte) 11));
                su40 su40Var = av40Var.j;
                v540 v540Var = coj.i;
                rl60 rl60VarB3 = rl60.b(new sx40(su40Var, rl60VarB2, v540Var));
                byte b3 = 0;
                rl60 rl60VarB4 = rl60.b(new ar40(rl60VarB, rl60.b(new kx40(av40Var.g, rl60VarB3, b3)), av40Var.c, rl60.b(new rx40(rl60VarB3, rl60VarB, b3)), av40Var.f));
                rl60 rl60VarB5 = rl60.b(new rx40(rl60VarB4, rl60VarB2, (byte) 2));
                rl60 rl60VarB6 = rl60.b(new bx40(vu40Var2.u, lz40Var, (byte) 1));
                rl60 rl60VarB7 = rl60.b(new b050(rl60VarB6, (byte) 4));
                int i6 = xl60.c;
                ArrayList arrayList3 = new ArrayList(1);
                ArrayList arrayList4 = new ArrayList(3);
                arrayList4.add(vu40Var2.C);
                arrayList4.add(vu40Var2.D);
                arrayList4.add(rl60VarB5);
                arrayList3.add(rl60VarB7);
                rl60 rl60VarB8 = rl60.b(new x050(new xl60(arrayList3, arrayList4), (byte) 3));
                rl60 rl60VarB9 = rl60.b(b0f.l);
                rl60 rl60VarB10 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 4));
                lz40 lz40Var2 = new lz40(tntVar, (byte) 3);
                lz40 lz40Var3 = new lz40(tntVar, (byte) 2);
                iu40 iu40Var = av40Var.g;
                rl60 rl60VarB11 = rl60.b(new ya50(iu40Var, (byte) 12));
                rl60 rl60VarB12 = rl60.b(iym.n);
                hu40 hu40Var = av40Var.R;
                rl60 rl60Var = av40Var.w0;
                rl60 rl60Var2 = av40Var.d;
                rl60 rl60VarB13 = rl60.b(new zw40(iu40Var, hu40Var, rl60VarB11, rl60VarB12, rl60Var, rl60Var2));
                rl60 rl60VarB14 = rl60.b(new gx40(iu40Var, av40Var.c, rl60Var2, lz40Var2, lz40Var, vu40Var2.y, rl60.b(new zw40(av40Var.G, av40Var.F, lz40Var, lz40Var3, rl60VarB13, vu40Var2.e)), new i650((byte) 1), new v540((byte) 29), av40Var.C, vu40Var2.z, vu40Var2.e, vu40Var2.H));
                ou40 ou40Var = new ou40(rl60VarB14, (byte) 23);
                b050 b050Var2 = new b050(rl60.b(new bx40(lz40Var, av40Var.P, (byte) 0)), (byte) 8);
                ArrayList arrayList5 = new ArrayList(4);
                ArrayList arrayList6 = new ArrayList(2);
                arrayList5.add(vu40Var2.E);
                arrayList6.add(vu40Var2.F);
                arrayList6.add(vu40Var2.G);
                arrayList5.add(rl60VarB10);
                arrayList5.add(ou40Var);
                arrayList5.add(b050Var2);
                rl60 rl60VarB15 = rl60.b(new x050(new xl60(arrayList5, arrayList6), (byte) 4));
                rl60 rl60VarB16 = rl60.b(new da50(av40Var.g, av40Var.v0, av40Var.x, lz40Var2, lz40Var, av40Var.E, v540Var));
                rl60 rl60VarB17 = rl60.b(new b050(rl60VarB16, (byte) 2));
                rl60 rl60VarB18 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 3));
                rl60 rl60VarB19 = rl60.b(new b050(rl60.b(new iy40(av40Var.r0, vu40Var2.d, (byte) 1)), (byte) 0));
                ou40 ou40Var2 = new ou40(rl60VarB14, (byte) 22);
                ArrayList arrayList7 = new ArrayList(5);
                ArrayList arrayList8 = new ArrayList(3);
                arrayList7.add(vu40Var2.I);
                arrayList7.add(vu40Var2.J);
                arrayList8.add(vu40Var2.K);
                arrayList8.add(vu40Var2.L);
                arrayList7.add(rl60VarB17);
                arrayList7.add(rl60VarB18);
                arrayList8.add(rl60VarB19);
                arrayList7.add(ou40Var2);
                rl60 rl60VarB20 = rl60.b(new x050(new xl60(arrayList7, arrayList8), (byte) 0));
                rl60 rl60VarB21 = rl60.b(new rx40(rl60VarB4, rl60VarB2, (byte) 1));
                rl60 rl60VarB22 = rl60.b(new b050(rl60VarB16, (byte) 3));
                rl60 rl60VarB23 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 6));
                rl60 rl60VarB24 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 9));
                rl60 rl60VarB25 = rl60.b(doj.j);
                b050 b050Var3 = new b050(rl60VarB25, (byte) 26);
                ArrayList arrayList9 = new ArrayList(2);
                ArrayList arrayList10 = new ArrayList(1);
                arrayList10.add(vu40Var2.Q);
                arrayList9.add(rl60VarB24);
                arrayList9.add(b050Var3);
                ou40 ou40Var3 = new ou40(rl60.b(new ho40(new xl60(arrayList9, arrayList10), lz40Var, (byte) 9)), HttpConstants.CR);
                ou40 ou40Var4 = new ou40(rl60VarB14, (byte) 25);
                sf40 sf40Var = new sf40(vp40Var, HttpConstants.CR);
                b050 b050Var4 = new b050(rl60.b(new bi40((sl60) sf40Var, (sl60) b050Var, (wl60) av40Var.c, (byte) 6)), (byte) 25);
                ArrayList arrayList11 = new ArrayList(7);
                ArrayList arrayList12 = new ArrayList(3);
                arrayList11.add(vu40Var2.M);
                arrayList11.add(vu40Var2.N);
                arrayList12.add(vu40Var2.O);
                arrayList12.add(vu40Var2.P);
                arrayList12.add(rl60VarB21);
                arrayList11.add(rl60VarB22);
                arrayList11.add(rl60VarB23);
                arrayList11.add(ou40Var3);
                arrayList11.add(ou40Var4);
                arrayList11.add(b050Var4);
                rl60 rl60VarB26 = rl60.b(new x050(new xl60(arrayList11, arrayList12), (byte) 2));
                ou40 ou40Var5 = new ou40(rl60VarB14, (byte) 27);
                ArrayList arrayList13 = new ArrayList(1);
                ArrayList arrayList14 = new ArrayList(1);
                arrayList14.add(vu40Var2.R);
                arrayList13.add(ou40Var5);
                rl60 rl60VarB27 = rl60.b(new x050(new xl60(arrayList13, arrayList14), (byte) 18));
                ou40 ou40Var6 = new ou40(rl60.b(new bx40(lz40Var, av40Var.G, (byte) 2)), (byte) 21);
                ArrayList arrayList15 = new ArrayList(1);
                new ArrayList(1).add(vu40Var2.S);
                arrayList15.add(ou40Var6);
                rl60 rl60VarB28 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 10));
                ArrayList arrayList16 = new ArrayList(1);
                ArrayList arrayList17 = new ArrayList(1);
                arrayList17.add(vu40Var2.T);
                arrayList16.add(rl60VarB28);
                rl60 rl60VarB29 = rl60.b(new x050(new xl60(arrayList16, arrayList17), (byte) 19));
                rl60 rl60VarB30 = rl60.b(new b050(rl60VarB6, (byte) 5));
                ou40 ou40Var7 = new ou40(rl60VarB14, (byte) 26);
                ArrayList arrayList18 = new ArrayList(7);
                ArrayList arrayList19 = new ArrayList(4);
                arrayList18.add(vu40Var2.U);
                arrayList19.add(vu40Var2.V);
                arrayList18.add(vu40Var2.W);
                arrayList18.add(vu40Var2.X);
                arrayList19.add(vu40Var2.Y);
                arrayList19.add(vu40Var2.Z);
                arrayList19.add(vu40Var2.a0);
                arrayList18.add(vu40Var2.b0);
                arrayList18.add(vu40Var2.c0);
                arrayList18.add(rl60VarB30);
                arrayList18.add(ou40Var7);
                rl60 rl60VarB31 = rl60.b(new x050(new xl60(arrayList18, arrayList19), (byte) 5));
                ou40 ou40Var8 = new ou40(rl60.b(new ou40(rl60VarB15, (byte) 12)), (byte) 29);
                rl60 rl60VarB32 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 8));
                ArrayList arrayList20 = new ArrayList(2);
                ArrayList arrayList21 = new ArrayList(1);
                arrayList21.add(vu40Var2.e0);
                arrayList20.add(ou40Var8);
                arrayList20.add(rl60VarB32);
                rl60 rl60VarB33 = rl60.b(new x050(new xl60(arrayList20, arrayList21), (byte) 9));
                List list = Collections.EMPTY_LIST;
                new ArrayList(1).add(vu40Var2.f0);
                rl60 rl60VarB34 = rl60.b(new b050(rl60VarB16, (byte) 1));
                ArrayList arrayList22 = new ArrayList(1);
                List list2 = Collections.EMPTY_LIST;
                arrayList22.add(rl60VarB34);
                rl60 rl60VarB35 = rl60.b(new kx40(rl60VarB9, av40Var.c, (byte) 5));
                ou40 ou40Var9 = new ou40(rl60VarB14, (byte) 24);
                ArrayList arrayList23 = new ArrayList(2);
                new ArrayList(1).add(vu40Var2.g0);
                arrayList23.add(rl60VarB35);
                arrayList23.add(ou40Var9);
                rl60 rl60VarB36 = rl60.b(new ou40(rl60VarB16, (byte) 28));
                ArrayList arrayList24 = new ArrayList(1);
                List list3 = Collections.EMPTY_LIST;
                arrayList24.add(rl60VarB36);
                lz40 lz40Var4 = new lz40(tntVar, (byte) 1);
                ar40 ar40Var = new ar40((wl60) lz40Var, (wl60) lz40Var4, (wl60) vu40Var2.v, (wl60) lz40Var3, (wl60) vu40Var2.f, (byte) 3);
                ArrayList arrayList25 = new ArrayList(1);
                ArrayList arrayList26 = new ArrayList(1);
                arrayList26.add(vu40Var2.i0);
                arrayList25.add(vu40Var2.j0);
                ae40 ae40Var = new ae40(lz40Var2, lz40Var, rl60VarB8, rl60VarB31, vu40Var2.h0, ar40Var, rl60VarB9, new x050(new xl60(arrayList25, arrayList26), (byte) 6), rl60VarB27);
                p550 p550Var2 = new p550(g620Var, (byte) 1);
                rl60 rl60VarB37 = rl60.b(new s650(p550Var2, av40Var.f));
                rl60 rl60VarB38 = rl60.b(new rx40(rl60VarB4, rl60VarB2, (byte) 3));
                List list4 = Collections.EMPTY_LIST;
                ArrayList arrayList27 = new ArrayList(2);
                arrayList27.add(vu40Var2.k0);
                arrayList27.add(rl60VarB38);
                rl60 rl60VarB39 = rl60.b(new bi40((wl60) vu40Var2.u, (wl60) new xl60(list4, arrayList27), (wl60) lz40Var, (byte) 5));
                rl60 rl60Var3 = vu40Var2.u;
                l550 l550Var = vu40Var2.w;
                rl60 rl60Var4 = av40Var.C;
                su40 su40Var2 = av40Var.j;
                q050 q050Var = vu40Var2.d;
                rl60 rl60Var5 = av40Var.f;
                b050 b050Var5 = new b050(rl60.b(new o550(rl60Var3, l550Var, p550Var, p550Var2, sf40Var, rl60Var4, rl60VarB26, rl60VarB20, rl60VarB29, lz40Var, su40Var2, q050Var, rl60VarB4, rl60VarB37, rl60Var5, rl60VarB39, av40Var.G, vu40Var2.e, av40Var.H, rl60VarB12, av40Var.H0)), (byte) 24);
                rl60 rl60VarB40 = rl60.b(new tv40((wl60) su40Var2, (byte) 16));
                rl60 rl60Var6 = av40Var.c;
                rl60 rl60VarB41 = rl60.b(new kb40(rl60VarB40, rl60Var6, rl60Var3, rl60Var5, (byte) 5));
                rl60 rl60Var7 = vu40Var2.A;
                kb40 kb40Var = new kb40(rl60Var7, p550Var2, rl60VarB41, b050Var5);
                s650 s650Var = new s650(rl60Var7, p550Var2);
                rl60 rl60VarB42 = rl60.b(new sf40(new t550(sf40Var, (byte) 0), (byte) 12));
                o650 o650Var = new o650(av40Var.R, vu40Var2.d, b050Var, sf40Var, kb40Var, s650Var, rl60Var6, rl60VarB42);
                bn50 bn50Var = new bn50();
                rl60 rl60VarB43 = rl60.b(new f850(lz40Var4, bn50Var, sf40Var, (byte) 1));
                rl60 rl60VarB44 = rl60.b(new f850(lz40Var4, bn50Var, sf40Var, (byte) 0));
                rl60 rl60VarB45 = rl60.b(new kb40(lz40Var4, bn50Var, sf40Var, av40Var.x, (byte) 8));
                rl60 rl60VarB46 = rl60.b(new ho40(bn50Var, sf40Var, (byte) 16));
                iu40 iu40Var2 = av40Var.g;
                rl60 rl60VarB47 = rl60.b(new kb40(iu40Var2, sf40Var, o650Var, bn50Var, (byte) 7));
                bn50.a(bn50Var, rl60.b(new y550(ae40Var, rl60Var6, sf40Var, b050Var5, o650Var, b050Var, l550Var, rl60VarB43, rl60VarB44, rl60VarB45, rl60VarB46, rl60VarB47, new iy40(iu40Var2, vu40Var2.d, (byte) 3), av40Var.C, su40Var2, iu40Var2, rl60VarB42, rl60VarB25, av40Var.I0)));
                rl60 rl60Var8 = vu40Var2.l0;
                rl60 rl60Var9 = vu40Var2.d0;
                rl60 rl60VarB48 = rl60.b(new o650(rl60VarB20, rl60VarB15, rl60Var8, rl60VarB33, rl60Var9, lz40Var, lz40Var3, rl60VarB13));
                rl60 rl60VarB49 = rl60.b(new b850(av40Var.c, rl60VarB41, rl60.b(new bx40(vu40Var2.u, lz40Var, (byte) 3)), rl60VarB13, (byte) 0));
                rl60 rl60VarB50 = rl60.b(new dy40(rl60VarB20, rl60VarB15, vu40Var2.l0, rl60VarB33, rl60Var9, rl60VarB29, av40Var.x, av40Var.G, av40Var.E, rl60VarB13));
                if (((Boolean) qb40Var2.c.a(qa40Var3)).booleanValue()) {
                    g470.A.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ph50Var = ph50Var2;
                    ph50Var.f.c.putLong(fa50.RENDERING_AD_COMPONENT_CREATION_END.zza(), jCurrentTimeMillis);
                    ph50Var.f.c.putLong(fa50.RENDERING_CONFIGURE_WEBVIEW_START.zza(), jCurrentTimeMillis);
                } else {
                    ph50Var = ph50Var2;
                }
                h650 h650Var = (h650) vu40Var2.a.c;
                av50.b(h650Var);
                av50.b(b650Var);
                av50.b(t850Var);
                th40 th40Var = new th40(h650Var, b650Var, t850Var, rl60.a(rl60VarB47));
                if (((ce40) th40Var.c) != null) {
                    ((t850) th40Var.d).c("/nativeAdCustomClick", th40Var);
                }
                q850 q850Var = (q850) rl60VarB48.g();
                n150 n150Var = q850Var.b;
                o850 o850Var = t850Var.a;
                Objects.requireNonNull(n150Var);
                p850 p850Var = new p850(n150Var, (byte) 0);
                w050 w050Var = q850Var.a;
                t150 t150Var = q850Var.c;
                y150 y150Var = q850Var.d;
                t250 t250Var = q850Var.e;
                synchronized (o850Var) {
                    o850Var.b = w050Var;
                    o850Var.c = t150Var;
                    o850Var.d = y150Var;
                    o850Var.e = t250Var;
                    o850Var.f = p850Var;
                }
                fp50 fp50Var4 = q850Var.f;
                hp50 hp50Var3 = q850Var.g;
                yw40 yw40Var = q850Var.h;
                synchronized (t850Var) {
                    z460 z460Var = t850Var.m;
                    if (z460Var == null) {
                        b = 1;
                    } else {
                        b = 1;
                        gi40 gi40Var = new gi40(t850Var, fp50Var4, hp50Var3, yw40Var, (byte) 7);
                        z460Var.k(new d660(z460Var, gi40Var, (byte) 0), t850Var.e);
                    }
                }
                final z750 z750Var = (z750) rl60VarB49.g();
                gt40 gt40VarM = b650Var.m();
                yw40 yw40Var2 = z750Var.d;
                tx40 tx40Var = z750Var.b;
                Executor executor3 = z750Var.a;
                j450 j450Var = z750Var.c;
                if (gt40VarM != null) {
                    j450Var.V1(gt40VarM.K());
                    j450Var.O1(new x750(gt40VarM, (byte) 0), executor3);
                    j450Var.O1(new x750(gt40VarM, b), executor3);
                    j450Var.O1(tx40Var, executor3);
                    tx40Var.b = gt40VarM;
                    wt40 wt40VarW = gt40VarM.W();
                    if (!((Boolean) qb40Var2.c.a(xa40.M9)).booleanValue() || wt40VarW == null) {
                        b2 = 0;
                    } else {
                        wt40VarW.i("/click");
                        o450 o450Var = wt40VarW.l;
                        ze40 ze40Var = if40.a;
                        b2 = 0;
                        wt40VarW.b("/click", new bf40(o450Var, yw40Var2, (byte) 0));
                        wt40VarW.g(yw40Var2, null, null);
                    }
                    gt40VarM.c1("/trackActiveViewUnit", new jf40() { // from class: y750
                        @Override // defpackage.jf40
                        public final void f(Object obj, Map map) {
                            byte b4 = b2;
                            z750 z750Var2 = z750Var;
                            switch (b4) {
                                case 0:
                                    tx40 tx40Var2 = z750Var2.b;
                                    tx40Var2.f = true;
                                    tx40Var2.a();
                                    break;
                                default:
                                    z750Var2.b.f = false;
                                    break;
                            }
                        }
                    });
                    gt40VarM.c1("/untrackActiveViewUnit", new jf40() { // from class: y750
                        @Override // defpackage.jf40
                        public final void f(Object obj, Map map) {
                            byte b4 = b;
                            z750 z750Var2 = z750Var;
                            switch (b4) {
                                case 0:
                                    tx40 tx40Var2 = z750Var2.b;
                                    tx40Var2.f = true;
                                    tx40Var2.a();
                                    break;
                                default:
                                    z750Var2.b.f = false;
                                    break;
                            }
                        }
                    });
                }
                v850 v850Var = (v850) rl60VarB50.g();
                y850 y850Var = ph50Var.e;
                synchronized (b650Var) {
                    gt40Var = b650Var.j;
                }
                v850Var.getClass();
                u850 u850Var = y850Var.a;
                n150 n150Var2 = v850Var.b;
                Objects.requireNonNull(n150Var2);
                p850 p850Var2 = new p850(n150Var2, b);
                w050 w050Var2 = v850Var.a;
                t150 t150Var2 = v850Var.c;
                y150 y150Var2 = v850Var.d;
                t250 t250Var2 = v850Var.e;
                n450 n450Var = v850Var.f;
                synchronized (u850Var) {
                    synchronized (u850Var) {
                        u850Var.b = w050Var2;
                        u850Var.c = t150Var2;
                        u850Var.d = y150Var2;
                        u850Var.e = t250Var2;
                        u850Var.f = p850Var2;
                    }
                    if (((Boolean) qb40Var2.c.a(xa40.N9)).booleanValue() && gt40Var != null && gt40Var.W() != null) {
                        wt40 wt40VarW3 = gt40Var.W();
                        wt40VarW3.c(v850Var.j, v850Var.i, v850Var.h);
                        wt40VarW3.g(v850Var.j, v850Var.i, v850Var.g);
                    }
                    if (((Boolean) qb40Var2.c.a(qa40Var3)).booleanValue()) {
                        n830.k(g470.A, ph50Var.f.c, fa50.RENDERING_CONFIGURE_WEBVIEW_END.zza());
                    }
                    return (x550) bn50Var.g();
                }
                u850Var.g = n450Var;
                if (((Boolean) qb40Var2.c.a(xa40.N9)).booleanValue()) {
                    wt40 wt40VarW4 = gt40Var.W();
                    wt40VarW4.c(v850Var.j, v850Var.i, v850Var.h);
                    wt40VarW4.g(v850Var.j, v850Var.i, v850Var.g);
                }
                if (((Boolean) qb40Var2.c.a(qa40Var3)).booleanValue()) {
                    n830.k(g470.A, ph50Var.f.c, fa50.RENDERING_CONFIGURE_WEBVIEW_END.zza());
                }
                return (x550) bn50Var.g();
            }
        };
        x560 x560Var4 = new x560(g260VarU2, true, false);
        x560Var4.q = new w560(x560Var4, callable4, this.b);
        x560Var4.w();
        return x560Var4;
    }
}
