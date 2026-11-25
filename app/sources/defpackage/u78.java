package defpackage;

import com.qazaqtour.qazaqtour.app.QazaqTourApplication;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u78 implements Consumer {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u78(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ArrayList) obj2).add(wgj.W((xd00) obj));
                break;
            case 1:
                xd00 xd00Var = (xd00) obj;
                xd00Var.getClass();
                ((ArrayList) obj2).add(wgj.W(xd00Var));
                break;
            case 2:
                xd00 xd00Var2 = (xd00) obj;
                xd00Var2.getClass();
                ((ArrayList) obj2).add(wgj.W(xd00Var2));
                break;
            default:
                int i = QazaqTourApplication.n;
                ((m7i) obj2).a((ho8) obj);
                break;
        }
    }
}
