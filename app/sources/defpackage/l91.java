package defpackage;

import android.content.SharedPreferences;
import ch.qos.logback.classic.Level;
import com.appsflyer.AdRevenueScheme;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l91 implements dax, eza {
    public final zgj a;
    public final SharedPreferences b;
    public final gc9 c;
    public final dza d;
    public final LinkedHashMap e;

    public l91(String str, zgj zgjVar, SharedPreferences sharedPreferences, File file, i550 i550Var, gc9 gc9Var) {
        str.getClass();
        zgjVar.getClass();
        i550Var.getClass();
        this.a = zgjVar;
        this.b = sharedPreferences;
        this.c = gc9Var;
        this.d = new dza(file, str, new z6(sharedPreferences), zgjVar, i550Var);
        this.e = new LinkedHashMap();
    }

    public final Object a(Object obj, yk6 yk6Var) {
        obj.getClass();
        return this.d.d((String) obj, yk6Var);
    }

    public final boolean b() {
        try {
            return this.b.getBoolean("upload_request_pending", false);
        } catch (Exception e) {
            this.a.warn("Could not read upload diagnostic marker: ".concat(e.getClass().getSimpleName()));
            return false;
        }
    }

    public final String c(cax caxVar) {
        caxVar.getClass();
        return this.b.getString(caxVar.getRawVal(), null);
    }

    public final ArrayList d() {
        zoa zoaVar = zoa.o;
        dza dzaVar = this.d;
        File[] fileArrListFiles = dzaVar.a.listFiles(new xya(dzaVar, zoaVar));
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        List listP = w52.P(fileArrListFiles, new aza(dzaVar));
        ArrayList arrayList = new ArrayList(jz4.q(10, listP));
        Iterator it = listP.iterator();
        while (it.hasNext()) {
            arrayList.add(((File) it.next()).getAbsolutePath());
        }
        return arrayList;
    }

    public final void e(String str) {
        str.getClass();
        this.d.h.remove(str);
    }

    public final boolean f(String str) {
        str.getClass();
        return this.d.h(str);
    }

    public final Object g(yk6 yk6Var) {
        Object objJ = this.d.j(yk6Var);
        return objJ == vo6.COROUTINE_SUSPENDED ? objJ : Unit.a;
    }

    public final void h(boolean z) {
        zgj zgjVar = this.a;
        try {
            SharedPreferences.Editor editorEdit = this.b.edit();
            if (z) {
                editorEdit.putBoolean("upload_request_pending", true);
            } else {
                editorEdit.remove("upload_request_pending");
            }
            if (editorEdit.commit()) {
                return;
            }
            zgjVar.warn("Could not persist upload diagnostic marker");
        } catch (Exception e) {
            zgjVar.warn("Could not persist upload diagnostic marker: ".concat(e.getClass().getSimpleName()));
        }
    }

    public final Unit i(cax caxVar, String str) {
        SharedPreferences.Editor editorEdit = this.b.edit();
        editorEdit.putString(caxVar.getRawVal(), str);
        editorEdit.apply();
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(d33 d33Var, yk6 yk6Var) throws JSONException {
        k91 k91Var;
        String str;
        if (yk6Var instanceof k91) {
            k91Var = (k91) yk6Var;
            int i = k91Var.k;
            if ((i & Level.ALL_INT) != 0) {
                k91Var.k = i - Level.ALL_INT;
            } else {
                k91Var = new k91(this, yk6Var);
            }
        } else {
            k91Var = new k91(this, yk6Var);
        }
        Object obj = k91Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k91Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            d33Var.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", d33Var.a());
            String str2 = d33Var.a;
            if (str2 != null) {
                jSONObject.put("user_id", str2);
            }
            String str3 = d33Var.b;
            if (str3 != null) {
                jSONObject.put("device_id", str3);
            }
            Long l = d33Var.c;
            if (l != null) {
                jSONObject.put(RtspHeaders.Values.TIME, l);
            }
            jSONObject.put("event_properties", o41.h0(p45.f0(d33Var.O)));
            jSONObject.put("user_properties", o41.h0(p45.f0(d33Var.P)));
            jSONObject.put("groups", o41.h0(p45.f0(d33Var.Q)));
            jSONObject.put("group_properties", o41.h0(p45.f0(d33Var.R)));
            String str4 = d33Var.i;
            if (str4 != null) {
                jSONObject.put("app_version", str4);
            }
            String str5 = d33Var.k;
            if (str5 != null) {
                jSONObject.put("platform", str5);
            }
            String str6 = d33Var.l;
            if (str6 != null) {
                jSONObject.put("os_name", str6);
            }
            String str7 = d33Var.m;
            if (str7 != null) {
                jSONObject.put("os_version", str7);
            }
            String str8 = d33Var.n;
            if (str8 != null) {
                jSONObject.put("device_brand", str8);
            }
            String str9 = d33Var.o;
            if (str9 != null) {
                jSONObject.put("device_manufacturer", str9);
            }
            String str10 = d33Var.p;
            if (str10 != null) {
                jSONObject.put("device_model", str10);
            }
            String str11 = d33Var.q;
            if (str11 != null) {
                jSONObject.put("carrier", str11);
            }
            String str12 = d33Var.r;
            if (str12 != null) {
                jSONObject.put(AdRevenueScheme.COUNTRY, str12);
            }
            String str13 = d33Var.s;
            if (str13 != null) {
                jSONObject.put("region", str13);
            }
            String str14 = d33Var.t;
            if (str14 != null) {
                jSONObject.put("city", str14);
            }
            String str15 = d33Var.u;
            if (str15 != null) {
                jSONObject.put("dma", str15);
            }
            String str16 = d33Var.A;
            if (str16 != null) {
                jSONObject.put("language", str16);
            }
            Double d = d33Var.G;
            if (d != null) {
                jSONObject.put("price", d);
            }
            Integer num = d33Var.H;
            if (num != null) {
                jSONObject.put("quantity", num);
            }
            Double d2 = d33Var.F;
            if (d2 != null) {
                jSONObject.put("revenue", d2);
            }
            String str17 = d33Var.I;
            if (str17 != null) {
                jSONObject.put("productId", str17);
            }
            String str18 = d33Var.J;
            if (str18 != null) {
                jSONObject.put("revenueType", str18);
            }
            String str19 = d33Var.K;
            if (str19 != null) {
                jSONObject.put("currency", str19);
            }
            Double d3 = d33Var.g;
            if (d3 != null) {
                jSONObject.put("location_lat", d3);
            }
            Double d4 = d33Var.h;
            if (d4 != null) {
                jSONObject.put("location_lng", d4);
            }
            String str20 = d33Var.C;
            if (str20 != null) {
                jSONObject.put("ip", str20);
            }
            String str21 = d33Var.j;
            if (str21 != null) {
                jSONObject.put("version_name", str21);
            }
            String str22 = d33Var.v;
            if (str22 != null) {
                jSONObject.put("idfa", str22);
            }
            String str23 = d33Var.w;
            if (str23 != null) {
                jSONObject.put("idfv", str23);
            }
            String str24 = d33Var.x;
            if (str24 != null) {
                jSONObject.put("adid", str24);
            }
            String str25 = d33Var.z;
            if (str25 != null) {
                jSONObject.put("android_id", str25);
            }
            Long l2 = d33Var.d;
            if (l2 != null) {
                jSONObject.put("event_id", l2);
            }
            Long l3 = d33Var.e;
            if (l3 != null) {
                jSONObject.put("session_id", l3);
            }
            String str26 = d33Var.f;
            if (str26 != null) {
                jSONObject.put("insert_id", str26);
            }
            String str27 = d33Var.B;
            if (str27 != null) {
                jSONObject.put("library", str27);
            }
            String str28 = d33Var.M;
            if (str28 != null) {
                jSONObject.put("partner_id", str28);
            }
            String str29 = d33Var.y;
            if (str29 != null) {
                jSONObject.put("android_app_set_id", str29);
            }
            opv opvVar = d33Var.D;
            if (opvVar != null) {
                String str30 = (String) opvVar.e;
                String str31 = (String) opvVar.d;
                String str32 = (String) opvVar.c;
                String str33 = (String) opvVar.b;
                JSONObject jSONObject2 = new JSONObject();
                if (str33 != null) {
                    try {
                        if (str33.length() != 0) {
                            jSONObject2.put("branch", str33);
                        }
                        if (str32 != null && str32.length() != 0) {
                            jSONObject2.put("source", str32);
                        }
                        if (str31 != null && str31.length() != 0) {
                            jSONObject2.put("version", str31);
                        }
                        if (str30 != null && str30.length() != 0) {
                            jSONObject2.put("versionId", str30);
                        }
                    } catch (JSONException unused) {
                        w66 w66Var = w66.b;
                        w66Var.getClass();
                        w66Var.a(sgj.ERROR, "JSON Serialization of tacking plan object failed");
                    }
                } else {
                    if (str32 != null) {
                        jSONObject2.put("source", str32);
                    }
                    if (str31 != null) {
                        jSONObject2.put("version", str31);
                    }
                    if (str30 != null) {
                        jSONObject2.put("versionId", str30);
                    }
                }
                jSONObject.put("plan", jSONObject2);
            }
            fzq fzqVar = d33Var.E;
            if (fzqVar != null) {
                String str34 = (String) fzqVar.d;
                String str35 = (String) fzqVar.c;
                JSONObject jSONObject3 = new JSONObject();
                if (str35 != null) {
                    try {
                        if (str35.length() != 0) {
                            jSONObject3.put("source_name", str35);
                        }
                        if (str34 != null && str34.length() != 0) {
                            jSONObject3.put("source_version", str34);
                        }
                    } catch (JSONException unused2) {
                        w66 w66Var2 = w66.b;
                        w66Var2.getClass();
                        w66Var2.a(sgj.ERROR, "JSON Serialization of ingestion metadata object failed");
                    }
                } else if (str34 != null) {
                    jSONObject3.put("source_version", str34);
                }
                jSONObject.put("ingestion_metadata", jSONObject3);
            }
            String string = jSONObject.toString();
            string.getClass();
            k91Var.h = d33Var;
            k91Var.k = 1;
            if (this.d.k(string, k91Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d33Var = k91Var.h;
            hzg.W(obj);
        }
        y3e y3eVar = d33Var.L;
        if (y3eVar != null && (str = d33Var.f) != null) {
        }
        return Unit.a;
    }
}
