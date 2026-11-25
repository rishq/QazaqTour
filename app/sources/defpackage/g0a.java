package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class g0a extends ArrayList {
    public final /* synthetic */ byte b;

    public /* synthetic */ g0a() {
        this.b = (byte) 0;
    }

    @Override // java.util.ArrayList
    public Object clone() {
        switch (this.b) {
            case 0:
                g0a g0aVar = new g0a(size(), (byte) 0);
                Iterator<E> it = iterator();
                while (it.hasNext()) {
                    g0aVar.add(((d0a) it.next()).clone());
                }
                return g0aVar;
            default:
                return super.clone();
        }
    }

    public boolean d() {
        return size() < 0;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        switch (this.b) {
            case 0:
                StringBuilder sbB = hdx.b();
                Iterator<E> it = iterator();
                while (it.hasNext()) {
                    d0a d0aVar = (d0a) it.next();
                    if (sbB.length() != 0) {
                        sbB.append("\n");
                    }
                    sbB.append(d0aVar.p());
                }
                return hdx.g(sbB);
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0a(int i, byte b) {
        super(i);
        this.b = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0a(Collection collection) {
        super(collection);
        this.b = (byte) 0;
    }
}
