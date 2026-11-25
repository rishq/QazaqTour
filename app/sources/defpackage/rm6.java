package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rm6 implements Iterable, efh {
    public final /* synthetic */ byte b;
    public final Object c;

    public rm6() {
        this.b = (byte) 0;
        this.c = new CopyOnWriteArrayList();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Iterator it = ((CopyOnWriteArrayList) obj).iterator();
                it.getClass();
                return it;
            case 1:
                return ((Sequence) obj).iterator();
            default:
                return new hmv((vra) obj);
        }
    }

    public /* synthetic */ rm6(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
