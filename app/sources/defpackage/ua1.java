package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.widget.Button;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ua1 implements gn20 {
    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    @Override // defpackage.gn20
    public final fn20 a(View view, Pair pair, en20 en20Var) {
        Object fctVar;
        String string;
        CharSequence text;
        view.getClass();
        en20Var.getClass();
        float fFloatValue = ((Number) pair.b).floatValue();
        float fFloatValue2 = ((Number) pair.c).floatValue();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getRootView().getLocationOnScreen(iArr);
        view.getLocationOnScreen(iArr2);
        int i = iArr2[0] - iArr[0];
        int i2 = iArr2[1] - iArr[1];
        if (((fFloatValue < ((float) i) || fFloatValue > ((float) (view.getWidth() + i)) || fFloatValue2 < ((float) i2) || fFloatValue2 > ((float) (view.getHeight() + i2)) || en20Var != en20.Clickable || !view.isClickable() || view.getVisibility() != 0) ? null : view) == null) {
            return null;
        }
        String canonicalName = view.getClass().getCanonicalName();
        if (canonicalName == null) {
            canonicalName = view.getClass().getSimpleName();
        }
        String str = canonicalName;
        try {
            ect ectVar = gct.c;
            if (view.getId() == -1 || ((view.getId() & (-16777216)) == 0 && (view.getId() & 16777215) != 0)) {
                throw new Resources.NotFoundException();
            }
            Resources resources = view.getContext().getResources();
            fctVar = resources != null ? resources.getResourceEntryName(view.getId()) : null;
            if (fctVar == null) {
                fctVar = "";
            }
            if (gct.b(fctVar) != null) {
                if (view.getId() == -1) {
                    fctVar = null;
                } else {
                    String string2 = Integer.toString(view.getId(), CharsKt.checkRadix(16));
                    string2.getClass();
                    fctVar = "0x".concat(string2);
                }
            }
            String str2 = (String) fctVar;
            ArrayList arrayList = new ArrayList();
            View view2 = view;
            while (view2 != null) {
                arrayList.add(view2.getClass().getSimpleName());
                Object parent = view2.getParent();
                view2 = parent instanceof View ? (View) parent : null;
            }
            String strB0 = CollectionsKt.b0(arrayList, " → ", null, null, null, 62);
            Object tag = view.getTag();
            if (tag == null) {
                string = null;
            } else {
                if (!(tag instanceof String) && !(tag instanceof Number) && !(tag instanceof Boolean) && !(tag instanceof Character)) {
                    tag = null;
                }
                if (tag != null) {
                    string = tag.toString();
                } else {
                    string = null;
                }
            }
            Button button = view instanceof Button ? (Button) view : null;
            String string3 = (button == null || (text = button.getText()) == null) ? null : text.toString();
            CharSequence contentDescription = view.getContentDescription();
            String string4 = contentDescription != null ? contentDescription.toString() : null;
            Object tag2 = view.getTag(-1989905945);
            Boolean bool = tag2 instanceof Boolean ? (Boolean) tag2 : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Object tag3 = view.getTag(-633031234);
            Boolean bool2 = tag3 instanceof Boolean ? (Boolean) tag3 : null;
            boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
            Object tag4 = view.getTag(457577948);
            Boolean bool3 = tag4 instanceof Boolean ? (Boolean) tag4 : null;
            boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
            return new fn20(view, str, str2, string, string3, string4, "android_view", strB0, zBooleanValue || zBooleanValue3, zBooleanValue2 || zBooleanValue3);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
    }
}
