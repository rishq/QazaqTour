package defpackage;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import ch.qos.logback.core.CoreConstants;
import com.google.android.gms.ads.internal.client.zzc;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.internal.ads.zzeez;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nz40 {
    public final cd50 a;
    public final dq50 b;
    public final wr50 c;
    public final ym30 d;
    public final fi50 e;
    public final v250 f;
    public zp50 g;
    public final xd50 h;
    public final gbl i;
    public final pp40 j;
    public final od50 k;
    public final rg50 l;

    public nz40(cd50 cd50Var, dq50 dq50Var, wr50 wr50Var, ym30 ym30Var, fi50 fi50Var, v250 v250Var, zp50 zp50Var, xd50 xd50Var, gbl gblVar, pp40 pp40Var, od50 od50Var, rg50 rg50Var) {
        this.a = cd50Var;
        this.b = dq50Var;
        this.c = wr50Var;
        this.d = ym30Var;
        this.e = fi50Var;
        this.f = v250Var;
        this.g = zp50Var;
        this.h = xd50Var;
        this.i = gblVar;
        this.j = pp40Var;
        this.k = od50Var;
        this.l = rg50Var;
    }

    public final qr50 a(lpi lpiVar) {
        sb60 sb60VarG = this.c.a(lpiVar, ur50.RENDERER).F(new vo30((Object) this, (byte) 10)).G(this.e);
        qa40 qa40Var = xa40.m5;
        qb40 qb40Var = qb40.d;
        if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            sb60VarG = sb60VarG.I(((Integer) qb40Var.c.a(xa40.n5)).intValue());
        }
        return sb60VarG.C();
    }

    /* JADX WARN: Code duplicated, block: B:119:0x025d A[Catch: all -> 0x00ea, TRY_LEAVE, TryCatch #5 {all -> 0x00ea, blocks: (B:29:0x007c, B:31:0x009d, B:33:0x00a5, B:35:0x00ba, B:37:0x00c2, B:45:0x00fe, B:47:0x0106, B:49:0x010c, B:53:0x0115, B:64:0x014f, B:56:0x0127, B:63:0x0138, B:66:0x0154, B:42:0x00ee, B:67:0x016a, B:74:0x0185, B:77:0x018d, B:81:0x01b1, B:83:0x01c7, B:87:0x01e9, B:89:0x01fe, B:92:0x0212, B:97:0x0225, B:98:0x0226, B:99:0x0233, B:103:0x0239, B:104:0x023a, B:109:0x0252, B:122:0x0264, B:113:0x0257, B:116:0x025a, B:118:0x025c, B:119:0x025d, B:121:0x0263, B:130:0x0279, B:88:0x01f3, B:84:0x01d9, B:80:0x019b, B:71:0x0174, B:72:0x0179, B:105:0x023b, B:107:0x0245, B:120:0x025e, B:93:0x0213, B:95:0x021d), top: B:174:0x007c, inners: #3, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x026c  */
    /* JADX WARN: Code duplicated, block: B:133:0x027c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0284  */
    /* JADX WARN: Code duplicated, block: B:138:0x0297  */
    /* JADX WARN: Code duplicated, block: B:146:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:159:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:179:0x025e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fe A[Catch: all -> 0x00ea, TRY_ENTER, TryCatch #5 {all -> 0x00ea, blocks: (B:29:0x007c, B:31:0x009d, B:33:0x00a5, B:35:0x00ba, B:37:0x00c2, B:45:0x00fe, B:47:0x0106, B:49:0x010c, B:53:0x0115, B:64:0x014f, B:56:0x0127, B:63:0x0138, B:66:0x0154, B:42:0x00ee, B:67:0x016a, B:74:0x0185, B:77:0x018d, B:81:0x01b1, B:83:0x01c7, B:87:0x01e9, B:89:0x01fe, B:92:0x0212, B:97:0x0225, B:98:0x0226, B:99:0x0233, B:103:0x0239, B:104:0x023a, B:109:0x0252, B:122:0x0264, B:113:0x0257, B:116:0x025a, B:118:0x025c, B:119:0x025d, B:121:0x0263, B:130:0x0279, B:88:0x01f3, B:84:0x01d9, B:80:0x019b, B:71:0x0174, B:72:0x0179, B:105:0x023b, B:107:0x0245, B:120:0x025e, B:93:0x0213, B:95:0x021d), top: B:174:0x007c, inners: #3, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0106 A[Catch: all -> 0x00ea, TryCatch #5 {all -> 0x00ea, blocks: (B:29:0x007c, B:31:0x009d, B:33:0x00a5, B:35:0x00ba, B:37:0x00c2, B:45:0x00fe, B:47:0x0106, B:49:0x010c, B:53:0x0115, B:64:0x014f, B:56:0x0127, B:63:0x0138, B:66:0x0154, B:42:0x00ee, B:67:0x016a, B:74:0x0185, B:77:0x018d, B:81:0x01b1, B:83:0x01c7, B:87:0x01e9, B:89:0x01fe, B:92:0x0212, B:97:0x0225, B:98:0x0226, B:99:0x0233, B:103:0x0239, B:104:0x023a, B:109:0x0252, B:122:0x0264, B:113:0x0257, B:116:0x025a, B:118:0x025c, B:119:0x025d, B:121:0x0263, B:130:0x0279, B:88:0x01f3, B:84:0x01d9, B:80:0x019b, B:71:0x0174, B:72:0x0179, B:105:0x023b, B:107:0x0245, B:120:0x025e, B:93:0x0213, B:95:0x021d), top: B:174:0x007c, inners: #3, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x010b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0113  */
    /* JADX WARN: Code duplicated, block: B:55:0x0125  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e9 A[Catch: all -> 0x00ea, TryCatch #5 {all -> 0x00ea, blocks: (B:29:0x007c, B:31:0x009d, B:33:0x00a5, B:35:0x00ba, B:37:0x00c2, B:45:0x00fe, B:47:0x0106, B:49:0x010c, B:53:0x0115, B:64:0x014f, B:56:0x0127, B:63:0x0138, B:66:0x0154, B:42:0x00ee, B:67:0x016a, B:74:0x0185, B:77:0x018d, B:81:0x01b1, B:83:0x01c7, B:87:0x01e9, B:89:0x01fe, B:92:0x0212, B:97:0x0225, B:98:0x0226, B:99:0x0233, B:103:0x0239, B:104:0x023a, B:109:0x0252, B:122:0x0264, B:113:0x0257, B:116:0x025a, B:118:0x025c, B:119:0x025d, B:121:0x0263, B:130:0x0279, B:88:0x01f3, B:84:0x01d9, B:80:0x019b, B:71:0x0174, B:72:0x0179, B:105:0x023b, B:107:0x0245, B:120:0x025e, B:93:0x0213, B:95:0x021d), top: B:174:0x007c, inners: #3, #7, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01f3 A[Catch: all -> 0x00ea, TryCatch #5 {all -> 0x00ea, blocks: (B:29:0x007c, B:31:0x009d, B:33:0x00a5, B:35:0x00ba, B:37:0x00c2, B:45:0x00fe, B:47:0x0106, B:49:0x010c, B:53:0x0115, B:64:0x014f, B:56:0x0127, B:63:0x0138, B:66:0x0154, B:42:0x00ee, B:67:0x016a, B:74:0x0185, B:77:0x018d, B:81:0x01b1, B:83:0x01c7, B:87:0x01e9, B:89:0x01fe, B:92:0x0212, B:97:0x0225, B:98:0x0226, B:99:0x0233, B:103:0x0239, B:104:0x023a, B:109:0x0252, B:122:0x0264, B:113:0x0257, B:116:0x025a, B:118:0x025c, B:119:0x025d, B:121:0x0263, B:130:0x0279, B:88:0x01f3, B:84:0x01d9, B:80:0x019b, B:71:0x0174, B:72:0x0179, B:105:0x023b, B:107:0x0245, B:120:0x025e, B:93:0x0213, B:95:0x021d), top: B:174:0x007c, inners: #3, #7, #8, #9 }] */
    public final qr50 b() {
        zzc zzcVar;
        x460 x460VarD;
        String strOptString;
        String strOptString2;
        String strOptString3;
        int i;
        Pair pair;
        String str;
        int iLastIndexOf;
        String strSubstring;
        String string;
        zzm zzmVar = this.b.d;
        if (zzmVar.y == null && zzmVar.t == null) {
            return c(this.i.r());
        }
        wr50 wr50Var = this.c;
        cd50 cd50Var = this.a;
        ur50 ur50Var = ur50.PRELOADED_LOADER;
        String strA = cd50Var.d.d.y;
        if (TextUtils.isEmpty(strA)) {
            zzcVar = cd50Var.d.d.t;
            if (zzcVar != null) {
                if (((Boolean) qb40.d.c.a(xa40.y6)).booleanValue()) {
                    String str2 = zzcVar.b;
                    String str3 = zzcVar.c;
                    strOptString = "";
                    strOptString = new JSONObject(str2).optString("request_id", "");
                    strOptString2 = "";
                    strOptString2 = new JSONObject(str3).optString("request_id", "");
                    if (TextUtils.isEmpty(strOptString2)) {
                    }
                    cd50Var.i.a.put("ridmm", "true");
                    x460VarD = ha50.d(new zzeez(14, "Mismatch request IDs."));
                }
                x460VarD = cd50Var.a(zzcVar.b, cd50Var.b(zzcVar.c));
            } else {
                x460VarD = ha50.d(new zzeez(14, "Mismatch request IDs."));
            }
        } else {
            String strSubstring2 = "";
            try {
                strSubstring2 = new JSONObject(strA).optString("request_id", "");
            } catch (JSONException unused) {
            }
            qa40 qa40Var = xa40.G6;
            qb40 qb40Var = qb40.d;
            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && strSubstring2.isEmpty()) {
                int iLastIndexOf2 = strA.lastIndexOf("&request_id=");
                strSubstring2 = iLastIndexOf2 != -1 ? strA.substring(iLastIndexOf2 + 12) : "";
            }
            String str4 = strSubstring2;
            if (TextUtils.isEmpty(str4)) {
                x460VarD = ha50.d(new zzeez(15, "Invalid ad string."));
            } else {
                synchronized (cd50Var.j) {
                    try {
                        a470 a470Var = (a470) cd50Var.a.L.g();
                        String strA2 = a470Var.a(str4, cd50Var.i);
                        boolean zBooleanValue = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue();
                        String str5 = null;
                        if (zBooleanValue) {
                            ia50 ia50Var = cd50Var.i;
                            if (!TextUtils.isEmpty(strA2)) {
                                try {
                                    JSONObject jSONObject = new JSONObject(strA2);
                                    if (((Boolean) qb40Var.c.a(xa40.H6)).booleanValue()) {
                                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extras");
                                        if (jSONObjectOptJSONObject != null) {
                                            if (Arrays.asList(((String) qb40Var.c.a(xa40.I6)).split(",")).contains(p2j.P(jSONObjectOptJSONObject.optString("query_info_type", "")))) {
                                                iLastIndexOf = strA.lastIndexOf("&");
                                                if (iLastIndexOf != -1) {
                                                    strSubstring = strA.substring(0, iLastIndexOf);
                                                } else {
                                                    strSubstring = null;
                                                }
                                                if (!TextUtils.isEmpty(strSubstring)) {
                                                    try {
                                                        byte[] bArrDecode = Base64.decode(strSubstring, 11);
                                                        byte[] bytes = str4.getBytes("UTF-8");
                                                        if (TextUtils.isEmpty(strA2)) {
                                                            string = null;
                                                        } else {
                                                            try {
                                                                string = new JSONObject(strA2).getString("arek");
                                                            } catch (JSONException e) {
                                                                zvz.N("Failed to get key from QueryJSONMap".concat(e.toString()));
                                                                g470.A.g.h("CryptoUtils.getKeyFromQueryJsonMap", e);
                                                                string = null;
                                                            }
                                                        }
                                                        strA = jq50.a(bArrDecode, bytes, string, ia50Var);
                                                    } catch (UnsupportedEncodingException | IllegalArgumentException e2) {
                                                        zvz.N("Failed to decode the adResponse. ".concat(e2.toString()));
                                                        g470.A.g.h("PreloadedLoader.decryptAdResponseIfNecessary", e2);
                                                    }
                                                }
                                            }
                                        }
                                    } else if (jSONObject.optString("is_gbid").equals("true")) {
                                        iLastIndexOf = strA.lastIndexOf("&");
                                        if (iLastIndexOf != -1) {
                                            strSubstring = strA.substring(0, iLastIndexOf);
                                        } else {
                                            strSubstring = null;
                                        }
                                        if (!TextUtils.isEmpty(strSubstring)) {
                                            byte[] bArrDecode2 = Base64.decode(strSubstring, 11);
                                            byte[] bytes2 = str4.getBytes("UTF-8");
                                            if (TextUtils.isEmpty(strA2)) {
                                                string = null;
                                            } else {
                                                string = new JSONObject(strA2).getString("arek");
                                            }
                                            strA = jq50.a(bArrDecode2, bytes2, string, ia50Var);
                                        }
                                    }
                                } catch (JSONException unused2) {
                                }
                            }
                        }
                        if (TextUtils.isEmpty(strA)) {
                            strOptString3 = "";
                        } else {
                            try {
                                strOptString3 = new JSONObject(strA).optString("render_id", "");
                            } catch (JSONException unused3) {
                                strOptString3 = "";
                            }
                        }
                        String str6 = strOptString3;
                        if (TextUtils.isEmpty(str6)) {
                            i = 0;
                            if (str5 != null) {
                                pair = new Pair(str5, Integer.valueOf(i));
                            } else {
                                pair = new Pair("", 0);
                            }
                            str = (String) pair.first;
                            int iIntValue = ((Integer) pair.second).intValue();
                            if (TextUtils.isEmpty(str)) {
                                synchronized (a470Var) {
                                    a470Var.e.remove(str4);
                                    if (TextUtils.isEmpty(strA2)) {
                                        zzcVar = cd50Var.d.d.t;
                                        if (zzcVar != null) {
                                            if (((Boolean) qb40.d.c.a(xa40.y6)).booleanValue()) {
                                                String str7 = zzcVar.b;
                                                String str8 = zzcVar.c;
                                                strOptString = "";
                                                strOptString = new JSONObject(str7).optString("request_id", "");
                                                strOptString2 = "";
                                                strOptString2 = new JSONObject(str8).optString("request_id", "");
                                                if (TextUtils.isEmpty(strOptString2)) {
                                                }
                                                cd50Var.i.a.put("ridmm", "true");
                                                x460VarD = ha50.d(new zzeez(14, "Mismatch request IDs."));
                                            }
                                            x460VarD = cd50Var.a(zzcVar.b, cd50Var.b(zzcVar.c));
                                        } else {
                                            x460VarD = ha50.d(new zzeez(14, "Mismatch request IDs."));
                                        }
                                    } else {
                                        x460VarD = cd50Var.a(strA, cd50Var.b(strA2));
                                    }
                                }
                            } else {
                                synchronized (a470Var) {
                                    a470Var.e.remove(str4);
                                    if (TextUtils.isEmpty(strA2)) {
                                        zzcVar = cd50Var.d.d.t;
                                        if (zzcVar != null) {
                                            if (((Boolean) qb40.d.c.a(xa40.y6)).booleanValue()) {
                                                String str9 = zzcVar.b;
                                                String str10 = zzcVar.c;
                                                strOptString = "";
                                                strOptString = new JSONObject(str9).optString("request_id", "");
                                                strOptString2 = "";
                                                strOptString2 = new JSONObject(str10).optString("request_id", "");
                                                if (TextUtils.isEmpty(strOptString2)) {
                                                }
                                                cd50Var.i.a.put("ridmm", "true");
                                                x460VarD = ha50.d(new zzeez(14, "Mismatch request IDs."));
                                            }
                                            x460VarD = cd50Var.a(zzcVar.b, cd50Var.b(zzcVar.c));
                                        } else {
                                            x460VarD = ha50.d(new zzeez(14, "Mismatch request IDs."));
                                        }
                                    } else {
                                        x460VarD = cd50Var.a(strA, cd50Var.b(strA2));
                                    }
                                }
                            }
                        } else {
                            String str11 = "";
                            try {
                                str11 = new String(Base64.decode(str6, 0), StandardCharsets.UTF_8);
                            } catch (IllegalArgumentException e3) {
                                zvz.N("Ad grouping: Has render_id, but not base64 encoded: ".concat(String.valueOf(str6)));
                                g470.A.g.h("PreloadedLoader.decodeRenderId", e3);
                            }
                            List listF = fe20.e(new hz50(CoreConstants.COLON_CHAR)).f(str11);
                            if (listF.size() == 2) {
                                str5 = (String) listF.get(0);
                                i = Integer.parseInt((String) listF.get(1));
                            } else {
                                zvz.N("Ad grouping: Has render_id, but invalid format: ".concat(String.valueOf(str6)));
                                i = 0;
                            }
                            if (str5 != null) {
                                pair = new Pair(str5, Integer.valueOf(i));
                            } else {
                                pair = new Pair("", 0);
                            }
                            str = (String) pair.first;
                            int iIntValue2 = ((Integer) pair.second).intValue();
                            if (TextUtils.isEmpty(str) || iIntValue2 <= 0) {
                                synchronized (a470Var) {
                                    a470Var.e.remove(str4);
                                }
                                if (TextUtils.isEmpty(strA2)) {
                                    zzcVar = cd50Var.d.d.t;
                                    if (zzcVar != null) {
                                        if (((Boolean) qb40.d.c.a(xa40.y6)).booleanValue()) {
                                            String str12 = zzcVar.b;
                                            String str13 = zzcVar.c;
                                            strOptString = "";
                                            try {
                                                strOptString = new JSONObject(str12).optString("request_id", "");
                                            } catch (JSONException unused4) {
                                            }
                                            strOptString2 = "";
                                            try {
                                                strOptString2 = new JSONObject(str13).optString("request_id", "");
                                            } catch (JSONException unused5) {
                                            }
                                            if (TextUtils.isEmpty(strOptString2) && strOptString.equals(strOptString2)) {
                                                a470 a470Var2 = (a470) cd50Var.a.L.g();
                                                synchronized (a470Var2) {
                                                    a470Var2.e.remove(strOptString);
                                                }
                                                cd50Var.i.a.put("request_id", strOptString);
                                            } else {
                                                cd50Var.i.a.put("ridmm", "true");
                                                x460VarD = ha50.d(new zzeez(14, "Mismatch request IDs."));
                                            }
                                        }
                                        x460VarD = cd50Var.a(zzcVar.b, cd50Var.b(zzcVar.c));
                                    } else {
                                        x460VarD = ha50.d(new zzeez(14, "Mismatch request IDs."));
                                    }
                                } else {
                                    x460VarD = cd50Var.a(strA, cd50Var.b(strA2));
                                }
                            } else {
                                synchronized (a470Var) {
                                    try {
                                        h370 h370Var = (h370) a470Var.e.get(str4);
                                        if (h370Var == null || !h370Var.c.contains(str)) {
                                            synchronized (a470Var) {
                                                try {
                                                    h370 h370Var2 = (h370) a470Var.e.get(str4);
                                                    if (h370Var2 != null) {
                                                        h370Var2.c.add(str);
                                                        if (h370Var2.c.size() < iIntValue2) {
                                                        }
                                                    }
                                                    synchronized (a470Var) {
                                                        a470Var.e.remove(str4);
                                                    }
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                            if (TextUtils.isEmpty(strA2)) {
                                                zzcVar = cd50Var.d.d.t;
                                                if (zzcVar != null) {
                                                    if (((Boolean) qb40.d.c.a(xa40.y6)).booleanValue()) {
                                                        String str14 = zzcVar.b;
                                                        String str15 = zzcVar.c;
                                                        strOptString = "";
                                                        strOptString = new JSONObject(str14).optString("request_id", "");
                                                        strOptString2 = "";
                                                        strOptString2 = new JSONObject(str15).optString("request_id", "");
                                                        if (TextUtils.isEmpty(strOptString2)) {
                                                        }
                                                        cd50Var.i.a.put("ridmm", "true");
                                                        x460VarD = ha50.d(new zzeez(14, "Mismatch request IDs."));
                                                    }
                                                    x460VarD = cd50Var.a(zzcVar.b, cd50Var.b(zzcVar.c));
                                                } else {
                                                    x460VarD = ha50.d(new zzeez(14, "Mismatch request IDs."));
                                                }
                                            } else {
                                                x460VarD = cd50Var.a(strA, cd50Var.b(strA2));
                                            }
                                        } else {
                                            x460VarD = ha50.d(new zzeez(10, "The ad has already been shown."));
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
        return new sb60(wr50Var, ur50Var, (String) null, wr50.d, Collections.EMPTY_LIST, x460VarD).C();
    }

    public final qr50 c(lpi lpiVar) {
        zp50 zp50Var = this.g;
        if (zp50Var != null) {
            return new sb60(this.c, ur50.SERVER_TRANSACTION, (String) null, wr50.d, Collections.EMPTY_LIST, ha50.e(zp50Var)).C();
        }
        sb60 sb60Var = g470.A.i;
        qa40 qa40Var = xa40.f4;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            synchronized (sb60Var.e) {
                try {
                    sb60Var.K();
                    ScheduledFuture scheduledFuture = (ScheduledFuture) sb60Var.c;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    sb60Var.c = qp40.d.schedule((o340) sb60Var.d, ((Long) qb40Var.c.a(xa40.g4)).longValue(), TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c.a(lpiVar, ur50.SERVER_TRANSACTION).G(new jg40((Object) this.k, (byte) 5)).C();
    }
}
