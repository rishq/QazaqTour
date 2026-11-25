package defpackage;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.google.android.gms.auth.blockstore.RetrieveBytesRequest;
import com.google.android.gms.common.internal.zab;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ug10 implements wg10, wao, iys, qr30, i340, up40, zsk, c660, a350, zc40, spi, wd50, zt40, f560, or50, OnCompleteListener, g750 {
    public final /* synthetic */ byte b;
    public Object c;

    public ug10(byte b) {
        this.b = b;
        switch (b) {
            case 9:
                break;
            case 21:
                this.c = new ArrayDeque();
                break;
            default:
                this.c = ByteBuffer.allocate(8);
                break;
        }
    }

    @Override // defpackage.up40, defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 7:
                hh40 hh40Var = (hh40) obj;
                zvz.N("Getting a new session for JS Engine.");
                hh40Var.getClass();
                ((sp40) ((uh40) this.c).a).a(new yh40(hh40Var));
                break;
            case 11:
                ((w250) obj).M0((q940) this.c);
                break;
            default:
                ((ku60) obj).g((r670) this.c);
                break;
        }
    }

    @Override // defpackage.f560, defpackage.c060
    /* JADX INFO: renamed from: b */
    public lpi mo550b() {
        Bundle bundle;
        HashMap map;
        l260 l260VarA;
        hm50 hm50Var = (hm50) this.c;
        qa40 qa40Var = xa40.Aa;
        qb40 qb40Var = qb40.d;
        boolean zBooleanValue = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue();
        dq50 dq50Var = hm50Var.e;
        String lowerCase = zBooleanValue ? dq50Var.f.toLowerCase(Locale.ROOT) : dq50Var.f;
        if (((Boolean) qb40Var.c.a(xa40.C1)).booleanValue()) {
            qb50 qb50Var = hm50Var.h;
            synchronized (qb50Var) {
                bundle = new Bundle(qb50Var.b);
            }
        } else {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        ArrayList arrayList = new ArrayList();
        boolean zBooleanValue2 = ((Boolean) qb40Var.c.a(xa40.L1)).booleanValue();
        cj50 cj50Var = hm50Var.c;
        if (zBooleanValue2) {
            String str = hm50Var.j;
            synchronized (cj50Var) {
                try {
                    l260 l260VarA2 = cj50Var.a(str, lowerCase);
                    l260 l260VarC = cj50Var.c(lowerCase);
                    map = new HashMap();
                    for (Map.Entry entry : (i260) l260VarA2.entrySet()) {
                        String str2 = (String) entry.getKey();
                        if (l260VarC.containsKey(str2)) {
                            fj50 fj50Var = (fj50) l260VarC.get(str2);
                            List list = (List) entry.getValue();
                            map.put(str2, new fj50(str2, fj50Var.b, fj50Var.c, fj50Var.d, (list == null || list.isEmpty()) ? new Bundle() : (Bundle) list.get(0)));
                        }
                    }
                    wx30 wx30VarN = l260VarC.entrySet().n();
                    while (wx30VarN.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) wx30VarN.next();
                        String str3 = (String) entry2.getKey();
                        if (!map.containsKey(str3) && ((fj50) entry2.getValue()).d) {
                            map.put(str3, (fj50) entry2.getValue());
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            hm50Var.c(arrayList, map);
        } else {
            for (Map.Entry entry3 : (i260) cj50Var.a(hm50Var.j, lowerCase).entrySet()) {
                String str4 = (String) entry3.getKey();
                arrayList.add(hm50Var.a(str4, (List) entry3.getValue(), hm50Var.e.d.n.getBundle(str4), true, true));
            }
            cj50 cj50Var2 = hm50Var.c;
            synchronized (cj50Var2) {
                l260VarA = TextUtils.isEmpty(g470.A.g.d().n().e) ? l260.h : l260.a(cj50Var2.b);
            }
            hm50Var.c(arrayList, l260VarA);
        }
        o160 o160VarT = o160.t(arrayList);
        y240 y240Var = new y240(arrayList, bundle2, (byte) 11);
        pp40 pp40Var = hm50Var.a;
        x560 x560Var = new x560(o160VarT, true, false);
        x560Var.q = new w560(x560Var, y240Var, pp40Var);
        x560Var.w();
        return x560Var;
    }

    @Override // defpackage.c660
    public /* bridge */ /* synthetic */ void c(Object obj) {
        ((nz40) this.c).f.J0(true);
    }

    @Override // defpackage.wao
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l = (Long) obj;
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.c)) {
            ((ByteBuffer) this.c).position(0);
            messageDigest.update(((ByteBuffer) this.c).putLong(l.longValue()).array());
        }
    }

    @Override // defpackage.i340
    public void f(byte[] bArr, byte[] bArr2) {
        m340 m340Var = (m340) this.c;
        int i = (m340Var.V1 ^ m340Var.g0) ^ m340Var.k1;
        int i2 = m340Var.l;
        int i3 = i | i2;
        int i4 = m340Var.J;
        int i5 = (((m340Var.J1 | i4) ^ m340Var.t0) ^ m340Var.y0) ^ m340Var.U;
        int i6 = m340Var.a;
        int i7 = i6 & i5;
        int i8 = m340Var.c0;
        int i9 = i7 ^ i8;
        int i10 = i5 ^ i6;
        int i11 = i10 ^ i8;
        int i12 = m340Var.E;
        int i13 = ~i12;
        int i14 = (~(i8 & i10)) & i12;
        int i15 = ((i5 | i6) ^ m340Var.o0) ^ m340Var.x1;
        int i16 = m340Var.V0 ^ i5;
        int i17 = (~i16) & i12;
        int i18 = (~i5) & i6;
        int i19 = m340Var.Z1 ^ i18;
        int i20 = i19 & i12;
        int i21 = ~i18;
        int i22 = i6 & i21;
        int i23 = (~i22) & i8;
        int i24 = (i22 ^ m340Var.c1) ^ m340Var.W0;
        int i25 = i8 & i21;
        int i26 = (i18 ^ i25) & i12;
        int i27 = i8 & i18;
        int i28 = (~(i5 ^ i25)) & i12;
        int i29 = ~i6;
        int i30 = i5 & i29;
        int i31 = i12 & (i10 ^ (i8 & (i30 | i6)));
        int i32 = i8 & i30;
        int i33 = i5 ^ i32;
        int i34 = (~i33) & i12;
        int i35 = m340Var.h2 ^ i30;
        int i36 = i12 | i35;
        int i37 = (i30 ^ ((~i30) & i8)) & i12;
        int i38 = (i6 ^ i32) | i12;
        int i39 = i8 & i5;
        int i40 = m340Var.t;
        int i41 = i40 & i4;
        int i42 = i41 ^ m340Var.i2;
        int i43 = m340Var.f0;
        int i44 = (m340Var.P0 ^ (i43 & i42)) ^ m340Var.D1;
        int i45 = m340Var.B;
        int i46 = i41 & (~i45);
        int i47 = i43 & (~(m340Var.d1 ^ i46));
        int i48 = i7 ^ i23;
        int i49 = i27 ^ i17;
        int i50 = i48 ^ i28;
        int i51 = i33 ^ i14;
        int i52 = i34 ^ i11;
        int i53 = i19 ^ i36;
        int i54 = i33 ^ (i12 | (i18 ^ i32));
        int i55 = i5 ^ i37;
        int i56 = (i22 ^ i39) ^ (i32 & i12);
        int i57 = m340Var.i1 ^ i47;
        int i58 = m340Var.d;
        int i59 = ((m340Var.U1 ^ (i58 | i57)) ^ m340Var.e2) ^ m340Var.M;
        m340Var.M = i59;
        int i60 = ~i24;
        int i61 = m340Var.k0;
        int i62 = (i54 ^ (i59 & i60)) & i61;
        int i63 = ~i49;
        int i64 = m340Var.b;
        int i65 = i64 | i59;
        int i66 = m340Var.o1;
        int i67 = i66 ^ i65;
        int i68 = m340Var.o;
        int i69 = i68 | i67;
        int i70 = m340Var.i0;
        int i71 = i68 | (i64 ^ (i59 & i70));
        int i72 = m340Var.P1;
        int i73 = ~i59;
        int i74 = m340Var.z0;
        int i75 = i74 ^ (i72 & i73);
        int i76 = m340Var.g;
        int i77 = ~i76;
        int i78 = m340Var.Y0 | i59;
        int i79 = m340Var.W;
        int i80 = i68 | (i79 ^ i78);
        int i81 = (i74 ^ (m340Var.Q0 & i73)) ^ m340Var.w0;
        int i82 = (m340Var.m1 & i73) ^ i12;
        int i83 = ~i68;
        int i84 = i68 | (m340Var.p0 & i73);
        int i85 = m340Var.j0 ^ ((i51 ^ (i59 & i63)) ^ ((~(i56 ^ (i59 & (~i15)))) & i61));
        m340Var.j0 = i85;
        int i86 = (m340Var.D0 ^ i59) ^ m340Var.O1;
        int i87 = ((i52 ^ (i59 & (~i55))) ^ i62) ^ m340Var.j;
        m340Var.j = i87;
        int i88 = m340Var.S0 ^ (i86 ^ (((i66 ^ (m340Var.p1 & i73)) ^ i69) & i77));
        m340Var.S0 = i88;
        int i89 = m340Var.E1;
        int i90 = i35 & i13;
        int i91 = i11 ^ i26;
        int i92 = i11 ^ i20;
        int i93 = i11 ^ (i10 & i13);
        m340Var.n0 = i89 | i88;
        int i94 = (~(i91 ^ (i59 & i92))) & i61;
        int i95 = i68 | (i59 & m340Var.q0);
        int i96 = (i75 ^ i71) & i77;
        int i97 = ((i53 ^ (i59 & i50)) ^ (((i59 & (~(i90 ^ i16))) ^ (i9 ^ i31)) & i61)) ^ m340Var.r1;
        m340Var.r1 = i97;
        m340Var.z1 = ((i93 ^ (i59 & (~(i19 ^ i38)))) ^ i94) ^ i2;
        int i98 = (i81 ^ (i76 | (((m340Var.C1 & i73) ^ i12) ^ (i82 & i83)))) ^ m340Var.D;
        m340Var.D = i98;
        int i99 = i85 | i98;
        int i100 = ~i85;
        int i101 = ((i76 | ((m340Var.e0 | i59) ^ i95)) ^ ((i72 ^ (m340Var.A0 | i59)) ^ i80)) ^ m340Var.d0;
        m340Var.d0 = i101;
        int i102 = m340Var.N;
        int i103 = ~i102;
        int i104 = (((i79 ^ (m340Var.g1 | i59)) ^ i84) ^ i96) ^ m340Var.Z;
        m340Var.Z = i104;
        int i105 = ~i104;
        int i106 = ((m340Var.g2 ^ (((m340Var.T0 ^ i46) ^ (i43 & i46)) | i58)) ^ i3) ^ m340Var.y;
        m340Var.y = i106;
        int i107 = m340Var.F1;
        int i108 = i107 | i106;
        int i109 = m340Var.c;
        int i110 = i109 | i106;
        int i111 = m340Var.T1;
        int i112 = ~i111;
        int i113 = i107 | i110;
        int i114 = ~i109;
        int i115 = i111 | i110;
        int i116 = i106 ^ i109;
        int i117 = i111 | i116;
        int i118 = ~i107;
        int i119 = i116 ^ m340Var.j1;
        int i120 = m340Var.G;
        int i121 = i120 | ((i116 ^ i117) ^ i113);
        int i122 = m340Var.O;
        int i123 = ~i122;
        int i124 = i116 ^ i111;
        int i125 = m340Var.q;
        int i126 = i125 & i106;
        int i127 = i106 ^ i120;
        int i128 = i127 ^ i125;
        m340Var.I0 = i128;
        int i129 = i125 & (~(i120 | i106));
        int i130 = i129 ^ m340Var.Y1;
        int i131 = m340Var.i;
        int i132 = (~i130) & i131;
        int i133 = i110 & i114;
        int i134 = i106 & i114;
        int i135 = i134 & i112;
        int i136 = (i116 ^ i135) ^ m340Var.X0;
        int i137 = ~i120;
        int i138 = (((i106 ^ i135) ^ (i107 | (i133 ^ i135))) ^ (i136 & i137)) | i122;
        int i139 = i106 & i109;
        int i140 = i109 & (~i139);
        int i141 = i111 | i140;
        int i142 = i107 | i141;
        int i143 = i140 ^ i115;
        int i144 = i110 & i112;
        int i145 = i111 | i139;
        int i146 = i112 & i139;
        int i147 = ((((i139 ^ i144) ^ i107) ^ (((i106 ^ i146) ^ ((i139 ^ i146) & i118)) & i137)) ^ (i122 | (((i143 & i118) ^ i106) ^ ((i143 ^ (i116 & i118)) & i137)))) ^ i40;
        m340Var.t = i147;
        int i148 = ((i106 ^ i117) ^ (i119 & i118)) ^ i121;
        int i149 = i124 ^ i142;
        int i150 = ~i106;
        int i151 = i109 & i150;
        int i152 = i151 ^ m340Var.a1;
        int i153 = m340Var.L0 ^ ((((i110 ^ i145) ^ ((i134 ^ i144) & i118)) ^ (i120 | (i152 ^ m340Var.v1))) ^ i138);
        m340Var.L0 = i153;
        int i154 = i153 | i88;
        int i155 = ~i153;
        int i156 = i88 & i155;
        int i157 = i87 | (i156 ^ (i89 & i154));
        int i158 = ~i87;
        m340Var.T0 = i154 & i158;
        int i159 = i88 ^ i154;
        int i160 = m340Var.L ^ (((i152 ^ ((i133 ^ i141) & i118)) ^ i120) ^ (i148 & i123));
        m340Var.L = i160;
        int i161 = i160 ^ i98;
        int i162 = i161 & i100;
        int i163 = i161 ^ i85;
        int i164 = (i160 & i98) ^ i99;
        int i165 = ~i160;
        int i166 = i98 & i165;
        int i167 = (~i166) & i98;
        int i168 = i166 & i100;
        int i169 = i98 ^ i168;
        int i170 = i166 ^ i85;
        int i171 = ~i98;
        int i172 = i160 & i171;
        int i173 = i85 | i172;
        int i174 = i172 & i100;
        int i175 = (i98 | i172) & i100;
        int i176 = i98 | i160;
        int i177 = i176 ^ i175;
        m340Var.o0 = i177;
        int i178 = i85 | i176;
        int i179 = i151 & i118;
        int i180 = ((i149 ^ (i120 | i179)) ^ (i122 | (i179 ^ ((i141 ^ i108) & i137)))) ^ m340Var.p;
        m340Var.p = i180;
        int i181 = i106 & i120;
        int i182 = i120 & i150;
        int i183 = (~((i181 ^ i126) ^ (i182 | i6))) & i131;
        int i184 = i120 & (~i182);
        int i185 = i184 & i29;
        int i186 = i106 ^ (i125 & (~i184));
        int i187 = (~(i106 ^ (i6 | i184))) & i131;
        int i188 = i125 & i182;
        int i189 = (i182 ^ m340Var.Z0) | i6;
        int i190 = i106 & i137;
        int i191 = (i182 ^ (i125 & i190)) | i6;
        int i192 = m340Var.r0 ^ i191;
        int i193 = ~i61;
        int i194 = i190 ^ i129;
        m340Var.P = (((i186 ^ i189) ^ ((~(i194 ^ i185)) & i131)) ^ (i61 | (m340Var.v0 ^ (i131 & i194)))) ^ m340Var.P;
        int i195 = i120 | i190;
        int i196 = (i128 ^ (i6 | i194)) ^ i187;
        int i197 = (i196 ^ (i61 & (~(i192 ^ ((~((i190 ^ i188) ^ (i195 & i29))) & i131))))) ^ m340Var.F;
        m340Var.F = i197;
        int i198 = i101 & i197;
        int i199 = i197 ^ i102;
        int i200 = i101 & (~i199);
        int i201 = ~i197;
        int i202 = i101 & i201;
        int i203 = i197 & i100;
        m340Var.Z0 = i203;
        m340Var.i2 = i197 & (~i203);
        int i204 = i85 & i197;
        m340Var.k1 = i204;
        int i205 = i197 & i103;
        m340Var.r0 = i205;
        int i206 = i101 & i205;
        int i207 = i101 & (i205 | i102);
        int i208 = i102 & i197;
        int i209 = i208 ^ i206;
        m340Var.U1 = i209;
        int i210 = i199 ^ i202;
        m340Var.O0 = i210;
        int i211 = i101 & i103;
        int i212 = i85 & i201;
        m340Var.u0 = i212;
        int i213 = i197 | i212;
        m340Var.C = i213;
        int i214 = i102 & i201;
        int i215 = i101 & i214;
        int i216 = i102 & (~i214);
        int i217 = ~i216;
        int i218 = i102 ^ (i101 & i217);
        int i219 = i102 ^ i215;
        m340Var.f1 = i85 ^ i197;
        int i220 = ((i182 ^ (i125 & i181)) ^ i191) ^ i183;
        int i221 = i197 | i102;
        int i222 = i101 & (~i221);
        int i223 = i221 ^ i206;
        m340Var.i1 = i223;
        int i224 = i102 ^ i202;
        int i225 = i125 & i195;
        int i226 = i128 ^ (i6 & i225);
        m340Var.A0 = i226;
        int i227 = ((i226 ^ m340Var.I1) ^ (i220 & i193)) ^ m340Var.G0;
        m340Var.G0 = i227;
        int i228 = (i196 ^ (i61 | ((i188 ^ ((i127 ^ i225) | i6)) ^ i132))) ^ i45;
        m340Var.Y1 = i228;
        int i229 = (((~(m340Var.G1 ^ (m340Var.H0 & (~i4)))) & m340Var.R) ^ m340Var.x0) ^ m340Var.u;
        int i230 = m340Var.e;
        int i231 = i229 & i230;
        int i232 = ~i231;
        int i233 = i230 & i232;
        int i234 = m340Var.K;
        int i235 = i234 & i231;
        int i236 = i232 & i234;
        int i237 = m340Var.m;
        int i238 = i197 ^ i202;
        int i239 = i221 ^ i202;
        int i240 = i199 ^ i222;
        int i241 = i237 & (~(i233 ^ i236));
        int i242 = i229 ^ i230;
        m340Var.b = i242;
        int i243 = i237 & (~i242);
        int i244 = m340Var.s1;
        int i245 = i244 | ((i231 ^ i235) ^ i243);
        int i246 = i234 & i242;
        int i247 = i229 ^ i246;
        int i248 = i237 & (~i247);
        int i249 = ~i244;
        int i250 = i244 | (i236 ^ i248);
        int i251 = i229 | i230;
        int i252 = m340Var.u1;
        int i253 = (i247 ^ (i237 | (i230 ^ (i234 & i251)))) ^ i245;
        int i254 = i252 & i253;
        int i255 = i253 | i252;
        int i256 = (~i251) & i234;
        int i257 = ~i252;
        int i258 = i216 ^ i211;
        int i259 = i208 ^ i202;
        int i260 = i205 ^ i207;
        int i261 = i199 ^ i198;
        int i262 = ((i242 ^ i235) ^ (i237 & (i231 ^ i236))) ^ i250;
        int i263 = ((i230 ^ i246) ^ i241) ^ (((i242 ^ i256) ^ i243) & i249);
        int i264 = (i262 ^ (i263 & i257)) ^ m340Var.l0;
        m340Var.l0 = i264;
        int i265 = i153 | ((i197 ^ i200) ^ ((~i210) & i264));
        int i266 = i207 ^ (i264 & i217);
        m340Var.M0 = i266;
        int i267 = i216 ^ (i101 & i208);
        int i268 = i218 ^ (i260 | i264);
        m340Var.P0 = i268;
        int i269 = i264 & i223;
        int i270 = i153 | (i240 ^ (i264 & i224));
        int i271 = ~i264;
        int i272 = i209 ^ (i102 & i271);
        m340Var.h2 = i272;
        int i273 = (i210 ^ (i264 & (~i223))) & i155;
        int i274 = i153 | (i209 ^ (i264 & i209));
        int i275 = (i197 ^ (i264 & (~(i221 ^ i215)))) & i155;
        int i276 = (i218 ^ (i264 & i259)) & i155;
        int i277 = (i223 ^ (i239 | i264)) & i155;
        int i278 = i238 ^ (i264 & (~i239));
        m340Var.z0 = i278;
        int i279 = i229 ^ i248;
        int i280 = i205 ^ (i264 & (~i261));
        m340Var.y0 = i280;
        int i281 = i153 | (i258 ^ (i219 & i271));
        int i282 = ~i267;
        int i283 = m340Var.b0 ^ (i262 ^ (i252 & (~i263)));
        m340Var.b0 = i283;
        int i284 = (m340Var.N0 ^ (i251 ^ i236)) ^ (i279 & i249);
        m340Var.X ^= i284 ^ i255;
        int i285 = (i284 ^ i254) ^ i4;
        m340Var.x0 = i285;
        int i286 = i147 & i285;
        m340Var.g1 = i285 ^ i286;
        int i287 = ~i285;
        int i288 = i4 ^ (i45 | i4);
        int i289 = i288 ^ m340Var.A1;
        int i290 = ~i58;
        int i291 = (i44 ^ ((m340Var.d2 ^ (i289 & i290)) & (~i2))) ^ m340Var.Q;
        m340Var.Q = i291;
        int i292 = m340Var.r;
        int i293 = ~i291;
        int i294 = i252 & (~(i292 & i293));
        int i295 = m340Var.t1;
        int i296 = m340Var.B0 ^ (i291 & i295);
        int i297 = i291 & m340Var.H1;
        int i298 = m340Var.h1;
        int i299 = i252 & (i298 ^ i297);
        int i300 = m340Var.z;
        int i301 = i252 & (~(m340Var.m0 ^ (i291 & (~i300))));
        int i302 = m340Var.Y;
        int i303 = i98 & i100;
        int i304 = ~i302;
        int i305 = m340Var.y1;
        int i306 = i305 ^ (i291 & i304);
        int i307 = m340Var.M1 ^ (i291 & (~m340Var.R0));
        m340Var.R0 = i307;
        int i308 = i252 & (~(m340Var.R1 ^ (i291 & (~m340Var.L1))));
        int i309 = i302 ^ (i295 | i291);
        int i310 = m340Var.I;
        int i311 = ~i310;
        int i312 = ((i296 ^ i294) ^ ((i309 ^ i301) & i311)) ^ i43;
        m340Var.f0 = i312;
        int i313 = i147 & i312;
        m340Var.A1 = i313;
        int i314 = i312 & i287;
        m340Var.t1 = i314 ^ i147;
        m340Var.r = i147 & i314;
        int i315 = i285 & (~i312);
        m340Var.R1 = i315;
        m340Var.N0 = i315 ^ (i147 & i287);
        m340Var.M1 = (i147 & i315) ^ i315;
        m340Var.P1 = i312 ^ i286;
        int i316 = i312 | i285;
        m340Var.B0 = i316;
        int i317 = i264 & i282;
        int i318 = i287 & i316;
        m340Var.D1 = i318;
        m340Var.d2 = i147 & (~i318);
        m340Var.J = (i147 & (~i316)) ^ i316;
        int i319 = i312 & i285;
        m340Var.H0 = i319;
        int i320 = ~i319;
        int i321 = i147 & i320;
        int i322 = i147 & i319;
        m340Var.e2 = i319 ^ i322;
        int i323 = i285 & i320;
        m340Var.G1 = i323 ^ i321;
        int i324 = i147 & (~i323);
        m340Var.h0 = i315 ^ i324;
        m340Var.E0 = i316 ^ i324;
        m340Var.I1 = (~i324) & i228;
        m340Var.q0 = i316 ^ i322;
        m340Var.a2 = i312 ^ i285;
        m340Var.j2 = i315 ^ i313;
        int i325 = m340Var.N1;
        int i326 = (i300 | i291) ^ i325;
        m340Var.z = i326;
        int i327 = i167 ^ i175;
        int i328 = i172 ^ i173;
        int i329 = i172 ^ i303;
        int i330 = i161 ^ i303;
        int i331 = i252 & (~(m340Var.s0 & i293));
        int i332 = i305 ^ (i291 | m340Var.J0);
        m340Var.J0 = i332;
        int i333 = (i199 ^ i215) ^ i317;
        int i334 = ((i326 ^ i308) ^ ((i332 ^ i299) & i311)) ^ m340Var.h;
        m340Var.h = i334;
        int i335 = ~i334;
        int i336 = ~i180;
        m340Var.H1 = (i204 ^ (i85 & i335)) & i336;
        m340Var.L1 = (i213 & i335) | i180;
        int i337 = i283 & ((i98 ^ i99) ^ (i176 | i334));
        m340Var.D0 = ((i334 & (~i213)) ^ i213) | i180;
        int i338 = (i160 ^ (i174 & i335)) & i283;
        int i339 = i283 & (~(i160 ^ (i164 | i334)));
        int i340 = m340Var.T;
        int i341 = ((i173 ^ ((i160 ^ i168) & i335)) ^ i339) & i340;
        int i342 = i170 & i335;
        m340Var.J1 = i180 | (i334 & i201);
        int i343 = i283 & (~(i160 ^ (i334 & (i160 ^ i162))));
        int i344 = (i327 ^ (i334 | i167)) ^ (i283 & (~(i177 ^ i342)));
        m340Var.w0 = i344;
        int i345 = i334 & i303 & i283;
        m340Var.O1 = i203 & i335 & i336;
        int i346 = (i161 ^ i178) & i335;
        m340Var.Q0 = i346;
        int i347 = i344 ^ (i340 & (~(i346 ^ (i342 & i283))));
        m340Var.W0 = i347;
        int i348 = i347 ^ i109;
        m340Var.c = i348;
        m340Var.q = (i341 ^ ((i161 ^ (i328 | i334)) ^ i337)) ^ i125;
        int i349 = i340 & ((i160 ^ (i334 & (~i330))) ^ i345);
        int i350 = i340 & (~(i329 ^ (i283 & (~(i166 ^ (i334 | i170))))));
        m340Var.w ^= (i343 ^ (i163 ^ (i334 & i169))) ^ i349;
        int i351 = (((i163 ^ i334) ^ i338) ^ i350) ^ i230;
        m340Var.e = i351;
        int i352 = ((i306 ^ (i252 & (i302 ^ (i291 & m340Var.s)))) ^ (((i325 ^ (i291 & (~m340Var.c2))) ^ (i252 & (m340Var.B1 ^ (i291 & (~m340Var.K1))))) | i310)) ^ m340Var.V;
        m340Var.V = i352;
        int i353 = (((i258 ^ i269) ^ i273) ^ ((i280 ^ i265) & i352)) ^ i70;
        m340Var.e0 = i353;
        m340Var.i = (((~((i240 ^ (i264 & i238)) ^ i270)) & i352) ^ (i266 ^ i274)) ^ i131;
        m340Var.u1 = ((i352 & (i278 ^ i276)) ^ (i268 ^ i275)) ^ i252;
        int i354 = ((i352 & (~(i272 ^ i277))) ^ (i333 ^ i281)) ^ m340Var.k;
        m340Var.k = i354;
        int i355 = ((i310 | (i298 ^ (i291 & m340Var.q1))) ^ (i307 ^ i331)) ^ m340Var.v;
        m340Var.v = i355;
        int i356 = ~i355;
        int i357 = i227 & i356;
        int i358 = i98 | ((i227 & i355) ^ i355);
        int i359 = i288 ^ m340Var.n;
        int i360 = ((i2 | (i359 ^ (i359 & i290))) ^ m340Var.e1) ^ m340Var.S;
        m340Var.S = i360;
        int i361 = i244 | i360;
        int i362 = i244 ^ i360;
        int i363 = i76 | i362;
        int i364 = ~i70;
        int i365 = m340Var.a0;
        int i366 = i365 & (~((i362 ^ i363) & i364));
        int i367 = i360 & i249;
        int i368 = i367 & i77;
        int i369 = i365 & (~(((~(i361 ^ i368)) & i70) ^ (i360 & i77)));
        int i370 = i244 & (~i360);
        int i371 = i370 ^ i76;
        int i372 = i76 | i370;
        int i373 = i365 & (~((i244 ^ i372) ^ m340Var.b2));
        m340Var.F0 = i367 ^ i372;
        int i374 = i360 | i370;
        int i375 = (~(i360 ^ (i374 & i77))) & i70;
        int i376 = i374 ^ i363;
        m340Var.U0 = ((i365 & ((i370 ^ (i370 & i77)) ^ m340Var.U0)) ^ ((i367 ^ i368) & i70)) | i234;
        m340Var.B = i365 & (i76 ^ (i70 | i372));
        int i377 = i361 ^ i372;
        int i378 = m340Var.f ^ (((i371 ^ (i70 | i376)) ^ i366) ^ (((m340Var.f2 ^ i377) ^ i373) & (~i234)));
        m340Var.f = i378;
        int i379 = i378 ^ i355;
        int i380 = i227 & (~i379);
        int i381 = i98 | i380;
        int i382 = ~i378;
        int i383 = i227 & i382;
        int i384 = i228 | (i378 ^ i97);
        int i385 = i104 ^ i378;
        int i386 = ~i228;
        int i387 = i385 ^ i97;
        int i388 = i227 & i378 & i356;
        int i389 = i104 & i378;
        int i390 = i97 & i389;
        int i391 = i228 | (i389 ^ i390);
        int i392 = ~i389;
        int i393 = i378 & i392;
        int i394 = i385 ^ (i97 & (~i393));
        m340Var.o1 = i394;
        int i395 = i393 ^ i97;
        int i396 = (~i395) & i228;
        int i397 = i395 ^ i228;
        int i398 = i389 ^ i97;
        int i399 = i97 & i392;
        int i400 = i97 & i382;
        int i401 = (i385 ^ i400) & i228;
        int i402 = i378 & i355;
        int i403 = i227 & (~i402);
        int i404 = (i402 ^ i383) & i171;
        int i405 = i98 | (i402 ^ i380);
        int i406 = i402 ^ (i227 & i379);
        int i407 = i402 ^ i403;
        int i408 = (i407 ^ (i98 & (~i406))) & i165;
        int i409 = i98 & i406;
        int i410 = i402 & i171;
        int i411 = i408 ^ ((i379 ^ (i227 & i378)) ^ i404);
        m340Var.w1 = i411;
        int i412 = i378 & i105;
        int i413 = i412 & i228;
        int i414 = i97 & i412;
        int i415 = (i412 ^ (i385 & i386)) & i285;
        int i416 = (i412 ^ i399) & i228;
        int i417 = i97 & i378;
        int i418 = i285 & (~((i389 ^ i417) ^ i401));
        int i419 = i378 | i355;
        int i420 = i227 & (~(i419 & i356));
        int i421 = (i407 ^ (i98 | i419)) & i165;
        int i422 = i227 & i419;
        int i423 = (i422 ^ i409) | i160;
        int i424 = ~i97;
        int i425 = ((i419 ^ i388) ^ i381) ^ ((i422 ^ i410) & i165);
        int i426 = i97 & (~i425);
        int i427 = i104 | i378;
        int i428 = i427 & i382;
        int i429 = i285 & (~((i393 ^ i417) ^ ((~(i428 ^ (i97 & i105))) & i228)));
        int i430 = ~i428;
        int i431 = (~(i389 ^ (i97 & i430))) & i228;
        int i432 = i228 & i430;
        int i433 = i97 & i427;
        int i434 = i378 ^ i433;
        m340Var.n1 = i434;
        int i435 = i387 ^ i413;
        int i436 = i390 & i386;
        int i437 = m340Var.H;
        int i438 = ((i397 ^ (i285 & i430)) ^ ((~((i434 ^ i416) ^ i415)) & i437)) ^ i229;
        m340Var.u = i438;
        m340Var.K1 = (~(i351 & i438)) & i438;
        int i439 = i351 | i438;
        m340Var.Z1 = i439;
        int i440 = ~i438;
        m340Var.p1 = i439 & i440;
        int i441 = i425 & i424;
        m340Var.s = i351 ^ i438;
        m340Var.j1 = (~i351) & i438;
        m340Var.x1 = i351 & i440;
        int i442 = ((i437 & (~((i434 ^ i384) ^ i418))) ^ (((i428 ^ i433) ^ i431) ^ i429)) ^ i76;
        m340Var.C1 = i442;
        m340Var.V0 = (~i353) & i442;
        m340Var.d1 = i442 & i353;
        int i443 = i104 ^ i433;
        int i444 = i285 & (~(i443 ^ i436));
        int i445 = i285 & (i394 ^ ((i378 ^ (i97 & (i104 & i382))) & i228));
        int i446 = i355 & i382;
        int i447 = ((i357 ^ i446) ^ i405) ^ i421;
        int i448 = (i411 ^ (i447 | i97)) ^ i365;
        m340Var.e1 = i448;
        m340Var.q1 = i353 & (~i448);
        int i449 = i411 ^ (i97 & i447);
        m340Var.g0 = i449;
        m340Var.k0 = i449 ^ i61;
        int i450 = ((i446 ^ i420) ^ i358) ^ i423;
        m340Var.f2 = i450;
        int i451 = (i450 ^ i426) ^ i310;
        m340Var.I = i451;
        int i452 = i354 & (~i451);
        m340Var.R = i452 & i348;
        m340Var.s0 = i354 & i451;
        m340Var.c2 = i452;
        m340Var.t0 = i452;
        int i453 = (i450 ^ i441) ^ i111;
        m340Var.T1 = i453;
        int i454 = ((i435 ^ i444) ^ (i437 & (i391 ^ (i285 & (~(i398 ^ ((~(i389 ^ i400)) & i228))))))) ^ i107;
        m340Var.F1 = i454;
        m340Var.n = i454 | i453;
        m340Var.U = ((i437 & (~(i443 ^ (i285 & (~((i393 ^ i400) ^ i396)))))) ^ (((i427 ^ i414) ^ i432) ^ i445)) ^ i5;
        int i455 = i362 ^ i372;
        m340Var.v0 = i455;
        int i456 = (((i371 ^ i375) ^ i369) ^ (((i365 & i377) ^ (i376 ^ (i455 & i70))) | i234)) ^ m340Var.l1;
        m340Var.l1 = i456;
        int i457 = (~i88) & i456;
        m340Var.Q1 = i153 | i457;
        int i458 = (~i457) & i456;
        m340Var.l = i458;
        int i459 = i153 | i458;
        int i460 = i457 ^ i459;
        m340Var.a1 = i460;
        int i461 = i89 & (~i460);
        int i462 = i457 ^ i154;
        m340Var.X0 = i462;
        m340Var.S1 = i462 & i89;
        m340Var.b2 = (i456 & i155) ^ i88;
        int i463 = i88 ^ i456;
        int i464 = i463 ^ i154;
        m340Var.C0 = i464;
        int i465 = ~i89;
        int i466 = i153 | i463;
        m340Var.Y0 = i466;
        m340Var.m1 = i461 ^ i466;
        int i467 = i456 | i88;
        m340Var.v1 = i467;
        int i468 = (~i456) & i88;
        m340Var.V1 = (i88 ^ (i468 & i89)) & i158;
        int i469 = ((~(i468 & i155)) & i89) ^ i464;
        m340Var.N1 = i469;
        m340Var.W = i469 ^ i157;
        m340Var.c1 = (i159 ^ ((~(i468 ^ i154)) & i89)) & i158;
        int i470 = i468 ^ i459;
        m340Var.h1 = i470;
        int i471 = i153 | i468;
        m340Var.m0 = ((i460 ^ ((i467 ^ i471) & i89)) ^ ((i156 ^ (i464 & i465)) & i158)) & i271;
        int i472 = i470 ^ ((~i471) & i89);
        m340Var.p0 = i472;
        int i473 = i456 | i468;
        m340Var.B1 = i473;
        m340Var.g2 = i264 & (((((i473 ^ i156) & i465) ^ i462) & i158) ^ i472);
    }

    @Override // defpackage.zc40
    public JSONObject g() {
        return null;
    }

    @Override // defpackage.wg10
    public FileChannel getChannel() throws IOException {
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) this.c;
        if (parcelFileDescriptor.getStatSize() != -1) {
            return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor).getChannel();
        }
        parcelFileDescriptor.close();
        i1f.i(parcelFileDescriptor, "Not a file: ");
        return null;
    }

    @Override // defpackage.spi
    public /* synthetic */ void h(Object obj) {
        switch (this.b) {
            case 13:
                ((ic50) this.c).d.i();
                break;
            default:
                ((ig50) this.c).d.i();
                break;
        }
    }

    @Override // defpackage.zc40
    public void i() {
        x550 x550Var = ((m850) this.c).e;
        if (x550Var != null) {
            synchronized (x550Var) {
                x550Var.l.h("_videoMediaView");
            }
        }
    }

    @Override // defpackage.qr30
    public long j(long j) {
        u5d u5dVar = (u5d) this.c;
        u5dVar.getClass();
        int i = vi50.a;
        return Math.max(0L, Math.min((j * ((long) u5dVar.e)) / 1000000, u5dVar.j - 1));
    }

    @Override // defpackage.wd50
    public lpi l(zzbud zzbudVar) {
        return ((ce50) ((pl60) ((xd50) this.c).e).g()).b4(zzbudVar, Binder.getCallingUid());
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        switch (this.b) {
            case 2:
                qo30 qo30Var = (qo30) ((cn30) mh1Var).getService();
                zab zabVar = (zab) this.c;
                qo30Var.getClass();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(qo30Var.d);
                int i = rn30.a;
                parcelObtain.writeInt(1);
                zabVar.writeToParcel(parcelObtain, 0);
                try {
                    qo30Var.c.transact(1, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    heyVar.b(null);
                    return;
                } catch (Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            case 3:
            case 5:
            default:
                e470 e470Var = new e470(heyVar, (byte) 1);
                k560 k560Var = (k560) ((lp50) mh1Var).getService();
                RetrieveBytesRequest retrieveBytesRequest = (RetrieveBytesRequest) this.c;
                k560Var.getClass();
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
                int i2 = oq40.a;
                parcelObtain2.writeStrongBinder(e470Var);
                parcelObtain2.writeInt(1);
                retrieveBytesRequest.writeToParcel(parcelObtain2, 0);
                k560Var.g0(12, parcelObtain2);
                return;
            case 4:
                hpk hpkVar = new hpk(heyVar, (byte) 27);
                PendingIntent pendingIntent = (PendingIntent) this.c;
                cn1.y(pendingIntent, "PendingIntent must be specified.");
                z8x z8xVar = new z8x(hpkVar);
                d270 d270Var = (d270) ((mp50) mh1Var).getService();
                Parcel parcelE1 = d270Var.E1();
                rq40.b(parcelE1, pendingIntent);
                parcelE1.writeStrongBinder(z8xVar);
                d270Var.n3(69, parcelE1);
                return;
            case 6:
                zg50 zg50Var = (zg50) mh1Var;
                Location location = (Location) this.c;
                zg50Var.getClass();
                if (!zg50Var.b(ov60.e)) {
                    d270 d270Var2 = (d270) zg50Var.getService();
                    Parcel parcelE2 = d270Var2.E1();
                    rq40.b(parcelE2, location);
                    d270Var2.n3(13, parcelE2);
                    heyVar.b(null);
                    return;
                }
                d270 d270Var3 = (d270) zg50Var.getService();
                u650 u650Var = new u650(null, heyVar);
                Parcel parcelE3 = d270Var3.E1();
                rq40.b(parcelE3, location);
                parcelE3.writeStrongBinder(u650Var);
                d270Var3.n3(85, parcelE3);
                return;
        }
    }

    @Override // defpackage.zt40
    public void o(int i, boolean z, String str, String str2) {
        gt40 gt40Var = (gt40) this.c;
        gt40Var.Y0();
        gt40Var.W().g0();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        px50 px50Var = (px50) this.c;
        if (task.isCanceled()) {
            px50Var.cancel(false);
            return;
        }
        if (task.isSuccessful()) {
            px50Var.d(task.getResult());
            return;
        }
        Exception exception = task.getException();
        if (exception != null) {
            px50Var.e(exception);
        } else {
            ea20.q();
        }
    }

    public void p(bh60 bh60Var) {
        ArrayDeque arrayDeque = (ArrayDeque) this.c;
        if (!bh60Var.r()) {
            if (!(bh60Var instanceof wi60)) {
                k530.l("Has a new type of ByteString been created? Found ".concat(String.valueOf(bh60Var.getClass())));
                return;
            }
            wi60 wi60Var = (wi60) bh60Var;
            p(wi60Var.e);
            p(wi60Var.f);
            return;
        }
        int iBinarySearch = Arrays.binarySearch(wi60.i, bh60Var.n());
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int iC = wi60.C(iBinarySearch + 1);
        if (arrayDeque.isEmpty() || ((bh60) arrayDeque.peek()).n() >= iC) {
            arrayDeque.push(bh60Var);
            return;
        }
        int iC2 = wi60.C(iBinarySearch);
        bh60 wi60Var2 = (bh60) arrayDeque.pop();
        while (!arrayDeque.isEmpty() && ((bh60) arrayDeque.peek()).n() < iC2) {
            wi60Var2 = new wi60((bh60) arrayDeque.pop(), wi60Var2);
        }
        wi60 wi60Var3 = new wi60(wi60Var2, bh60Var);
        while (!arrayDeque.isEmpty()) {
            int iBinarySearch2 = Arrays.binarySearch(wi60.i, wi60Var3.d);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((bh60) arrayDeque.peek()).n() >= wi60.C(iBinarySearch2 + 1)) {
                break;
            } else {
                wi60Var3 = new wi60((bh60) arrayDeque.pop(), wi60Var3);
            }
        }
        arrayDeque.push(wi60Var3);
    }

    @Override // defpackage.spi
    public void q() {
        byte b = this.b;
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        ((nz40) this.c).f.J0(false);
    }

    @Override // defpackage.zsk
    public void t(uc50 uc50Var) {
        try {
            ((wj40) this.c).l(uc50Var.o());
        } catch (RemoteException e) {
            zvz.U("", e);
        }
    }

    private final void e() {
    }

    private final void k() {
    }

    @Override // defpackage.zc40
    public void m(MotionEvent motionEvent) {
    }

    public /* synthetic */ ug10(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj2;
    }

    public /* synthetic */ ug10(gu60 gu60Var, r670 r670Var, km60 km60Var) {
        this.b = (byte) 22;
        this.c = r670Var;
    }

    public /* synthetic */ ug10(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.or50
    public Object a(Object obj) {
        if (((Boolean) xb40.c.e()).booleanValue()) {
            ((ds50) this.c).e();
        }
        return obj;
    }

    @Override // defpackage.zc40
    public JSONObject b() {
        return null;
    }
}
