package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u52 implements Iterable, efh {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ u52(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return cn3.g0((Object[]) obj);
            default:
                return new s3((Iterator) ((Function0) obj).invoke());
        }
    }
}
