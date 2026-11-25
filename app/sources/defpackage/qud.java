package defpackage;

import android.graphics.Bitmap;
import ch.qos.logback.classic.Level;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qud extends yk6 {
    public Bitmap h;
    public File i;
    public ko40 j;
    public /* synthetic */ Object k;
    public final /* synthetic */ ko40 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qud(ko40 ko40Var, yk6 yk6Var) {
        super(yk6Var);
        this.l = ko40Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        Object objX = this.l.x(null, null, null, this);
        return objX == vo6.COROUTINE_SUSPENDED ? objX : new gct(objX);
    }
}
