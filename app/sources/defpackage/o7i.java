package defpackage;

import android.view.Choreographer;
import androidx.activity.ComponentActivity;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o7i implements ho8 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o7i(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.ho8
    public final void onDestroy(l8i l8iVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((LinkedHashSet) ((skd) obj).d).clear();
                break;
            default:
                ivu ivuVar = (ivu) obj;
                ivuVar.getViewNodeWindowManager();
                ivuVar.b();
                break;
        }
    }

    @Override // defpackage.ho8
    public final void onPause(l8i l8iVar) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                skd skdVar = (skd) obj;
                ((zyj) skdVar.e).a();
                ((al5) skdVar.c).d();
                break;
            default:
                ivu ivuVar = (ivu) obj;
                Choreographer.getInstance().removeFrameCallback(ivuVar.x);
                ivuVar.getViewNodeWindowManager();
                break;
        }
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        byte b = this.b;
        Object obj = this.c;
        l8iVar.getClass();
        switch (b) {
            case 0:
                skd skdVar = (skd) obj;
                ((zyj) skdVar.e).b((al5) skdVar.c);
                break;
            default:
                ivu ivuVar = (ivu) obj;
                ivuVar.getViewNodeWindowManager();
                Choreographer choreographer = Choreographer.getInstance();
                ke1 ke1Var = ivuVar.x;
                choreographer.removeFrameCallback(ke1Var);
                Choreographer.getInstance().postFrameCallback(ke1Var);
                ComponentActivity activity = ivuVar.getActivity();
                if (activity != null) {
                    activity.getWindow().addFlags(128);
                }
                break;
        }
    }
}
