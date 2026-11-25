package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.coroutines.Continuation;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dxc {
    public final eza a;
    public final iya b;
    public final to6 c;
    public final io6 d;
    public final zgj e;
    public final fc9 f;

    public dxc(eza ezaVar, iya iyaVar, jt5 jt5Var, to6 to6Var, io6 io6Var, zgj zgjVar, fc9 fc9Var) {
        ezaVar.getClass();
        to6Var.getClass();
        this.a = ezaVar;
        this.b = iyaVar;
        this.c = to6Var;
        this.d = io6Var;
        this.e = zgjVar;
        this.f = fc9Var;
    }

    public final Boolean a(x0 x0Var, Object obj, String str) throws JSONException {
        obj.getClass();
        boolean z = x0Var instanceof qox;
        zgj zgjVar = this.e;
        Continuation continuation = null;
        if (z) {
            qox qoxVar = (qox) x0Var;
            String str2 = (String) obj;
            if (zgjVar != null) {
                zgjVar.debug("Handle response, status: " + qoxVar.p1());
            }
            if (!((l91) this.a).f(str2) && zgjVar != null) {
                zgjVar.warn("Failed to remove uploaded event file: ".concat(str2));
            }
            c(h5g.SUCCESS.getStatusCode(), "Event sent success.", cn1.o0(b(str, str2)));
            return null;
        }
        boolean z2 = x0Var instanceof lz2;
        byte b = 2;
        io6 io6Var = this.d;
        to6 to6Var = this.c;
        boolean z3 = true;
        char c = 1;
        char c2 = 1;
        if (z2) {
            lz2 lz2Var = (lz2) x0Var;
            if (zgjVar != null) {
                zgjVar.debug("Handle response, status: " + lz2Var.p1() + ", error: " + lz2Var.V1());
            }
            String str3 = (String) obj;
            ArrayList arrayListO0 = cn1.o0(b(str, str3));
            byte b2 = 0;
            if (!lz2Var.Y1()) {
                LinkedHashSet linkedHashSetW1 = lz2Var.W1();
                ArrayList arrayList = new ArrayList();
                ArrayList<d33> arrayList2 = new ArrayList();
                int i = 0;
                for (Object obj2 : arrayListO0) {
                    int i2 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    d33 d33Var = (d33) obj2;
                    if (linkedHashSetW1.contains(Integer.valueOf(i)) || lz2Var.X1(d33Var)) {
                        arrayList.add(d33Var);
                    } else {
                        arrayList2.add(d33Var);
                    }
                    i = i2;
                }
                if (arrayList.isEmpty()) {
                    ln1.f0(to6Var, io6Var, null, new bxc(this, obj, continuation, b2), 2);
                } else {
                    c(h5g.BAD_REQUEST.getStatusCode(), lz2Var.V1(), arrayList);
                    for (d33 d33Var2 : arrayList2) {
                        d33Var2.getClass();
                        this.b.g.mo44trySendJP2dKIU(new ab30(bb30.EVENT, d33Var2));
                    }
                    ln1.f0(to6Var, io6Var, null, new zx5(this, str3, arrayList, arrayList2, null, (byte) 8), 2);
                }
                return Boolean.valueOf(z3);
            }
            c(h5g.BAD_REQUEST.getStatusCode(), lz2Var.V1(), arrayListO0);
            ln1.f0(to6Var, io6Var, null, new axc(this, str3, continuation, b2), 2);
            z3 = false;
            return Boolean.valueOf(z3);
        }
        if (x0Var instanceof mtp) {
            mtp mtpVar = (mtp) x0Var;
            if (zgjVar != null) {
                zgjVar.debug("Handle response, status: " + mtpVar.p1() + ", error: " + mtpVar.V1());
            }
            String str4 = (String) obj;
            JSONArray jSONArrayB = b(str, str4);
            if (jSONArrayB.length() == 1) {
                c(h5g.PAYLOAD_TOO_LARGE.getStatusCode(), mtpVar.V1(), cn1.o0(jSONArrayB));
                ln1.f0(to6Var, io6Var, null, new axc(this, str4, continuation, c2 == true ? 1 : 0), 2);
            } else {
                ln1.f0(to6Var, io6Var, null, new snc(this, str4, jSONArrayB, continuation, (byte) 1), 2);
            }
            return Boolean.TRUE;
        }
        if (x0Var instanceof r0z) {
            r0z r0zVar = (r0z) x0Var;
            if (zgjVar != null) {
                zgjVar.debug("Handle response, status: " + r0zVar.p1() + ", error: " + r0zVar.V1());
            }
            ln1.f0(to6Var, io6Var, null, new bxc(this, obj, continuation, (byte) 3), 2);
            return Boolean.TRUE;
        }
        if (x0Var instanceof hvy) {
            hvy hvyVar = (hvy) x0Var;
            if (zgjVar != null) {
                zgjVar.debug("Handle response, status: " + hvyVar.p1());
            }
            ln1.f0(to6Var, io6Var, null, new bxc(this, obj, continuation, b), 2);
            return Boolean.TRUE;
        }
        p9c p9cVar = (p9c) x0Var;
        if (zgjVar != null) {
            zgjVar.debug("Handle response, status: " + p9cVar.p1() + ", error: " + p9cVar.V1());
        }
        ln1.f0(to6Var, io6Var, null, new bxc(this, obj, continuation, c == true ? 1 : 0), 2);
        return Boolean.TRUE;
    }

    public final JSONArray b(String str, String str2) throws JSONException {
        try {
            return new JSONArray(str);
        } catch (JSONException e) {
            Continuation continuation = null;
            axc axcVar = new axc(this, str2, continuation, (byte) 2);
            to6 to6Var = this.c;
            io6 io6Var = this.d;
            ln1.f0(to6Var, io6Var, null, axcVar, 2);
            bie bieVar = new bie(Regex.c(new Regex("\"insert_id\":\"(.{36})\","), str));
            while (bieVar.hasNext()) {
                ln1.f0(to6Var, io6Var, null, new mf9(this, (MatchResult) bieVar.next(), continuation, (byte) 21), 2);
            }
            throw e;
        }
    }

    public final void c(int i, String str, ArrayList arrayList) {
        dxc dxcVar;
        int i2;
        String str2;
        fc9 fc9Var;
        if (!arrayList.isEmpty() && (fc9Var = this.f) != null) {
            cvt.B(fc9Var, arrayList, i, str);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            d33 d33Var = (d33) it.next();
            String str3 = d33Var.f;
            if (str3 != null) {
                dxcVar = this;
                i2 = i;
                str2 = str;
                ln1.f0(dxcVar.c, dxcVar.d, null, new cxc(dxcVar, str3, d33Var, i2, str2, (Continuation) null), 2);
            } else {
                dxcVar = this;
                i2 = i;
                str2 = str;
            }
            this = dxcVar;
            i = i2;
            str = str2;
        }
    }
}
