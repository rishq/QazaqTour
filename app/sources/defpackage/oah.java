package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class oah extends n3 {
    public final bah f;
    public final emv g;
    public final Iterator h;
    public final n9h i;
    public String j;
    public k9h k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oah(u8h u8hVar, bah bahVar, emv emvVar, String str, emv emvVar2) {
        super(u8hVar, str);
        u8hVar.getClass();
        emvVar.getClass();
        this.f = bahVar;
        this.g = emvVar2;
        this.h = bahVar.b.entrySet().iterator();
        this.i = this.e.e ? null : new n9h(emvVar);
    }

    @Override // defpackage.n3, defpackage.xh8
    public final boolean D() {
        n9h n9hVar = this.i;
        return !(n9hVar != null ? n9hVar.b : false) && super.D();
    }

    @Override // defpackage.n3
    public k9h H(String str) {
        str.getClass();
        k9h k9hVar = this.k;
        return k9hVar == null ? (k9h) sjk.c(str, this.f) : k9hVar;
    }

    @Override // defpackage.n3
    public String T(emv emvVar, int i) {
        emvVar.getClass();
        String str = this.j;
        return str == null ? emvVar.f(i) : str;
    }

    @Override // defpackage.n3
    public final k9h V() {
        return this.f;
    }

    @Override // defpackage.n3, defpackage.xh8
    public final zk5 b(emv emvVar) {
        emvVar.getClass();
        emv emvVar2 = this.g;
        if (emvVar != emvVar2) {
            return super.b(emvVar);
        }
        k9h k9hVarI = I();
        String strI = emvVar2.i();
        if (k9hVarI instanceof bah) {
            return new oah(this.c, (bah) k9hVarI, emvVar, this.d, this.g);
        }
        StringBuilder sb = new StringBuilder("Expected ");
        uos uosVar = tos.a;
        sb.append(uosVar.b(bah.class).A());
        sb.append(", but had ");
        sb.append(uosVar.b(k9hVarI.getClass()).A());
        String strP = u.p(sb, " as the serialized body of ", strI);
        throw new JsonDecodingException(ut3.p0(-1, strP, X(), null, this.c.a.m ? ut3.C0(-1, k9hVarI.toString()).toString() : null), strP);
    }

    @Override // defpackage.zk5
    public int y(emv emvVar) {
        n9h n9hVar;
        Map.Entry entry;
        String str;
        int iD;
        emvVar.getClass();
        while (true) {
            Iterator it = this.h;
            boolean zHasNext = it.hasNext();
            n9hVar = this.i;
            String strK = null;
            if (!zHasNext) {
                int iB = n9hVar != null ? n9hVar.b() : -1;
                if (iB != -1) {
                    this.j = emvVar.f(iB);
                    this.k = null;
                }
                return iB;
            }
            entry = (Map.Entry) it.next();
            str = (String) entry.getKey();
            u8h u8hVar = this.c;
            iD = jq6.D(emvVar, u8hVar, str);
            if (iD != -3) {
                if (!this.e.g) {
                    break;
                }
                k9h k9hVar = (k9h) entry.getValue();
                boolean zJ = emvVar.j(iD);
                emv emvVarH = emvVar.h(iD);
                if (!zJ || emvVarH.c() || !(k9hVar instanceof y9h)) {
                    if (!Intrinsics.f(emvVarH.b(), kmv.u) || (emvVarH.c() && (k9hVar instanceof y9h))) {
                        break;
                    }
                    hah hahVar = k9hVar instanceof hah ? (hah) k9hVar : null;
                    if (hahVar != null) {
                        cmg cmgVar = l9h.a;
                        if (!(hahVar instanceof y9h)) {
                            strK = hahVar.k();
                        }
                    }
                    if (strK == null) {
                        break;
                    }
                    int iD2 = jq6.D(emvVarH, u8hVar, strK);
                    boolean z = !u8hVar.a.e && emvVarH.c();
                    if (iD2 != -3 || (!zJ && !z)) {
                        break;
                    }
                }
            } else if (!str.equals(this.d) && !jq6.H(u8hVar, emvVar)) {
                String strD = fbu.d(CoreConstants.SINGLE_QUOTE_CHAR, "Encountered an unknown key '", str);
                throw new JsonDecodingException(ut3.p0(-1, strD, X(), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.", u8hVar.a.m ? ut3.C0(-1, this.f.toString()).toString() : null), strD);
            }
        }
        if (n9hVar != null) {
            n9hVar.a(iD);
        }
        this.j = str;
        this.k = (k9h) entry.getValue();
        return iD;
    }

    public /* synthetic */ oah(u8h u8hVar, bah bahVar, emv emvVar, String str, int i) {
        this(u8hVar, bahVar, emvVar, (i & 8) != 0 ? null : str, (emv) null);
    }
}
