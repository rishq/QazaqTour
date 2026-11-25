package defpackage;

import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class jiv {
    public static final /* synthetic */ dgh[] a = {new khl(jiv.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), new khl(jiv.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1), new khl(jiv.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), new khl(jiv.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new khl(jiv.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new khl(jiv.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new khl(jiv.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new khl(jiv.class, "isSensitiveData", "isSensitiveData(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new khl(jiv.class, "contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;", 1), new khl(jiv.class, "contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentDataType;", 1), new khl(jiv.class, "fillableData", "getFillableData(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/FillableData;", 1), new khl(jiv.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1), new khl(jiv.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1), new khl(jiv.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1), new khl(jiv.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new khl(jiv.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1), new khl(jiv.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), new khl(jiv.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new khl(jiv.class, "inputText", "getInputText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), new khl(jiv.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1), new khl(jiv.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1), new khl(jiv.class, "textCompositionRange", "getTextCompositionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/TextRange;", 1), new khl(jiv.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new khl(jiv.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new khl(jiv.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1), new khl(jiv.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1), new khl(jiv.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1), new khl(jiv.class, "inputTextSuggestionState", "getInputTextSuggestionState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/InputTextSuggestionState;", 1), new khl(jiv.class, "isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1), new khl(jiv.class, "maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1), new khl(jiv.class, "shape", "getShape(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/graphics/Shape;", 1), new khl(jiv.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1)};

    static {
        liv livVar = hiv.a;
        liv livVar2 = vhv.a;
    }

    public static void a(miv mivVar, Function0 function0) {
        mivVar.d(vhv.v, new j7(null, function0));
    }

    public static void b(miv mivVar, Function1 function1) {
        mivVar.d(vhv.a, new j7(null, function1));
    }

    public static final void c(miv mivVar, String str, Function0 function0) {
        mivVar.d(vhv.b, new j7(str, function0));
    }

    public static void d(miv mivVar, Function1 function1) {
        mivVar.d(vhv.h, new j7(null, function1));
    }

    public static final void e(miv mivVar, dz4 dz4Var) {
        liv livVar = hiv.a;
        liv livVar2 = hiv.f;
        dgh dghVar = a[24];
        mivVar.d(livVar2, dz4Var);
    }

    public static final void f(miv mivVar, ez4 ez4Var) {
        liv livVar = hiv.g;
        dgh dghVar = a[25];
        mivVar.d(livVar, ez4Var);
    }

    public static final void g(miv mivVar, String str) {
        liv livVar = hiv.a;
        mivVar.d(hiv.a, a.c(str));
    }

    public static final void h(miv mivVar, List list) {
        liv livVar = vhv.a;
        liv livVar2 = vhv.x;
        dgh dghVar = a[31];
        mivVar.d(livVar2, list);
    }

    public static final void i(miv mivVar) {
        liv livVar = hiv.k;
        dgh dghVar = a[3];
        mivVar.d(livVar, new iri());
    }

    public static final void j(miv mivVar, cfr cfrVar) {
        liv livVar = hiv.a;
        liv livVar2 = hiv.c;
        dgh dghVar = a[1];
        mivVar.d(livVar2, cfrVar);
    }

    public static final void k(miv mivVar, int i) {
        liv livVar = hiv.z;
        dgh dghVar = a[14];
        mivVar.d(livVar, new put(i));
    }

    public static final void l(miv mivVar, boolean z) {
        liv livVar = hiv.a;
        liv livVar2 = hiv.J;
        dgh dghVar = a[23];
        mivVar.d(livVar2, Boolean.valueOf(z));
    }

    public static final void m(miv mivVar, rwv rwvVar) {
        liv livVar = hiv.a;
        liv livVar2 = hiv.Q;
        dgh dghVar = a[30];
        mivVar.d(livVar2, rwvVar);
    }

    public static final void n(miv mivVar, bxy bxyVar) {
        liv livVar = hiv.a;
        liv livVar2 = hiv.K;
        dgh dghVar = a[26];
        mivVar.d(livVar2, bxyVar);
    }

    public static final void o(miv mivVar) {
        liv livVar = hiv.n;
        dgh dghVar = a[6];
        mivVar.d(livVar, Boolean.TRUE);
    }

    public static final void p(miv mivVar, float f) {
        liv livVar = hiv.a;
        liv livVar2 = hiv.u;
        dgh dghVar = a[11];
        mivVar.d(livVar2, Float.valueOf(f));
    }
}
