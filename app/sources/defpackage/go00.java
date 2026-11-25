package defpackage;

import android.content.res.XmlResourceParser;
import android.view.View;
import com.alltrails.alltrails.R;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class go00 {
    public static final long a(float f, float f2) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = fo00.c;
        return jFloatToRawIntBits;
    }

    public static final iqu b(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            iqu iquVar = tag instanceof iqu ? (iqu) tag : null;
            if (iquVar != null) {
                return iquVar;
            }
            Object objC0 = gfj.c0(view);
            view = objC0 instanceof View ? (View) objC0 : null;
        }
        return null;
    }

    public static boolean c(byte b) {
        return b > -65;
    }

    public static final void d(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int next = xmlResourceParser.next();
        while (next != 2 && next != 1) {
            next = xmlResourceParser.next();
        }
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
    }
}
