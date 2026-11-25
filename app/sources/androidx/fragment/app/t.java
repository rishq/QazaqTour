package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;
import ch.qos.logback.core.joran.action.Action;
import defpackage.d6e;
import defpackage.fzd;
import defpackage.gzd;
import defpackage.hwr;
import defpackage.hzd;
import defpackage.jwd;
import defpackage.k530;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t implements LayoutInflater.Factory2 {
    public final y b;

    public t(y yVar) {
        this.b = yVar;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        a0 a0VarG;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        y yVar = this.b;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, yVar);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, Action.CLASS_ATTRIBUTE);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hwr.a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = Fragment.class.isAssignableFrom(r.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    Fragment fragmentE = resourceId != -1 ? yVar.E(resourceId) : null;
                    if (fragmentE == null && string != null) {
                        fragmentE = yVar.F(string);
                    }
                    if (fragmentE == null && id != -1) {
                        fragmentE = yVar.E(id);
                    }
                    if (fragmentE == null) {
                        r rVarM = yVar.M();
                        context.getClassLoader();
                        fragmentE = rVarM.a(attributeValue);
                        fragmentE.mFromLayout = true;
                        fragmentE.mFragmentId = resourceId != 0 ? resourceId : id;
                        fragmentE.mContainerId = id;
                        fragmentE.mTag = string;
                        fragmentE.mInLayout = true;
                        fragmentE.mFragmentManager = yVar;
                        jwd jwdVar = yVar.x;
                        fragmentE.mHost = jwdVar;
                        fragmentE.onInflate(jwdVar.c, attributeSet, fragmentE.mSavedFragmentState);
                        a0VarG = yVar.a(fragmentE);
                        if (y.P(2)) {
                            Log.v("FragmentManager", "Fragment " + fragmentE + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (fragmentE.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        fragmentE.mInLayout = true;
                        fragmentE.mFragmentManager = yVar;
                        jwd jwdVar2 = yVar.x;
                        fragmentE.mHost = jwdVar2;
                        fragmentE.onInflate(jwdVar2.c, attributeSet, fragmentE.mSavedFragmentState);
                        a0VarG = yVar.g(fragmentE);
                        if (y.P(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + fragmentE + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    gzd gzdVar = hzd.a;
                    FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragmentE, viewGroup);
                    hzd.c(fragmentTagUsageViolation);
                    gzd gzdVarA = hzd.a(fragmentE);
                    if (gzdVarA.a.contains(fzd.DETECT_FRAGMENT_TAG_USAGE) && hzd.e(gzdVarA, fragmentE.getClass(), FragmentTagUsageViolation.class)) {
                        hzd.b(gzdVarA, fragmentTagUsageViolation);
                    }
                    fragmentE.mContainer = viewGroup;
                    a0VarG.k();
                    a0VarG.j();
                    View view2 = fragmentE.mView;
                    if (view2 == null) {
                        k530.f(d6e.B("Fragment ", attributeValue, " did not create a view."));
                        return null;
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (fragmentE.mView.getTag() == null) {
                        fragmentE.mView.setTag(string);
                    }
                    fragmentE.mView.addOnAttachStateChangeListener(new s(this, a0VarG));
                    return fragmentE.mView;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
