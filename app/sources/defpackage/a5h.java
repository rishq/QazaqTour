package defpackage;

import io.ktor.http.LinkHeader;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class a5h implements iwq {
    public static final /* synthetic */ dgh[] e = {new lkr(a5h.class, LinkHeader.Parameters.Type, "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0)};
    public final evd a;
    public final ysw b;
    public final bcj c;
    public final bns d;

    public a5h(opv opvVar, ans ansVar, evd evdVar) {
        opvVar.getClass();
        evdVar.getClass();
        this.a = evdVar;
        this.b = ansVar != null ? jy9.J(ansVar) : ysw.P0;
        this.c = new bcj((fcj) ((b00) opvVar.b).a, new x5(opvVar, this, (byte) 29));
        this.d = ansVar != null ? (bns) CollectionsKt.V(ansVar.c()) : null;
    }

    @Override // defpackage.hg1
    public final ysw c() {
        return this.b;
    }

    @Override // defpackage.hg1
    public Map d() {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        return aaaVar;
    }

    @Override // defpackage.hg1
    public final evd e() {
        return this.a;
    }

    @Override // defpackage.hg1
    public final vmh getType() {
        Object objV = bb20.V(this.c, e[0]);
        objV.getClass();
        return (vcw) objV;
    }
}
