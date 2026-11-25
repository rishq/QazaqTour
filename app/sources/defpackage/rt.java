package defpackage;

import android.widget.ImageView;
import androidx.recyclerview.widget.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rt extends h {
    public final lt a;

    public rt(ei eiVar, lt ltVar) {
        super((ImageView) eiVar.b);
        this.a = ltVar;
        ((ImageView) eiVar.c).setOnClickListener(new go(this, (byte) 1));
    }
}
