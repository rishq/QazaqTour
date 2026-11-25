package defpackage;

import android.os.Bundle;
import io.netty.handler.codec.http.HttpConstants;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vyt extends ut3 {
    public final dgn c;
    public int d = -1;
    public String e = "";
    public final xzo f = env.a;

    public vyt(Bundle bundle, LinkedHashMap linkedHashMap) {
        this.c = new dgn(bundle, linkedHashMap, HttpConstants.CR);
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final boolean D() {
        String str = this.e;
        str.getClass();
        dgn dgnVar = this.c;
        yol yolVar = (yol) ((LinkedHashMap) dgnVar.d).get(str);
        return (yolVar != null ? yolVar.a((Bundle) dgnVar.c, str) : null) != null;
    }

    public final Object W0() {
        String str = this.e;
        str.getClass();
        dgn dgnVar = this.c;
        yol yolVar = (yol) ((LinkedHashMap) dgnVar.d).get(str);
        Object objA = yolVar != null ? yolVar.a((Bundle) dgnVar.c, str) : null;
        if (objA != null) {
            return objA;
        }
        bwm.m(this.e, "Unexpected null value for non-nullable argument ");
        return null;
    }

    @Override // defpackage.zk5
    public final xzo c() {
        return this.f;
    }

    @Override // defpackage.xh8
    public final Object f(egh eghVar) {
        eghVar.getClass();
        return W0();
    }

    @Override // defpackage.ut3
    public final Object k0() {
        return W0();
    }

    @Override // defpackage.ut3, defpackage.xh8
    public final xh8 m(emv emvVar) {
        emvVar.getClass();
        if (zfj.N(emvVar)) {
            this.e = emvVar.f(0);
            this.d = 0;
        }
        return this;
    }

    @Override // defpackage.zk5
    public final int y(emv emvVar) {
        String strF;
        emvVar.getClass();
        int i = this.d;
        do {
            i++;
            if (i >= emvVar.e()) {
                return -1;
            }
            strF = emvVar.f(i);
            strF.getClass();
        } while (!((Bundle) this.c.c).containsKey(strF));
        this.d = i;
        this.e = strF;
        return i;
    }
}
