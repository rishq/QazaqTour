package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ng3 extends Drawable.ConstantState {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public ng3(og3 og3Var) {
        this.b = og3Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.a) {
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        switch (this.a) {
            case 0:
                return (og3) this.b;
            default:
                return new oze(this);
        }
    }

    public ng3(uze uzeVar) {
        this.b = uzeVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        switch (this.a) {
            case 1:
                return new oze(this);
            default:
                return super.newDrawable(resources);
        }
    }
}
