package defpackage;

import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nzj extends c9h {
    public final /* synthetic */ byte d;
    public final gmv e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nzj(egh eghVar, egh eghVar2, byte b) {
        super(eghVar, eghVar2);
        this.d = b;
        eghVar.getClass();
        eghVar2.getClass();
        switch (b) {
            case 1:
                super(eghVar, eghVar2);
                emv[] emvVarArr = new emv[0];
                if (StringsKt.T("kotlin.Pair")) {
                    k530.l("Blank serial names are prohibited");
                    throw null;
                }
                rn4 rn4Var = new rn4("kotlin.Pair");
                rn4.a(rn4Var, "first", eghVar.getDescriptor());
                rn4.a(rn4Var, "second", eghVar2.getDescriptor());
                Unit unit = Unit.a;
                this.e = new gmv("kotlin.Pair", aex.u, rn4Var.c.size(), w52.X(emvVarArr), rn4Var);
                return;
            default:
                this.e = ut3.V("kotlin.collections.Map.Entry", aex.w, new emv[0], new nwh((Object) eghVar, (Object) eghVar2, (byte) 26));
                return;
        }
    }

    @Override // defpackage.c9h
    public final Object a(Object obj) {
        switch (this.d) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return entry.getKey();
            default:
                Pair pair = (Pair) obj;
                pair.getClass();
                return pair.b;
        }
    }

    @Override // defpackage.c9h
    public final Object b(Object obj) {
        switch (this.d) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return entry.getValue();
            default:
                Pair pair = (Pair) obj;
                pair.getClass();
                return pair.c;
        }
    }

    @Override // defpackage.c9h
    public final Object d(Object obj, Object obj2) {
        switch (this.d) {
            case 0:
                return new mzj(obj, obj2);
            default:
                return new Pair(obj, obj2);
        }
    }

    @Override // defpackage.c9h, defpackage.egh
    public final emv getDescriptor() {
        byte b = this.d;
        return this.e;
    }
}
