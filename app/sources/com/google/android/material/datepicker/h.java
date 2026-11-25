package com.google.android.material.datepicker;

import defpackage.o6o;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends o6o {
    public final /* synthetic */ MaterialTextInputPicker a;

    public h(MaterialTextInputPicker materialTextInputPicker) {
        this.a = materialTextInputPicker;
    }

    @Override // defpackage.o6o
    public final void a() {
        Iterator it = this.a.b.iterator();
        while (it.hasNext()) {
            ((o6o) it.next()).a();
        }
    }

    @Override // defpackage.o6o
    public final void b(Object obj) {
        Iterator it = this.a.b.iterator();
        while (it.hasNext()) {
            ((o6o) it.next()).b(obj);
        }
    }
}
