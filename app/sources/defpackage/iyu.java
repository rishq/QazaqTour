package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.JsonReader;
import android.util.JsonToken;
import androidx.media3.common.ParserException;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.internal.location.zzed;
import com.google.android.gms.internal.location.zzeh;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iyu implements jyu, gpp, kny, pox, sj, uh60, wk6, b260, kt40, a350, c660 {
    public static final /* synthetic */ iyu c = new iyu(10);
    public static final /* synthetic */ iyu d = new iyu(HttpConstants.CR);
    public static final /* synthetic */ iyu e = new iyu(16);
    public final /* synthetic */ byte b;

    public /* synthetic */ iyu(byte b) {
        this.b = b;
    }

    public static void f() {
        lek lekVar = rg30.i;
        if (lekVar == null) {
            return;
        }
        try {
            Context context = rg30.j;
            if (context != null) {
                context.unregisterComponentCallbacks(lekVar);
            }
        } catch (Exception e2) {
            si30 si30Var = si30.a;
            si30.c(rr4.l("Failed to unregister the replay memory listener: ", e2.getMessage()), ezw.WARNING, 0, 4);
        }
        rg30.i = null;
        rg30.j = null;
    }

    public static void g(ni30 ni30Var) {
        rg30 rg30Var = rg30.f;
        if (rg30Var.b != null) {
            rg30Var.f(ni30Var);
            return;
        }
        rg30.g = true;
        si30 si30Var = si30.a;
        si30.c("Memory pressure with no recording in progress: refusing further replays for the rest of this app session. Reason: " + ni30Var, null, 0, 6);
    }

    public static void h(JsonReader jsonReader, nfg nfgVar) throws IOException {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String strNextString = null;
                String strNextString2 = null;
                j9x j9xVar = null;
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    if (strNextName.equals("BASE-ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        strNextString = jsonReader.nextString();
                    } else if (strNextName.equals("ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        strNextString2 = jsonReader.nextString();
                    } else if (strNextName.equals("URI-REPLACEMENT") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                        jsonReader.beginObject();
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        HashMap map3 = new HashMap();
                        String strNextString3 = null;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            if (strNextName2.equals("HOST") && jsonReader.peek().equals(JsonToken.STRING)) {
                                strNextString3 = jsonReader.nextString();
                                if (strNextString3.isEmpty()) {
                                    throw ParserException.c("The HOST string is present but empty");
                                }
                            } else if (strNextName2.equals("PARAMS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName3 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        map.put(strNextName3, jsonReader.nextString());
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (strNextName2.equals("PER-VARIANT-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName4 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        map2.put(strNextName4, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (strNextName2.equals("PER-RENDITION-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String strNextName5 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        map3.put(strNextName5, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        j9xVar = new j9x(strNextString3, map, map2, map3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (strNextString == null) {
                    throw ParserException.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
                if (strNextString2 == null) {
                    throw ParserException.c("ID field is missing in a PATHWAY-CLONE object");
                }
                if (j9xVar == null) {
                    throw ParserException.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                }
                nfgVar.b(new i9x(strNextString, strNextString2, j9xVar));
                z = true;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!z) {
            throw ParserException.c("The PATHWAY-CLONES array is present but empty");
        }
    }

    public static void i(JsonReader jsonReader, nfg nfgVar) throws IOException {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String strNextString = jsonReader.nextString();
                if (!hashSet.add(strNextString)) {
                    throw ParserException.c("The pathway ID (" + strNextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
                nfgVar.b(strNextString);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (hashSet.isEmpty()) {
            throw ParserException.c("The PATHWAY-PRIORITY array is present but empty");
        }
    }

    public static void j(ni30 ni30Var, String str) {
        ni30Var.getClass();
        if (rg30.g) {
            return;
        }
        AtomicReference atomicReference = rg30.h;
        wf30 wf30Var = new wf30(ni30Var, str);
        while (!atomicReference.compareAndSet(null, wf30Var)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        si30 si30Var = si30.a;
        si30.c("Replays will shut down once the current replay is uploaded. Reason: " + ni30Var, ezw.WARNING, 0, 4);
    }

    @Override // defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 20:
                ((y070) obj).U2();
                break;
            default:
                ((o450) obj).p0();
                break;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 14:
                pz60.c.get();
                Boolean bool = (Boolean) rz60.d.a();
                bool.getClass();
                return bool;
            case 15:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.Q.a()).longValue());
            case 16:
            case 20:
            case 22:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            default:
                uz60.c.get();
                Boolean bool2 = (Boolean) xz60.a.a();
                bool2.getClass();
                return bool2;
            case 17:
                zx60.c.get();
                Boolean bool3 = (Boolean) by60.b.a();
                bool3.getClass();
                return bool3;
            case 18:
                pz60.c.get();
                Boolean bool4 = (Boolean) rz60.f.a();
                bool4.getClass();
                return bool4;
            case 19:
                cw60.c.get();
                return (String) fw60.l.a();
            case 21:
                iw60.c.get();
                Boolean bool5 = (Boolean) mw60.b.a();
                bool5.getClass();
                return bool5;
            case 23:
                cw60.c.get();
                Long l = (Long) fw60.C.a();
                l.getClass();
                return l;
            case 24:
                cw60.c.get();
                Long l2 = (Long) fw60.D.a();
                l2.getClass();
                return l2;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                hz60.c.get();
                Double d2 = (Double) kz60.c.a();
                d2.getClass();
                return d2;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                cw60.c.get();
                return (String) fw60.K.a();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                cw60.c.get();
                return Integer.valueOf((int) ((Long) fw60.R.a()).longValue());
        }
    }

    @Override // defpackage.c660
    public /* synthetic */ void c(Object obj) {
        zvz.N("Notification of cache hit successful.");
    }

    @Override // defpackage.gpp
    public Object d(Uri uri, f98 f98Var) throws IOException {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(f98Var));
        try {
            if (!jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                throw ParserException.c("Steering manifest JSON should be an object at root");
            }
            nfg nfgVar = new nfg(4);
            nfg nfgVar2 = new nfg(4);
            jsonReader.beginObject();
            Uri uri2 = null;
            int iNextInt = 1;
            long jNextInt = -9223372036854775807L;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (strNextName.equals("VERSION") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    iNextInt = jsonReader.nextInt();
                } else if (strNextName.equals("TTL") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    jNextInt = ((long) jsonReader.nextInt()) * 1000;
                } else if (strNextName.equals("RELOAD-URI") && jsonReader.peek().equals(JsonToken.STRING)) {
                    uri2 = Uri.parse(jsonReader.nextString());
                } else if (strNextName.equals("PATHWAY-PRIORITY") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    i(jsonReader, nfgVar);
                } else if (strNextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    h(jsonReader, nfgVar2);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            cqs cqsVarG = nfgVar.g();
            if (cqsVarG.isEmpty()) {
                throw ParserException.c("PATHWAY-PRIORITY field is missing");
            }
            k9x k9xVar = new k9x(iNextInt, jNextInt, uri2, cqsVarG, nfgVar2.g());
            jsonReader.close();
            return k9xVar;
        } catch (Throwable th) {
            try {
                jsonReader.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // defpackage.kt40
    public void e(zg50 zg50Var, rpi rpiVar, boolean z, hey heyVar) {
        obw obwVar = zg50Var.a;
        synchronized (obwVar) {
            try {
                ig50 ig50Var = (ig50) obwVar.remove(rpiVar);
                if (ig50Var == null) {
                    heyVar.b(Boolean.FALSE);
                    return;
                }
                ig50Var.d.mo405b().b = null;
                if (!z) {
                    heyVar.b(Boolean.TRUE);
                } else if (zg50Var.b(ov60.f)) {
                    d270 d270Var = (d270) zg50Var.getService();
                    Parcelable.Creator<zzed> creator = zzed.CREATOR;
                    int iIdentityHashCode = System.identityHashCode(ig50Var);
                    StringBuilder sb = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 18);
                    sb.append("ILocationListener@");
                    sb.append(iIdentityHashCode);
                    zzed zzedVar = new zzed(1, null, ig50Var, null, sb.toString());
                    u650 u650Var = new u650(Boolean.TRUE, heyVar);
                    Parcel parcelE1 = d270Var.E1();
                    rq40.b(parcelE1, zzedVar);
                    parcelE1.writeStrongBinder(u650Var);
                    d270Var.n3(89, parcelE1);
                } else {
                    ((d270) zg50Var.getService()).a4(new zzeh(2, null, ig50Var, null, null, new w850(Boolean.TRUE, heyVar), null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.pox
    public /* synthetic */ Task k(Object obj) {
        int i = GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        return Tasks.d(null);
    }

    @Override // defpackage.wk6
    public /* synthetic */ Object l(Task task) {
        return null;
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        zvz.N("Notification of cache hit failed.");
    }

    @Override // defpackage.jyu
    public void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // defpackage.jyu
    public void onScrollProgress(int i, int i2, int i3, int i4) {
    }
}
