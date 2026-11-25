package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class a59 extends s59 implements nfh {
    public final xvh t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a59(cfh cfhVar, ekr ekrVar, beh behVar) {
        super(cfhVar, ekrVar, behVar);
        cfhVar.getClass();
        ekrVar.getClass();
        behVar.getClass();
        this.t = myh.a(f2i.PUBLICATION, new e6(this, HttpConstants.CR));
    }

    @Override // defpackage.s59
    /* JADX INFO: renamed from: M */
    public final s59 y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new a59(cfhVar, I(), behVar);
    }

    @Override // defpackage.ofh
    public final jfh getSetter() {
        return (z49) this.t.getValue();
    }

    @Override // defpackage.nfh
    public final void set(Object obj, Object obj2) throws IllegalCallableAccessException {
        ((z49) this.t.getValue()).call(obj, obj2);
    }

    @Override // defpackage.s59, defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        return new a59(cfhVar, I(), behVar);
    }

    @Override // defpackage.nfh, defpackage.ofh
    public final mfh getSetter() {
        return (z49) this.t.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a59(cfh cfhVar, String str, String str2, Object obj) {
        super(cfhVar, str, str2, obj);
        str.getClass();
        str2.getClass();
        this.t = myh.a(f2i.PUBLICATION, new e6(this, HttpConstants.CR));
    }
}
