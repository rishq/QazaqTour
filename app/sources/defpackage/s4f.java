package defpackage;

import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s4f implements t3e, o9g, h4e, ygc {
    public final /* synthetic */ byte b;

    public /* synthetic */ s4f(byte b) {
        this.b = b;
    }

    public static /* synthetic */ void c(int i, int i2, Object obj, String str) {
        throw new IndexOutOfBoundsException(str + i + obj + i2);
    }

    public static /* synthetic */ void d(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4);
    }

    @Override // defpackage.t3e
    public Object apply(Object obj) {
        switch (this.b) {
            case 22:
                jwf jwfVar = (jwf) obj;
                jwfVar.v();
                return sfg.u(cn1.s0(jwfVar.J.b, new vaz((byte) 1)));
            default:
                return null;
        }
    }

    @Override // defpackage.o9g
    public boolean b(int i, int i2, int i3, int i4, int i5) {
        switch (this.b) {
            case 24:
                return false;
            default:
                return i != 2 ? !(i2 == 65 && i3 == 80 && i4 == 73 && i5 == 67) : !(i2 == 80 && i3 == 73 && i4 == 67);
        }
    }

    @Override // defpackage.ygc
    public void e(boolean z) {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        byte b = 1;
        switch (this.b) {
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (z) {
                    synchronized (pp6.b) {
                        try {
                            y8c y8cVar = y8c.a;
                            if (s620.b()) {
                                us5.k();
                            }
                            if (pp6.c != null) {
                                Log.w("pp6", "Already enabled!");
                            } else {
                                pp6 pp6Var = new pp6(Thread.getDefaultUncaughtExceptionHandler());
                                pp6.c = pp6Var;
                                Thread.setDefaultUncaughtExceptionHandler(pp6Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ehc ehcVar = ehc.a;
                    if (ehc.b(bhc.CrashShield)) {
                        u8o.v = true;
                        if (s620.b() && !bb20.Z()) {
                            File fileE = pjf.E();
                            if (fileE == null) {
                                fileArrListFiles = new File[0];
                            } else {
                                fileArrListFiles = fileE.listFiles(new b8a((byte) 4));
                                if (fileArrListFiles == null) {
                                    fileArrListFiles = new File[0];
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            int length = fileArrListFiles.length;
                            int i = 0;
                            while (i < length) {
                                File file = fileArrListFiles[i];
                                i++;
                                jtg jtgVarK = wq60.K(file);
                                if (jtgVarK.a()) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("crash_shield", jtgVarK.toString());
                                        String str = e4f.j;
                                        arrayList.add(jq6.O(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{y8c.b()}, 1)), jSONObject, new c7(jtgVarK, (byte) 2)));
                                    } catch (JSONException unused) {
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                g4f g4fVar = new g4f(arrayList);
                                String str2 = e4f.j;
                                roy.j(g4fVar);
                                new f4f(g4fVar).executeOnExecutor(y8c.c(), new Void[0]);
                            }
                        }
                        qp6.b = true;
                    }
                    ehc ehcVar2 = ehc.a;
                    ehc.b(bhc.ThreadCheck);
                    return;
                }
                return;
            default:
                if (z) {
                    y8c y8cVar2 = y8c.a;
                    if (!s620.b() || bb20.Z()) {
                        return;
                    }
                    File fileE2 = pjf.E();
                    if (fileE2 == null) {
                        fileArrListFiles2 = new File[0];
                    } else {
                        fileArrListFiles2 = fileE2.listFiles(new b8a(b));
                        fileArrListFiles2.getClass();
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int length2 = fileArrListFiles2.length;
                    int i2 = 0;
                    while (i2 < length2) {
                        File file2 = fileArrListFiles2[i2];
                        i2++;
                        file2.getClass();
                        yta ytaVar = new yta();
                        String name = file2.getName();
                        name.getClass();
                        ytaVar.a = name;
                        JSONObject jSONObjectR = pjf.R(name);
                        if (jSONObjectR != null) {
                            ytaVar.c = Long.valueOf(jSONObjectR.optLong("timestamp", 0L));
                            ytaVar.b = jSONObjectR.optString("error_message", null);
                        }
                        if (ytaVar.b != null && ytaVar.c != null) {
                            arrayList2.add(ytaVar);
                        }
                    }
                    nz4.u(new p((byte) 15), arrayList2);
                    JSONArray jSONArray = new JSONArray();
                    for (int i3 = 0; i3 < arrayList2.size() && i3 < 1000; i3++) {
                        jSONArray.put(arrayList2.get(i3));
                    }
                    pjf.U("error_reports", jSONArray, new c7(arrayList2, b));
                    return;
                }
                return;
        }
    }
}
