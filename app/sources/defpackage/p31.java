package defpackage;

import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p31 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ a41 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p31(a41 a41Var, byte b) {
        super(0);
        this.h = b;
        this.i = a41Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        a41 a41Var = this.i;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) ((nqw) a41Var.r).getValue();
                bool.getClass();
                return bool;
            default:
                LocaleList locales = a41Var.getConfiguration().getLocales();
                x7j x7jVar = new x7j(new y7j(locales));
                if (locales.isEmpty()) {
                    x7jVar = new x7j(new y7j(LocaleList.getDefault()));
                }
                y7j y7jVar = x7jVar.a;
                int size = y7jVar.a.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    Locale locale = y7jVar.a.get(i);
                    locale.getClass();
                    arrayList.add(new u7j(locale));
                }
                return new w7j(arrayList);
        }
    }
}
