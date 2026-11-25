package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ge9 extends ie9 {
    public final int a;
    public final int b;
    public final ArrayList c;
    public final Collection d;

    public ge9(ArrayList arrayList, Collection collection) {
        this.a = yg8.G(arrayList);
        this.b = yg8.G(collection);
        this.c = arrayList;
        this.d = collection;
    }

    @Override // defpackage.ie9
    public final boolean areContentsTheSame(int i, int i2) {
        return yg8.F(i2, this.d).k(yg8.F(i, this.c));
    }

    @Override // defpackage.ie9
    public final boolean areItemsTheSame(int i, int i2) {
        return yg8.F(i2, this.d).m(yg8.F(i, this.c));
    }

    @Override // defpackage.ie9
    public final Object getChangePayload(int i, int i2) {
        return yg8.F(i, this.c).f(yg8.F(i2, this.d));
    }

    @Override // defpackage.ie9
    public final int getNewListSize() {
        return this.b;
    }

    @Override // defpackage.ie9
    public final int getOldListSize() {
        return this.a;
    }
}
