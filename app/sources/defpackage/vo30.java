package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzden;
import com.google.android.gms.internal.ads.zzdwr;
import com.google.android.gms.internal.ads.zzfaw;
import com.google.android.gms.internal.ads.zzhs;
import com.google.android.gms.wearable.internal.zzas;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vo30 implements i33, iys, i340, c660, tp40, zsk, or50, a350, au40, wd50, zt40, d550, uj50, b5o, ga60, ji60, c060, o33, g750, spi {
    public final /* synthetic */ byte b;
    public final Object c;

    public vo30(vd40 vd40Var) {
        Context context;
        this.b = (byte) 5;
        this.c = vd40Var;
        try {
            context = (Context) ngn.E3(vd40Var.h());
        } catch (RemoteException | NullPointerException e) {
            zvz.U("", e);
            context = null;
        }
        if (context != null) {
            try {
                ((vd40) this.c).c0(new ngn(new wsk(context)));
            } catch (RemoteException e2) {
                zvz.U("", e2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [io40] */
    @Override // defpackage.or50
    public Object a(Object obj) {
        zp50 zp50Var = (zp50) obj;
        ym30 ym30Var = ((nz40) this.c).d;
        Map map = ym30Var.b;
        Map map2 = ym30Var.a;
        for (yp50 yp50Var : (ArrayList) zp50Var.b.e) {
            String str = yp50Var.a;
            JSONObject jSONObject = yp50Var.b;
            if (map2.containsKey(str) && jSONObject != null) {
                qw40 qw40Var = (qw40) map2.get(str);
                switch (qw40Var.a) {
                    case 0:
                        if (jSONObject == null) {
                            continue;
                        } else if (((Boolean) qb40.d.c.a(xa40.S8)).booleanValue()) {
                            ec50 ec50Var = (ec50) qw40Var.b;
                            synchronized (ec50Var) {
                                ec50Var.p = jSONObject;
                            }
                        } else {
                            continue;
                        }
                        break;
                    default:
                        ((io40) ((m330) qw40Var.b).d).a(jSONObject.optBoolean("npa_reset") ? -1 : jSONObject.optBoolean("npa"), jSONObject.optLong("timestamp"));
                        break;
                }
            } else if (map.containsKey(str) && jSONObject != null) {
                dw40 dw40Var = (dw40) map.get(str);
                HashMap map3 = new HashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObject.optString(next);
                    if (strOptString != null) {
                        map3.put(next, strOptString);
                    }
                }
                dw40Var.a(map3);
            }
        }
        return zp50Var;
    }

    @Override // defpackage.tp40, defpackage.pr50
    /* JADX INFO: renamed from: b */
    public void mo425b() {
        switch (this.b) {
            case 6:
                ((uh40) this.c).d.H();
                return;
            case 13:
                ((e840) this.c).c();
                return;
            case 18:
                synchronized (((mxt) this.c)) {
                    break;
                }
                return;
            default:
                synchronized (((dp50) this.c)) {
                    ((dp50) this.c).e = null;
                    break;
                }
                return;
        }
    }

    @Override // defpackage.c660
    public void c(Object obj) {
        switch (this.b) {
            case 4:
                t450 t450Var = (t450) this.c;
                bg40 bg40Var = (bg40) obj;
                synchronized (t450Var) {
                    t450Var.R1(new vo30((Object) bg40Var, (byte) 12));
                }
                return;
            case 8:
                do40.l.remove((lpi) this.c);
                return;
            default:
                String str = (String) obj;
                synchronized (this) {
                    pb50 pb50Var = (pb50) this.c;
                    pb50Var.c = true;
                    g470.A.getClass();
                    pb50Var.d((int) (SystemClock.elapsedRealtime() - ((pb50) this.c).d), true, "com.google.android.gms.ads.MobileAds", "");
                    ((pb50) this.c).i.execute(new m650((Object) this, (Object) str, (byte) 2));
                    break;
                }
                return;
        }
    }

    @Override // defpackage.ga60
    public kg60 d(Class cls) {
        for (int i = 0; i < 2; i++) {
            ga60 ga60Var = ((ga60[]) this.c)[i];
            if (ga60Var.e(cls)) {
                return ga60Var.d(cls);
            }
        }
        k530.o("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.ga60
    public boolean e(Class cls) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 22:
                for (int i = 0; i < 2; i++) {
                    if (((ga60[]) obj)[i].e(cls)) {
                        return true;
                    }
                }
                return false;
            default:
                for (int i2 = 0; i2 < 2; i2++) {
                    if (((ji60[]) obj)[i2].e(cls)) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // defpackage.i340
    public void f(byte[] bArr, byte[] bArr2) {
        m340 m340Var = (m340) this.c;
        int i = m340Var.p0;
        int i2 = m340Var.I;
        int i3 = (i & (~i2)) ^ m340Var.J1;
        int i4 = m340Var.b1;
        int i5 = (((i3 | i4) ^ m340Var.r0) ^ m340Var.m0) ^ m340Var.T;
        int i6 = m340Var.c;
        int i7 = ((((m340Var.k1 | i6) ^ m340Var.Q0) | i2) ^ m340Var.W1) ^ m340Var.S0;
        int i8 = m340Var.k;
        int i9 = ((i7 & i8) ^ m340Var.L1) ^ m340Var.R;
        m340Var.R = i9;
        int i10 = (m340Var.m1 ^ m340Var.A0) ^ m340Var.E;
        int i11 = m340Var.a;
        int i12 = i10 & i11;
        int i13 = m340Var.k0;
        int i14 = ~i12;
        int i15 = i13 & i14;
        int i16 = i13 & i12;
        int i17 = m340Var.c0;
        int i18 = (~i16) & i17;
        int i19 = (~(i14 & i11)) & i13;
        int i20 = m340Var.e2;
        int i21 = i10 | i20;
        int i22 = m340Var.h2;
        int i23 = i22 ^ i21;
        int i24 = m340Var.M;
        int i25 = i23 ^ i24;
        int i26 = m340Var.e1;
        int i27 = ~i10;
        int i28 = i26 & i27;
        int i29 = i22 ^ (i28 & i24);
        int i30 = m340Var.g;
        int i31 = ~i30;
        int i32 = i20 & i27;
        int i33 = m340Var.h0;
        int i34 = (i33 ^ i32) & i24;
        int i35 = i10 | i11;
        int i36 = (~(((~i35) & i13) ^ i35)) & i17;
        int i37 = i10 ^ (i13 & i35);
        int i38 = i24 | (i37 ^ (i17 & i12));
        int i39 = i35 | i17;
        int i40 = i35 ^ i15;
        int i41 = i40 ^ i17;
        int i42 = ~i11;
        int i43 = ~i17;
        int i44 = i10 & i42;
        int i45 = m340Var.X1;
        int i46 = i45 ^ ((i44 ^ i19) & i43);
        int i47 = i44 ^ i13;
        int i48 = i24 | (i40 ^ (i44 & i43));
        int i49 = i13 & i44;
        int i50 = (~(i12 ^ i49)) & i17;
        int i51 = ~i24;
        int i52 = i10 ^ i11;
        int i53 = i13 & i52;
        int i54 = (~i52) & i13;
        int i55 = m340Var.i0;
        int i56 = i44 ^ i16;
        int i57 = i52 ^ i49;
        int i58 = (i56 ^ i50) & i51;
        int i59 = i54 ^ i12;
        int i60 = i41 ^ i58;
        int i61 = i47 ^ (i17 & i37);
        int i62 = i55 & i27;
        int i63 = m340Var.o;
        int i64 = (~(i10 ^ ((i10 ^ ((i55 ^ i62) & i24)) & i31))) & i63;
        int i65 = i11 & i27;
        int i66 = i13 & i65;
        int i67 = i24 | ((i10 ^ i19) ^ ((~i66) & i17));
        int i68 = i17 & i66;
        int i69 = i24 | ((i52 ^ i66) ^ i18);
        int i70 = (i57 ^ ((i65 ^ i66) & i17)) ^ i48;
        int i71 = m340Var.U;
        int i72 = m340Var.r1 ^ ((i67 ^ i61) ^ (i71 & i70));
        m340Var.r1 = i72;
        int i73 = m340Var.f2 | i72;
        int i74 = m340Var.y0;
        int i75 = ~i72;
        int i76 = i74 & i75;
        int i77 = m340Var.b2;
        int i78 = i72 | i77;
        int i79 = m340Var.j ^ (i60 ^ (i71 & (~((i59 ^ i68) ^ ((i45 ^ (i17 & i65)) & i51)))));
        m340Var.j = i79;
        int i80 = m340Var.E1;
        int i81 = i79 & i80;
        int i82 = m340Var.l1;
        int i83 = ~i82;
        int i84 = i81 ^ m340Var.H1;
        int i85 = ~i80;
        int i86 = i79 & i85;
        int i87 = i86 ^ i82;
        int i88 = m340Var.L0;
        int i89 = (~i87) & i88;
        int i90 = i88 & i87;
        int i91 = i86 & i88;
        int i92 = i80 ^ i79;
        int i93 = ~i88;
        int i94 = i92 ^ m340Var.V1;
        int i95 = i88 & i94;
        int i96 = i88 & (~i94);
        int i97 = i80 | i79;
        int i98 = ~i79;
        int i99 = i97 & i98;
        int i100 = i88 | i99;
        int i101 = (i99 ^ m340Var.i2) & i88;
        int i102 = i97 ^ m340Var.I0;
        int i103 = i80 ^ (i79 & i83);
        int i104 = i98 & i80;
        int i105 = (i57 ^ ((i12 ^ i19) | i17)) & i51;
        int i106 = i25 ^ (i29 & i31);
        int i107 = i104 & i83;
        int i108 = (i79 ^ i107) ^ m340Var.c2;
        int i109 = i88 | (i79 ^ i82);
        int i110 = m340Var.w1;
        int i111 = i30 | (i110 ^ ((i110 ^ i10) & i51));
        int i112 = i30 | (i62 ^ m340Var.n0);
        int i113 = i63 & (i62 ^ (i30 | (i22 ^ (i62 & i24))));
        int i114 = m340Var.H;
        int i115 = (i106 ^ i113) ^ i114;
        m340Var.S0 = i115;
        int i116 = ~i115;
        int i117 = m340Var.P;
        int i118 = ~i117;
        int i119 = m340Var.f0;
        int i120 = i115 & i118;
        int i121 = i119 & i120;
        int i122 = m340Var.n ^ (i120 ^ i119);
        int i123 = i117 | i115;
        int i124 = i119 & (~i123);
        int i125 = m340Var.d;
        int i126 = (i115 ^ i124) & i125;
        int i127 = i119 & i123;
        int i128 = m340Var.y1 ^ ((~i124) & i125);
        int i129 = i123 ^ i119;
        int i130 = i125 | i129;
        int i131 = i123 ^ m340Var.B1;
        int i132 = i115 & i117;
        int i133 = i125 | i132;
        int i134 = (i132 ^ i119) ^ i125;
        int i135 = i115 & (~i132);
        int i136 = i119 ^ ((m340Var.u0 ^ i135) | i125);
        int i137 = m340Var.U1 ^ i135;
        int i138 = (~i137) & i125;
        int i139 = i117 ^ i115;
        int i140 = i125 | (i139 ^ i127);
        int i141 = i119 & i139;
        int i142 = ~i125;
        int i143 = i125 & (~((i123 & i116) ^ i141));
        int i144 = i125 | (i123 ^ (i119 & (~i139)));
        int i145 = i115 ^ m340Var.B0;
        int i146 = i145 ^ m340Var.x1;
        int i147 = i125 & i116;
        int i148 = i115 ^ (i119 & i116);
        int i149 = i125 | i148;
        int i150 = ((i12 ^ i53) ^ ((i65 ^ i19) & i17)) ^ i105;
        int i151 = m340Var.x0 & i27;
        int i152 = i33 ^ i151;
        int i153 = i152 & i24;
        int i154 = m340Var.t0 ^ i152;
        int i155 = i20 ^ i28;
        int i156 = i30 | (i155 ^ i153);
        int i157 = (i26 ^ i151) & i24;
        int i158 = i10 ^ i13;
        int i159 = (i158 ^ i39) ^ i69;
        int i160 = m340Var.l ^ (i150 ^ (i71 & (~((i158 ^ i36) ^ i38))));
        m340Var.l = i160;
        int i161 = i10 | i55;
        int i162 = m340Var.O0 ^ i161;
        int i163 = i162 ^ i34;
        int i164 = m340Var.w;
        int i165 = i63 & (~(i163 ^ (i30 | ((i164 ^ i161) & i51))));
        int i166 = m340Var.D ^ (((i155 ^ (i24 & (i10 | i26))) ^ i111) ^ i64);
        m340Var.D = i166;
        int i167 = i5 ^ i166;
        int i168 = m340Var.v0 ^ (m340Var.R0 | i166);
        int i169 = i168 & i75;
        int i170 = i72 & (~i168);
        int i171 = m340Var.j1;
        int i172 = ~i166;
        int i173 = m340Var.g1 ^ (i171 & i172);
        int i174 = (i173 ^ i169) ^ i2;
        m340Var.I = i174;
        int i175 = (i173 ^ i170) ^ m340Var.T1;
        m340Var.T1 = i175;
        int i176 = m340Var.H0 ^ (m340Var.P1 & i172);
        int i177 = i176 & i75;
        int i178 = i72 & (~i176);
        int i179 = i5 & i172;
        int i180 = m340Var.L;
        int i181 = ~i180;
        int i182 = i5 & i166;
        int i183 = ~i182;
        int i184 = i166 & i183;
        int i185 = i166 | i5;
        int i186 = m340Var.q1 ^ (i166 | m340Var.d1);
        m340Var.k0 = (i186 ^ i177) ^ i13;
        int i187 = (i186 ^ i178) ^ m340Var.a0;
        m340Var.a0 = i187;
        int i188 = ~i5;
        int i189 = m340Var.j0 ^ (i159 ^ (i71 & (i46 ^ (((m340Var.s1 ^ i10) ^ m340Var.q0) & i51))));
        m340Var.j0 = i189;
        int i190 = m340Var.F;
        int i191 = i190 | i189;
        int i192 = m340Var.p;
        int i193 = ~i189;
        int i194 = i192 & i193;
        int i195 = i192 & i189;
        int i196 = (~i195) & i190;
        int i197 = i189 ^ m340Var.D1;
        int i198 = m340Var.x;
        int i199 = i189 & (~i198);
        int i200 = i192 & i199;
        int i201 = ~i199;
        int i202 = i189 & i201;
        int i203 = (~i202) & i190;
        int i204 = i192 & i201;
        int i205 = i189 & i198;
        int i206 = i205 ^ i192;
        int i207 = m340Var.K1;
        int i208 = m340Var.h;
        int i209 = (~(i207 ^ (i194 & i190))) & i208;
        int i210 = i205 ^ i195;
        int i211 = i210 & i190;
        int i212 = ~i190;
        int i213 = i208 & (i210 ^ (i210 & i212));
        int i214 = m340Var.N;
        int i215 = i214 | i213;
        int i216 = i208 & (i197 ^ ((i205 ^ i194) & i190));
        int i217 = i198 ^ i189;
        int i218 = i192 & (~i217) & i190;
        int i219 = i208 & ((i217 ^ i194) ^ i211);
        int i220 = (i217 ^ (i206 & i190)) ^ m340Var.G1;
        int i221 = i189 & i183;
        int i222 = i198 & i193;
        int i223 = i199 ^ i194;
        int i224 = (i223 ^ ((~i222) & i190)) & i208;
        int i225 = (~(i222 ^ i194)) & i190;
        int i226 = ~i214;
        int i227 = m340Var.Y ^ (((i206 ^ i191) ^ i219) ^ (((i202 ^ i225) ^ i224) & i226));
        m340Var.Y = i227;
        int i228 = i222 | i189;
        int i229 = (i203 ^ (i208 & ((i228 ^ i195) ^ i196))) | i214;
        int i230 = m340Var.C;
        int i231 = (i220 ^ i229) ^ i230;
        m340Var.s1 = i231;
        int i232 = ((((i199 ^ i204) ^ i225) ^ i209) ^ ((((i228 ^ i200) ^ i218) ^ i216) & i226)) ^ i17;
        m340Var.c0 = i232;
        int i233 = m340Var.G ^ (((i223 ^ ((i217 ^ i195) & i212)) ^ ((~(i222 ^ (i192 & i222))) & i208)) ^ i215);
        m340Var.G = i233;
        int i234 = (i162 ^ i157) ^ i156;
        int i235 = ((i154 ^ (i30 | ((i55 ^ i28) & i24))) ^ i165) ^ m340Var.d0;
        m340Var.d0 = i235;
        int i236 = m340Var.W;
        int i237 = ~i235;
        int i238 = i236 & i237;
        int i239 = ~m340Var.N0;
        int i240 = m340Var.Z ^ (i234 ^ (i63 & ((i24 & (~i161)) ^ i112)));
        m340Var.Z = i240;
        int i241 = m340Var.M1 ^ i240;
        int i242 = m340Var.f;
        int i243 = m340Var.B;
        int i244 = i243 | i242 | i240;
        int i245 = i72 | i244;
        int i246 = ~i242;
        int i247 = ~i243;
        int i248 = i246 & i240;
        int i249 = (i248 ^ i243) ^ i72;
        int i250 = (~i248) & i240;
        int i251 = i72 | i250;
        int i252 = i77 ^ ((i250 ^ i243) & i75);
        int i253 = (i250 ^ i244) & i75;
        int i254 = (i243 | i248) ^ i76;
        int i255 = i242 ^ i240;
        int i256 = i255 & i247;
        int i257 = ((i240 & i242) ^ i256) ^ i73;
        m340Var.H0 = i248 ^ i256;
        int i258 = (i86 ^ (i86 & i83)) ^ i91;
        int i259 = i72 | (i255 ^ (i240 & i247));
        int i260 = i242 & (~i240);
        int i261 = i243 | i260;
        int i262 = i242 ^ i261;
        int i263 = i72 | i262;
        m340Var.t0 = i262 ^ (i248 & i75);
        int i264 = i260 | i240;
        int i265 = i264 & i247;
        int i266 = i265 ^ i245;
        m340Var.h0 = i266;
        int i267 = i248 & i247;
        m340Var.G1 = (i264 ^ i267) ^ (i72 | (i255 ^ i265));
        m340Var.J1 = (i72 | (i255 ^ (i260 & i247))) ^ i241;
        int i268 = (i260 ^ i267) ^ i72;
        int i269 = (i114 & (~((m340Var.r & (~m340Var.b)) & (~m340Var.z)))) ^ m340Var.C0;
        int i270 = m340Var.l0;
        int i271 = (m340Var.Z0 ^ (i269 | i270)) ^ m340Var.m;
        int i272 = m340Var.X0;
        int i273 = ~i272;
        int i274 = m340Var.K;
        int i275 = ~i274;
        int i276 = m340Var.e;
        int i277 = i271 & i276;
        int i278 = m340Var.u;
        int i279 = i278 ^ i277;
        int i280 = i276 ^ i271;
        int i281 = m340Var.i1;
        int i282 = ((i271 & (~i281)) ^ i281) | i274;
        int i283 = m340Var.s0 ^ i277;
        int i284 = m340Var.Q1;
        int i285 = i271 & (~i284);
        int i286 = (i281 ^ i285) | i274;
        int i287 = i230 | (i283 ^ i286);
        int i288 = m340Var.U0 ^ (i271 & (~i278));
        int i289 = i274 | (i271 & m340Var.a1);
        int i290 = (i271 & (~i276)) ^ i284;
        int i291 = i272 ^ (i271 & (~m340Var.z1));
        int i292 = ~i230;
        int i293 = i281 ^ (i271 & i284);
        m340Var.Q1 = i293;
        int i294 = i230 | (m340Var.z0 ^ i293);
        int i295 = m340Var.g0;
        int i296 = (i288 ^ i282) ^ i294;
        int i297 = (i290 ^ i289) ^ i287;
        int i298 = (i297 ^ ((~i296) & i295)) ^ i270;
        m340Var.l0 = i298;
        int i299 = i81 & i83;
        int i300 = i97 ^ i299;
        int i301 = i97 ^ i107;
        int i302 = i258 ^ (i115 | (i79 ^ i101));
        int i303 = i84 ^ i90;
        int i304 = ~i298;
        int i305 = i190 & i304;
        int i306 = ~i305;
        int i307 = i214 & i306;
        int i308 = (i305 ^ i214) & i237;
        int i309 = i214 & i305 & i237;
        int i310 = i306 & i190;
        int i311 = i214 & (~i310);
        int i312 = i235 | i311;
        int i313 = i298 ^ i190;
        int i314 = i214 & i313;
        int i315 = (i313 ^ i214) & i237;
        int i316 = (i305 ^ (i214 & (~i313))) ^ i238;
        int i317 = m340Var.V;
        int i318 = (~i316) & i317;
        int i319 = i235 | (i190 ^ (i214 & (i298 & i190)));
        int i320 = i214 & i304;
        int i321 = (((i92 ^ i109) ^ ((i79 ^ i96) & i116)) ^ (i298 & (~i302))) ^ i271;
        m340Var.m = i321;
        int i322 = ((i104 ^ i299) ^ i89) & i116;
        int i323 = i235 & i239;
        int i324 = (i87 ^ i100) ^ (i115 | (i102 & i93));
        int i325 = (i324 ^ (((i301 ^ (i92 & i93)) ^ ((i300 ^ i101) & i116)) & i304)) ^ i10;
        m340Var.E = i325;
        int i326 = i298 | i190;
        int i327 = m340Var.o1 ^ i326;
        int i328 = i310 ^ i311;
        int i329 = i317 & (~(i328 ^ (i235 & (~i327))));
        int i330 = i235 | i327;
        int i331 = i313 ^ i307;
        int i332 = i317 & (i331 ^ (i235 & (~i326)));
        int i333 = i214 & i298;
        int i334 = (i324 ^ (i298 & (~((i94 ^ (i103 & i93)) ^ ((i301 ^ i95) & i116))))) ^ m340Var.A;
        m340Var.A = i334;
        int i335 = i227 & i334;
        int i336 = i174 ^ i334;
        m340Var.I0 = i336;
        int i337 = i174 & i334;
        int i338 = ~i334;
        int i339 = i174 & i338;
        int i340 = ~i174;
        int i341 = i334 | i174;
        int i342 = i298 ^ i320;
        m340Var.O ^= (i303 ^ i322) ^ (i298 & (i108 | i115));
        int i343 = i298 ^ m340Var.t1;
        int i344 = i317 & (i343 ^ i315);
        int i345 = i298 & i212;
        int i346 = (((i331 ^ i312) ^ (i317 & (~(i345 ^ i333)))) ^ (i88 | ((i305 ^ i309) ^ (i317 & ((i305 ^ i314) ^ ((i345 ^ m340Var.v1) & i237)))))) ^ m340Var.i;
        m340Var.i = i346;
        m340Var.u1 = ((((i345 ^ i314) ^ i308) ^ i318) ^ (((i326 ^ ((i345 ^ (i214 & i345)) & i237)) ^ i329) & i93)) ^ i295;
        int i347 = i190 | i345;
        int i348 = ((i88 | ((i320 ^ i319) ^ (i317 & (~(i342 ^ ((i347 ^ i214) & i237)))))) ^ ((i343 ^ i323) ^ i344)) ^ i55;
        m340Var.i0 = i348;
        int i349 = i325 | i348;
        m340Var.m1 = i348 ^ i349;
        int i350 = ~i325;
        int i351 = i348 & i350;
        m340Var.p0 = i351;
        m340Var.U0 = (~i231) & i348;
        m340Var.b = i349;
        int i352 = i326 ^ (i214 & i347);
        int i353 = ((((i328 ^ (i235 | i352)) ^ (i317 & (i352 ^ i330))) & i93) ^ (((i345 ^ i307) ^ (i342 & i237)) ^ i332)) ^ i8;
        m340Var.k = i353;
        int i354 = i334 & i340;
        int i355 = i166 & i188;
        int i356 = i185 & i172;
        int i357 = i179 & i181;
        int i358 = ~i295;
        int i359 = (i297 ^ (i296 & i358)) ^ m340Var.b0;
        m340Var.b0 = i359;
        int i360 = (i166 ^ i359) & i181;
        int i361 = i359 & i182;
        int i362 = i361 & i181;
        int i363 = i167 ^ (i359 & i167);
        int i364 = i359 & i172;
        int i365 = i364 & i180;
        int i366 = i359 & i188;
        int i367 = (i179 ^ i359) ^ i180;
        int i368 = i166 ^ i364;
        int i369 = (((i167 ^ (i368 & i181)) ^ (i189 & (i359 ^ (i180 | i368)))) ^ ((((i184 ^ i366) ^ ((i167 ^ (i359 & i355)) & i181)) ^ (i189 & (i366 ^ i357))) | i208)) ^ i6;
        m340Var.c = i369;
        int i370 = (~i175) & i369;
        m340Var.j1 = i370;
        m340Var.a1 = i370;
        int i371 = i339 & i369;
        int i372 = ~i369;
        int i373 = i336 & i372;
        int i374 = ~i354;
        int i375 = ~i353;
        int i376 = i189 & ((i182 ^ i364) ^ i357);
        int i377 = i167 ^ i361;
        int i378 = i359 & i5;
        int i379 = i208 | (i362 ^ (i189 & (i378 ^ i365)));
        int i380 = i189 & (~((i166 ^ (i359 & i179)) ^ (i180 | i184)));
        int i381 = (((i377 ^ (i180 & (~(i356 ^ (i359 & i183))))) ^ i221) ^ i379) ^ i276;
        m340Var.e = i381;
        m340Var.N0 = i321 & i381;
        int i382 = i381 & i334;
        int i383 = i227 & i382;
        m340Var.h1 = i382 ^ i335;
        int i384 = i381 & i338;
        int i385 = ~i384;
        int i386 = i381 & i385;
        int i387 = i227 & (~i386);
        int i388 = i227 & i385;
        int i389 = i227 & i384;
        m340Var.r = i389;
        m340Var.t1 = i334 ^ i389;
        m340Var.R0 = i384 ^ i383;
        m340Var.N1 = i334 ^ i388;
        int i390 = ~i381;
        int i391 = i227 & i390;
        m340Var.s = i381 ^ i391;
        int i392 = i334 ^ i381;
        m340Var.K1 = i392;
        int i393 = i363 ^ (i180 | i378);
        int i394 = i355 ^ i359;
        m340Var.s0 = i392 ^ i388;
        m340Var.q1 = i382 ^ (i227 & (~i392));
        m340Var.J0 = i386 ^ (i227 & i392);
        int i395 = i334 | i381;
        m340Var.c2 = i395 ^ i389;
        m340Var.m0 = i395 ^ i387;
        m340Var.L1 = i392 ^ i391;
        m340Var.B0 = i395 ^ i391;
        int i396 = i334 & i390;
        m340Var.z = i396;
        m340Var.R1 = i227 & i396;
        m340Var.M1 = i396 ^ i389;
        int i397 = i396 | i381;
        m340Var.H1 = i397;
        int i398 = i227 & i397;
        m340Var.y1 = i392 ^ i398;
        m340Var.B1 = i334 ^ i398;
        int i399 = i359 & (~i184);
        int i400 = i180 | (i167 ^ i399);
        int i401 = ~i208;
        int i402 = ((((i377 ^ i400) ^ i380) & i401) ^ (i393 ^ i376)) ^ m340Var.q;
        m340Var.q = i402;
        int i403 = (~i233) & i402;
        m340Var.r0 = i233 ^ i403;
        int i404 = i233 ^ i402;
        m340Var.Z0 = i402 & i233;
        int i405 = (i182 ^ i399) ^ i360;
        int i406 = ((((i394 ^ ((i5 ^ i359) & i181)) ^ (i189 & i405)) & i401) ^ (i367 ^ (i189 & (~i405)))) ^ i164;
        m340Var.w = i406;
        int i407 = i348 | i406;
        m340Var.W = i407 ^ i351;
        int i408 = ~i348;
        m340Var.Q0 = i325 | (i407 & i408);
        int i409 = i406 & i348;
        m340Var.o1 = i409;
        int i410 = i325 | i409;
        m340Var.P1 = i407 ^ i410;
        int i411 = (~i409) & i348;
        m340Var.A0 = i411;
        m340Var.C1 = i411 ^ i325;
        m340Var.q0 = i406 ^ i351;
        int i412 = i406 ^ i348;
        m340Var.E0 = i412;
        m340Var.D0 = i409 ^ (i325 | i412);
        m340Var.Y0 = i407 ^ (i412 & i350);
        int i413 = i406 & i408;
        m340Var.g1 = i413 ^ i410;
        int i414 = i413 & i350;
        m340Var.e0 = i348 ^ i414;
        m340Var.p1 = i414;
        m340Var.z0 = i414 ^ i412;
        int i415 = (i291 ^ ((i271 & i273) & i275)) ^ (i230 | (i293 ^ m340Var.K0));
        int i416 = (i280 ^ i286) ^ ((i279 ^ (i285 & i275)) & i292);
        int i417 = i369 & i374 & i375;
        int i418 = (i135 ^ i121) ^ i147;
        int i419 = i137 ^ ((i132 ^ i141) & i142);
        int i420 = (i416 ^ (i295 & (~i415))) ^ m340Var.X;
        m340Var.X = i420;
        int i421 = i146 ^ (i420 | i136);
        int i422 = (i418 ^ (i420 | (i148 ^ i143))) & i85;
        int i423 = ~i420;
        int i424 = ((i134 ^ (i129 & i423)) ^ (i80 | ((i124 ^ i144) ^ (i420 | i130)))) ^ i63;
        m340Var.o = i424;
        m340Var.w0 = i424 | i325;
        m340Var.O1 = (~i424) & i349;
        int i425 = (((i145 ^ i140) ^ (i420 | i419)) ^ (i80 | (i133 ^ (i420 | i138)))) ^ i11;
        m340Var.a = i425;
        int i426 = ~i425;
        m340Var.I1 = i346 & (~(i233 & i426));
        int i427 = i232 & i426;
        m340Var.Z1 = i427;
        m340Var.h2 = i427;
        int i428 = i232 & i425;
        m340Var.c1 = i428;
        m340Var.W0 = i325 & (~i428);
        m340Var.o0 = i427;
        m340Var.v0 = i425 & i403;
        m340Var.Y1 = i404 & i426;
        m340Var.x1 = i427 & i325;
        int i429 = i353 | i371;
        m340Var.V0 = i427;
        m340Var.K = (i421 ^ (i80 | (i128 ^ (i122 & i423)))) ^ i274;
        int i430 = (((i131 ^ i126) ^ (i149 & i423)) ^ i422) ^ i4;
        m340Var.b1 = i430;
        int i431 = i430 & i354;
        int i432 = i431 & i372;
        int i433 = i369 | (i354 ^ i430);
        int i434 = i430 & i174;
        int i435 = i337 ^ i434;
        int i436 = i435 & i372;
        int i437 = i430 & (i334 | i339);
        int i438 = i369 | i437;
        int i439 = (~i341) & i430;
        int i440 = i336 ^ i439;
        m340Var.u0 = i440;
        int i441 = (i440 ^ i373) & i375;
        int i442 = i430 & i340;
        int i443 = i336 ^ i442;
        int i444 = i369 | (i174 ^ i434);
        int i445 = ((i430 & i339) ^ i433) | i353;
        int i446 = (((i434 ^ i354) & i372) ^ i435) & i375;
        int i447 = (i369 | i430) & i353;
        int i448 = i174 ^ ((~i336) & i430);
        int i449 = i369 | i448;
        int i450 = i448 ^ (i369 | i442);
        m340Var.C0 = i450;
        int i451 = i439 ^ i354;
        int i452 = i336 ^ (i430 & i338);
        m340Var.w1 = i452;
        int i453 = (i440 ^ (i369 | (i334 ^ i431))) ^ i417;
        int i454 = i369 ^ i370;
        int i455 = (i240 ^ i265) ^ i263;
        int i456 = i240 ^ i253;
        int i457 = i452 ^ i444;
        int i458 = i353 | i457;
        int i459 = i353 | (i452 ^ i436);
        int i460 = (i174 ^ (i430 & i374)) & i372;
        m340Var.O0 = i460;
        int i461 = i354 ^ i437;
        int i462 = m340Var.J ^ (i416 ^ (i415 & i358));
        m340Var.J = i462;
        int i463 = (i252 ^ (i462 | i257)) & i9;
        int i464 = ~i462;
        int i465 = i268 ^ (i456 & i464);
        m340Var.n0 = i465;
        m340Var.x0 = i249 ^ (i462 | i260);
        int i466 = m340Var.t;
        int i467 = i466 & i464;
        m340Var.T0 = i467;
        int i468 = (~i467) & i466;
        m340Var.D1 = i125 | i468;
        int i469 = i243 | i468;
        int i470 = i119 & i469;
        int i471 = i119 & (i467 ^ (i467 & i247));
        m340Var.z1 = i471;
        int i472 = i451 ^ i459;
        int i473 = ((i455 ^ (((i255 ^ i261) ^ i259) & i464)) ^ i463) ^ i30;
        m340Var.g = i473;
        int i474 = i473 | i231;
        int i475 = (i231 ^ i474) & i348;
        m340Var.b2 = i475;
        m340Var.f2 = i475;
        m340Var.W1 = i187 & (~((~i473) & i348));
        m340Var.X1 = i474 & i408;
        m340Var.K0 = i348 | i474;
        int i476 = i119 & (i462 ^ i243);
        int i477 = i462 & i247;
        m340Var.e2 = (~i160) & (i471 ^ (i125 | ((i119 & (~(i466 ^ i477))) ^ i466)));
        int i478 = (i465 ^ (i9 & (~(i266 ^ (i462 | (i265 ^ i78)))))) ^ m340Var.F1;
        m340Var.F1 = i478;
        int i479 = ~i478;
        m340Var.N = (((i460 ^ i445) & i479) ^ (i457 ^ i447)) ^ i214;
        m340Var.T = ((i453 & i479) ^ ((i461 ^ i449) ^ i429)) ^ i5;
        m340Var.X0 = i369 & i479;
        m340Var.E1 = ((i478 | (i432 ^ i441)) ^ ((i443 ^ i438) ^ i446)) ^ i80;
        m340Var.H = ((i450 ^ i458) ^ (i478 | i472)) ^ i9;
        m340Var.v1 = i454 & i479;
        m340Var.y0 = ((i240 ^ i251) ^ (i462 | i254)) & i9;
        int i480 = i462 ^ i466;
        m340Var.d1 = i480;
        int i481 = i480 ^ m340Var.d2;
        m340Var.U1 = i481 ^ i119;
        m340Var.d2 = i119 | i481;
        int i482 = i462 & (~i466);
        m340Var.i1 = i482;
        m340Var.g2 = (i482 ^ i243) ^ i119;
        int i483 = m340Var.P0 ^ i482;
        m340Var.P0 = i483;
        int i484 = (i483 ^ i470) & i142;
        int i485 = i482 & i247;
        m340Var.i2 = i485;
        int i486 = i482 ^ i469;
        m340Var.e1 = i484 ^ ((i467 ^ i485) ^ (i119 & (~i486)));
        m340Var.g0 = i119 & i486;
        m340Var.k1 = ((i467 ^ i477) ^ i476) & i142;
        m340Var.n = i119 & (~i477);
        int i487 = i467 ^ (i243 | i462);
        m340Var.V1 = i487;
        m340Var.A1 = i487 | i119;
    }

    @Override // defpackage.i33
    public void g0(int i) {
        ((l06) this.c).g0(i);
    }

    @Override // defpackage.spi
    public /* bridge */ /* synthetic */ void h(Object obj) {
        ((q74) obj).b((zzas) this.c);
    }

    @Override // defpackage.i33
    public void h0(Bundle bundle) {
        ((l06) this.c).i1();
    }

    @Override // defpackage.o33
    public void j(ict ictVar) {
        Status status = (Status) ictVar;
        int i = status.b;
        Object obj = this.c;
        if (i == 0 || i == 4001) {
            ((hey) obj).b(null);
        } else {
            ((hey) obj).a(new ApiException(status));
        }
    }

    @Override // defpackage.uj50
    public void k(cz40 cz40Var) {
        switch (this.b) {
            case 18:
                synchronized (((mxt) this.c)) {
                    ((mxt) this.c).d = cz40Var.f;
                    cz40Var.a();
                    break;
                }
                return;
            default:
                b950 b950Var = (b950) cz40Var;
                synchronized (((dp50) this.c)) {
                    try {
                        ((dp50) this.c).e = b950Var;
                        if (((Boolean) qb40.d.c.a(xa40.x3)).booleanValue()) {
                            b950Var.s.a = ((dp50) this.c).d;
                        }
                        ((dp50) this.c).e.a();
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }

    @Override // defpackage.wd50
    public lpi l(zzbud zzbudVar) {
        md50 md50Var = (md50) this.c;
        synchronized (md50Var.c) {
            try {
                byte b = md50Var.i;
                if (b != 1 && b != 2) {
                    return ha50.d(new zzdwr(2));
                }
                if (md50Var.d) {
                    return md50Var.b;
                }
                md50Var.i = (byte) 2;
                md50Var.d = true;
                md50Var.f = zzbudVar;
                md50Var.g.checkAvailabilityAndConnect();
                sp40 sp40Var = md50Var.b;
                sp40Var.b.k(new ld50(md50Var, (byte) 0), qp40.g);
                return md50Var.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        z8x z8xVar = new z8x(new hpk(heyVar, (byte) 27));
        d270 d270Var = (d270) ((mp50) mh1Var).getService();
        PendingIntent pendingIntent = (PendingIntent) this.c;
        Parcel parcelE1 = d270Var.E1();
        rq40.b(parcelE1, pendingIntent);
        parcelE1.writeStrongBinder(z8xVar);
        d270Var.n3(73, parcelE1);
    }

    @Override // defpackage.zt40
    public void o(int i, boolean z, String str, String str2) {
        gt40 gt40Var = ((eu30) this.c).e;
        if (gt40Var != null) {
            gt40Var.k0();
        }
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        gi40 gi40Var = (gi40) this.c;
        if (exc instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
        ((rc2) gi40Var.e).u(2025, -1L, exc);
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        switch (this.b) {
            case 4:
                t450 t450Var = (t450) this.c;
                String message = th.getMessage();
                synchronized (t450Var) {
                    t450Var.R1(new m860(message, (byte) 4));
                }
                return;
            case 8:
                do40.l.remove((lpi) this.c);
                return;
            default:
                synchronized (this) {
                    pb50 pb50Var = (pb50) this.c;
                    pb50Var.c = true;
                    g470.A.getClass();
                    pb50Var.d((int) (SystemClock.elapsedRealtime() - ((pb50) this.c).d), false, "com.google.android.gms.ads.MobileAds", "Internal Error.");
                    ((pb50) this.c).e.b(new Exception());
                    break;
                }
                return;
        }
    }

    @Override // defpackage.zsk
    public void t(uc50 uc50Var) {
        try {
            ((wj40) this.c).l(uc50Var.o());
        } catch (RemoteException e) {
            zvz.U("", e);
        }
    }

    @Override // defpackage.d550
    public void y(boolean z, Context context, d150 d150Var) throws zzden {
        Object obj = ((qg50) this.c).b;
        try {
            ((oq50) obj).b(z);
            try {
                ((oq50) obj).a.t0(new ngn(context));
            } catch (Throwable th) {
                throw new zzfaw(th);
            }
        } catch (zzfaw e) {
            throw new zzden(e.getCause());
        }
    }

    @Override // defpackage.spi
    public void q() {
    }

    @Override // defpackage.ji60
    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public ui60 mo665d(Class cls) {
        for (int i = 0; i < 2; i++) {
            ji60 ji60Var = ((ji60[]) this.c)[i];
            if (ji60Var.e(cls)) {
                return ji60Var.mo665d(cls);
            }
        }
        k530.o("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.c060
    /* JADX INFO: renamed from: b */
    public Object mo550b() {
        return (vo30) this.c;
    }

    public /* synthetic */ vo30(gu60 gu60Var, zh8 zh8Var) {
        this.b = (byte) 28;
        this.c = zh8Var;
    }

    public /* synthetic */ vo30(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        gu60 gu60VarG;
        z270 z270Var;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 11:
                ((w250) obj).e0((q940) obj2);
                break;
            case 12:
                ((s450) obj).a((bg40) obj2);
                break;
            case 20:
                qr50 qr50Var = (qr50) obj2;
                ((xr50) obj).l((ur50) qr50Var.b, qr50Var.c);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ow60 ow60Var = (ow60) obj;
                int i = fq60.Z;
                zzhs zzhsVar = ((at60) obj2).f;
                ow60Var.getClass();
                if (zzhsVar != null && (z270Var = zzhsVar.i) != null) {
                    gu60VarG = ow60Var.j(z270Var);
                } else {
                    gu60VarG = ow60Var.g();
                }
                ow60Var.i(gu60VarG, 10, new sz50((byte) 10));
                break;
            default:
                ((ku60) obj).m((zh8) obj2);
                break;
        }
    }
}
