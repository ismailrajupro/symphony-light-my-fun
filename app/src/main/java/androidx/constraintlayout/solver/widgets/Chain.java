package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.ArrayRow;
import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Chain {
    private static final boolean DEBUG = false;
    public static final boolean USE_CHAIN_OPTIMIZATION = false;

    public static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ArrayList<ConstraintWidget> arrayList, int i) {
        ChainHead[] chainHeadArr;
        int i2;
        int i3;
        if (i == 0) {
            i2 = constraintWidgetContainer.mHorizontalChainsSize;
            chainHeadArr = constraintWidgetContainer.mHorizontalChainsArray;
            i3 = 0;
        } else {
            int i4 = constraintWidgetContainer.mVerticalChainsSize;
            chainHeadArr = constraintWidgetContainer.mVerticalChainsArray;
            i2 = i4;
            i3 = 2;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            ChainHead chainHead = chainHeadArr[i5];
            chainHead.define();
            if (arrayList == null || (arrayList != null && arrayList.contains(chainHead.mFirst))) {
                applyChainConstraints(constraintWidgetContainer, linearSystem, i, i3, chainHead);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004a A[PHI: r8 r14
  0x004a: PHI (r8v4 boolean) = (r8v2 boolean), (r8v52 boolean) binds: [B:28:0x0048, B:17:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x004a: PHI (r14v4 boolean) = (r14v2 boolean), (r14v38 boolean) binds: [B:28:0x0048, B:17:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004c A[PHI: r8 r14
  0x004c: PHI (r8v49 boolean) = (r8v2 boolean), (r8v52 boolean) binds: [B:28:0x0048, B:17:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r14v35 boolean) = (r14v2 boolean), (r14v38 boolean) binds: [B:28:0x0048, B:17:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r37v0, types: [androidx.constraintlayout.solver.LinearSystem] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26, types: [androidx.constraintlayout.solver.SolverVariable] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i, int i2, ChainHead chainHead) {
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        ConstraintWidget constraintWidget;
        int i4;
        ConstraintAnchor constraintAnchor;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        ConstraintWidget constraintWidget2;
        ConstraintAnchor constraintAnchor2;
        SolverVariable solverVariable3;
        SolverVariable solverVariable4;
        ConstraintWidget constraintWidget3;
        ?? r5;
        float f;
        int size;
        ArrayList<ConstraintWidget> arrayList;
        int i5;
        boolean z4;
        ConstraintWidget constraintWidget4;
        boolean z5;
        int i6;
        ConstraintWidget constraintWidget5 = chainHead.mFirst;
        ConstraintWidget constraintWidget6 = chainHead.mLast;
        ConstraintWidget constraintWidget7 = chainHead.mFirstVisibleWidget;
        ConstraintWidget constraintWidget8 = chainHead.mLastVisibleWidget;
        ConstraintWidget constraintWidget9 = chainHead.mHead;
        float f2 = chainHead.mTotalWeight;
        ConstraintWidget constraintWidget10 = chainHead.mFirstMatchConstraintWidget;
        ConstraintWidget constraintWidget11 = chainHead.mLastMatchConstraintWidget;
        boolean z6 = constraintWidgetContainer.mListDimensionBehaviors[i] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i == 0) {
            z = constraintWidget9.mHorizontalChainStyle == 0;
            z2 = constraintWidget9.mHorizontalChainStyle == 1;
            z3 = constraintWidget9.mHorizontalChainStyle == 2;
        } else {
            z = constraintWidget9.mVerticalChainStyle == 0;
            z2 = constraintWidget9.mVerticalChainStyle == 1;
            if (constraintWidget9.mVerticalChainStyle == 2) {
            }
        }
        ?? r7 = constraintWidget5;
        boolean z7 = z2;
        boolean z8 = z;
        boolean z9 = false;
        while (true) {
            if (z9) {
                break;
            }
            ConstraintAnchor constraintAnchor3 = r7.mListAnchors[i2];
            int i7 = z3 ? 1 : 4;
            int margin = constraintAnchor3.getMargin();
            float f3 = f2;
            boolean z10 = z9;
            boolean z11 = r7.mListDimensionBehaviors[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && r7.mResolvedMatchConstraintDefault[i] == 0;
            if (constraintAnchor3.mTarget != null && r7 != constraintWidget5) {
                margin += constraintAnchor3.mTarget.getMargin();
            }
            int i8 = margin;
            if (!z3 || r7 == constraintWidget5 || r7 == constraintWidget7) {
                z4 = z7;
            } else {
                z4 = z7;
                i7 = 8;
            }
            if (constraintAnchor3.mTarget != null) {
                if (r7 == constraintWidget7) {
                    z5 = z8;
                    constraintWidget4 = constraintWidget9;
                    linearSystem.addGreaterThan(constraintAnchor3.mSolverVariable, constraintAnchor3.mTarget.mSolverVariable, i8, 6);
                } else {
                    constraintWidget4 = constraintWidget9;
                    z5 = z8;
                    linearSystem.addGreaterThan(constraintAnchor3.mSolverVariable, constraintAnchor3.mTarget.mSolverVariable, i8, 8);
                }
                linearSystem.addEquality(constraintAnchor3.mSolverVariable, constraintAnchor3.mTarget.mSolverVariable, i8, (!z11 || z3) ? i7 : 5);
            } else {
                constraintWidget4 = constraintWidget9;
                z5 = z8;
            }
            if (z6) {
                if (r7.getVisibility() == 8 || r7.mListDimensionBehaviors[i] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i6 = 0;
                } else {
                    i6 = 0;
                    linearSystem.addGreaterThan(r7.mListAnchors[i2 + 1].mSolverVariable, r7.mListAnchors[i2].mSolverVariable, 0, 5);
                }
                linearSystem.addGreaterThan(r7.mListAnchors[i2].mSolverVariable, constraintWidgetContainer.mListAnchors[i2].mSolverVariable, i6, 8);
            }
            ConstraintAnchor constraintAnchor4 = r7.mListAnchors[i2 + 1].mTarget;
            if (constraintAnchor4 != null) {
                ConstraintWidget constraintWidget12 = constraintAnchor4.mOwner;
                if (constraintWidget12.mListAnchors[i2].mTarget != null && constraintWidget12.mListAnchors[i2].mTarget.mOwner == r7) {
                    obj = constraintWidget12;
                }
            }
            if (obj != null) {
                r7 = obj;
                z9 = z10;
            } else {
                z9 = true;
            }
            z7 = z4;
            f2 = f3;
            z8 = z5;
            constraintWidget9 = constraintWidget4;
            r7 = r7;
        }
        ConstraintWidget constraintWidget13 = constraintWidget9;
        float f4 = f2;
        boolean z12 = z8;
        boolean z13 = z7;
        if (constraintWidget8 != null) {
            int i9 = i2 + 1;
            if (constraintWidget6.mListAnchors[i9].mTarget != null) {
                ConstraintAnchor constraintAnchor5 = constraintWidget8.mListAnchors[i9];
                if ((constraintWidget8.mListDimensionBehaviors[i] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget8.mResolvedMatchConstraintDefault[i] == 0) && !z3 && constraintAnchor5.mTarget.mOwner == constraintWidgetContainer) {
                    linearSystem.addEquality(constraintAnchor5.mSolverVariable, constraintAnchor5.mTarget.mSolverVariable, -constraintAnchor5.getMargin(), 5);
                } else if (z3 && constraintAnchor5.mTarget.mOwner == constraintWidgetContainer) {
                    linearSystem.addEquality(constraintAnchor5.mSolverVariable, constraintAnchor5.mTarget.mSolverVariable, -constraintAnchor5.getMargin(), 4);
                }
                linearSystem.addLowerThan(constraintAnchor5.mSolverVariable, constraintWidget6.mListAnchors[i9].mTarget.mSolverVariable, -constraintAnchor5.getMargin(), 6);
            }
        }
        if (z6) {
            int i10 = i2 + 1;
            linearSystem.addGreaterThan(constraintWidgetContainer.mListAnchors[i10].mSolverVariable, constraintWidget6.mListAnchors[i10].mSolverVariable, constraintWidget6.mListAnchors[i10].getMargin(), 8);
        }
        ArrayList<ConstraintWidget> arrayList2 = chainHead.mWeightedMatchConstraintsWidgets;
        if (arrayList2 != null && (size = arrayList2.size()) > 1) {
            float f5 = (!chainHead.mHasUndefinedWeights || chainHead.mHasComplexMatchWeights) ? f4 : chainHead.mWidgetsMatchCount;
            float f6 = 0.0f;
            ConstraintWidget constraintWidget14 = null;
            int i11 = 0;
            float f7 = 0.0f;
            while (i11 < size) {
                ConstraintWidget constraintWidget15 = arrayList2.get(i11);
                float f8 = constraintWidget15.mWeight[i];
                if (f8 < f6) {
                    if (chainHead.mHasComplexMatchWeights) {
                        linearSystem.addEquality(constraintWidget15.mListAnchors[i2 + 1].mSolverVariable, constraintWidget15.mListAnchors[i2].mSolverVariable, 0, 4);
                        arrayList = arrayList2;
                        i5 = size;
                        i11++;
                        size = i5;
                        arrayList2 = arrayList;
                        f6 = 0.0f;
                    } else {
                        f8 = 1.0f;
                        f6 = 0.0f;
                    }
                }
                if (f8 == f6) {
                    linearSystem.addEquality(constraintWidget15.mListAnchors[i2 + 1].mSolverVariable, constraintWidget15.mListAnchors[i2].mSolverVariable, 0, 8);
                    arrayList = arrayList2;
                    i5 = size;
                    i11++;
                    size = i5;
                    arrayList2 = arrayList;
                    f6 = 0.0f;
                } else {
                    if (constraintWidget14 != null) {
                        SolverVariable solverVariable5 = constraintWidget14.mListAnchors[i2].mSolverVariable;
                        int i12 = i2 + 1;
                        SolverVariable solverVariable6 = constraintWidget14.mListAnchors[i12].mSolverVariable;
                        SolverVariable solverVariable7 = constraintWidget15.mListAnchors[i2].mSolverVariable;
                        arrayList = arrayList2;
                        SolverVariable solverVariable8 = constraintWidget15.mListAnchors[i12].mSolverVariable;
                        i5 = size;
                        ArrayRow arrayRowCreateRow = linearSystem.createRow();
                        arrayRowCreateRow.createRowEqualMatchDimensions(f7, f5, f8, solverVariable5, solverVariable6, solverVariable7, solverVariable8);
                        linearSystem.addConstraint(arrayRowCreateRow);
                    } else {
                        arrayList = arrayList2;
                        i5 = size;
                    }
                    f7 = f8;
                    constraintWidget14 = constraintWidget15;
                    i11++;
                    size = i5;
                    arrayList2 = arrayList;
                    f6 = 0.0f;
                }
            }
        }
        if (constraintWidget7 != null && (constraintWidget7 == constraintWidget8 || z3)) {
            ConstraintAnchor constraintAnchor6 = constraintWidget5.mListAnchors[i2];
            int i13 = i2 + 1;
            ConstraintAnchor constraintAnchor7 = constraintWidget6.mListAnchors[i13];
            SolverVariable solverVariable9 = constraintAnchor6.mTarget != null ? constraintAnchor6.mTarget.mSolverVariable : null;
            SolverVariable solverVariable10 = constraintAnchor7.mTarget != null ? constraintAnchor7.mTarget.mSolverVariable : null;
            ConstraintAnchor constraintAnchor8 = constraintWidget7.mListAnchors[i2];
            ConstraintAnchor constraintAnchor9 = constraintWidget8.mListAnchors[i13];
            if (solverVariable9 != null && solverVariable10 != null) {
                if (i == 0) {
                    f = constraintWidget13.mHorizontalBiasPercent;
                } else {
                    f = constraintWidget13.mVerticalBiasPercent;
                }
                linearSystem.addCentering(constraintAnchor8.mSolverVariable, solverVariable9, constraintAnchor8.getMargin(), f, solverVariable10, constraintAnchor9.mSolverVariable, constraintAnchor9.getMargin(), 7);
            }
        } else if (!z12 || constraintWidget7 == null) {
            int i14 = 8;
            if (z13 && constraintWidget7 != null) {
                boolean z14 = chainHead.mWidgetsMatchCount > 0 && chainHead.mWidgetsCount == chainHead.mWidgetsMatchCount;
                ConstraintWidget constraintWidget16 = constraintWidget7;
                ConstraintWidget constraintWidget17 = constraintWidget16;
                while (constraintWidget16 != null) {
                    ConstraintWidget constraintWidget18 = constraintWidget16.mNextChainWidget[i];
                    while (constraintWidget18 != null && constraintWidget18.getVisibility() == i14) {
                        constraintWidget18 = constraintWidget18.mNextChainWidget[i];
                    }
                    if (constraintWidget16 == constraintWidget7 || constraintWidget16 == constraintWidget8 || constraintWidget18 == null) {
                        constraintWidget = constraintWidget17;
                        i4 = 8;
                    } else {
                        ConstraintWidget constraintWidget19 = constraintWidget18 == constraintWidget8 ? null : constraintWidget18;
                        ConstraintAnchor constraintAnchor10 = constraintWidget16.mListAnchors[i2];
                        SolverVariable solverVariable11 = constraintAnchor10.mSolverVariable;
                        if (constraintAnchor10.mTarget != null) {
                            SolverVariable solverVariable12 = constraintAnchor10.mTarget.mSolverVariable;
                        }
                        int i15 = i2 + 1;
                        SolverVariable solverVariable13 = constraintWidget17.mListAnchors[i15].mSolverVariable;
                        int margin2 = constraintAnchor10.getMargin();
                        int margin3 = constraintWidget16.mListAnchors[i15].getMargin();
                        if (constraintWidget19 != null) {
                            constraintAnchor = constraintWidget19.mListAnchors[i2];
                            solverVariable = constraintAnchor.mSolverVariable;
                            solverVariable2 = constraintAnchor.mTarget != null ? constraintAnchor.mTarget.mSolverVariable : null;
                        } else {
                            constraintAnchor = constraintWidget8.mListAnchors[i2];
                            solverVariable = constraintAnchor != null ? constraintAnchor.mSolverVariable : null;
                            solverVariable2 = constraintWidget16.mListAnchors[i15].mSolverVariable;
                        }
                        if (constraintAnchor != null) {
                            margin3 += constraintAnchor.getMargin();
                        }
                        int i16 = margin3;
                        if (constraintWidget17 != null) {
                            margin2 += constraintWidget17.mListAnchors[i15].getMargin();
                        }
                        int i17 = margin2;
                        int i18 = z14 ? 8 : 4;
                        if (solverVariable11 == null || solverVariable13 == null || solverVariable == null || solverVariable2 == null) {
                            constraintWidget2 = constraintWidget19;
                            constraintWidget = constraintWidget17;
                            i4 = 8;
                        } else {
                            constraintWidget2 = constraintWidget19;
                            constraintWidget = constraintWidget17;
                            i4 = 8;
                            linearSystem.addCentering(solverVariable11, solverVariable13, i17, 0.5f, solverVariable, solverVariable2, i16, i18);
                        }
                        constraintWidget18 = constraintWidget2;
                    }
                    if (constraintWidget16.getVisibility() == i4) {
                        constraintWidget16 = constraintWidget;
                    }
                    constraintWidget17 = constraintWidget16;
                    i14 = 8;
                    constraintWidget16 = constraintWidget18;
                }
                ConstraintAnchor constraintAnchor11 = constraintWidget7.mListAnchors[i2];
                ConstraintAnchor constraintAnchor12 = constraintWidget5.mListAnchors[i2].mTarget;
                int i19 = i2 + 1;
                ConstraintAnchor constraintAnchor13 = constraintWidget8.mListAnchors[i19];
                ConstraintAnchor constraintAnchor14 = constraintWidget6.mListAnchors[i19].mTarget;
                if (constraintAnchor12 == null) {
                    i3 = 5;
                } else if (constraintWidget7 != constraintWidget8) {
                    i3 = 5;
                    linearSystem.addEquality(constraintAnchor11.mSolverVariable, constraintAnchor12.mSolverVariable, constraintAnchor11.getMargin(), 5);
                } else {
                    i3 = 5;
                    if (constraintAnchor14 != null) {
                        linearSystem.addCentering(constraintAnchor11.mSolverVariable, constraintAnchor12.mSolverVariable, constraintAnchor11.getMargin(), 0.5f, constraintAnchor13.mSolverVariable, constraintAnchor14.mSolverVariable, constraintAnchor13.getMargin(), 5);
                    }
                }
                if (constraintAnchor14 != null && constraintWidget7 != constraintWidget8) {
                    linearSystem.addEquality(constraintAnchor13.mSolverVariable, constraintAnchor14.mSolverVariable, -constraintAnchor13.getMargin(), i3);
                }
            }
        } else {
            boolean z15 = chainHead.mWidgetsMatchCount > 0 && chainHead.mWidgetsCount == chainHead.mWidgetsMatchCount;
            ConstraintWidget constraintWidget20 = constraintWidget7;
            ConstraintWidget constraintWidget21 = constraintWidget20;
            while (constraintWidget20 != null) {
                ConstraintWidget constraintWidget22 = constraintWidget20.mNextChainWidget[i];
                while (constraintWidget22 != null && constraintWidget22.getVisibility() == 8) {
                    constraintWidget22 = constraintWidget22.mNextChainWidget[i];
                }
                if (constraintWidget22 != null || constraintWidget20 == constraintWidget8) {
                    ConstraintAnchor constraintAnchor15 = constraintWidget20.mListAnchors[i2];
                    SolverVariable solverVariable14 = constraintAnchor15.mSolverVariable;
                    SolverVariable solverVariable15 = constraintAnchor15.mTarget != null ? constraintAnchor15.mTarget.mSolverVariable : null;
                    if (constraintWidget21 != constraintWidget20) {
                        solverVariable15 = constraintWidget21.mListAnchors[i2 + 1].mSolverVariable;
                    } else if (constraintWidget20 == constraintWidget7 && constraintWidget21 == constraintWidget20) {
                        solverVariable15 = constraintWidget5.mListAnchors[i2].mTarget != null ? constraintWidget5.mListAnchors[i2].mTarget.mSolverVariable : null;
                    }
                    int margin4 = constraintAnchor15.getMargin();
                    int i20 = i2 + 1;
                    int margin5 = constraintWidget20.mListAnchors[i20].getMargin();
                    if (constraintWidget22 != null) {
                        constraintAnchor2 = constraintWidget22.mListAnchors[i2];
                        SolverVariable solverVariable16 = constraintAnchor2.mSolverVariable;
                        solverVariable4 = constraintWidget20.mListAnchors[i20].mSolverVariable;
                        solverVariable3 = solverVariable16;
                    } else {
                        constraintAnchor2 = constraintWidget6.mListAnchors[i20].mTarget;
                        solverVariable3 = constraintAnchor2 != null ? constraintAnchor2.mSolverVariable : null;
                        solverVariable4 = constraintWidget20.mListAnchors[i20].mSolverVariable;
                    }
                    if (constraintAnchor2 != null) {
                        margin5 += constraintAnchor2.getMargin();
                    }
                    if (constraintWidget21 != null) {
                        margin4 += constraintWidget21.mListAnchors[i20].getMargin();
                    }
                    if (solverVariable14 == null || solverVariable15 == null || solverVariable3 == null || solverVariable4 == null) {
                        constraintWidget3 = constraintWidget22;
                    } else {
                        if (constraintWidget20 == constraintWidget7) {
                            margin4 = constraintWidget7.mListAnchors[i2].getMargin();
                        }
                        int i21 = margin4;
                        constraintWidget3 = constraintWidget22;
                        linearSystem.addCentering(solverVariable14, solverVariable15, i21, 0.5f, solverVariable3, solverVariable4, constraintWidget20 == constraintWidget8 ? constraintWidget8.mListAnchors[i20].getMargin() : margin5, z15 ? 8 : 5);
                    }
                }
                if (constraintWidget20.getVisibility() != 8) {
                    constraintWidget21 = constraintWidget20;
                }
                constraintWidget20 = constraintWidget3;
            }
        }
        if ((!z12 && !z13) || constraintWidget7 == null || constraintWidget7 == constraintWidget8) {
            return;
        }
        ConstraintAnchor constraintAnchor16 = constraintWidget7.mListAnchors[i2];
        int i22 = i2 + 1;
        ConstraintAnchor constraintAnchor17 = constraintWidget8.mListAnchors[i22];
        SolverVariable solverVariable17 = constraintAnchor16.mTarget != null ? constraintAnchor16.mTarget.mSolverVariable : null;
        SolverVariable solverVariable18 = constraintAnchor17.mTarget != null ? constraintAnchor17.mTarget.mSolverVariable : null;
        if (constraintWidget6 != constraintWidget8) {
            ConstraintAnchor constraintAnchor18 = constraintWidget6.mListAnchors[i22];
            r5 = constraintAnchor18.mTarget != null ? constraintAnchor18.mTarget.mSolverVariable : null;
        } else {
            r5 = solverVariable18;
        }
        if (constraintWidget7 == constraintWidget8) {
            constraintAnchor16 = constraintWidget7.mListAnchors[i2];
            constraintAnchor17 = constraintWidget7.mListAnchors[i22];
        }
        if (solverVariable17 == null || r5 == 0) {
            return;
        }
        int margin6 = constraintAnchor16.getMargin();
        if (constraintWidget8 != null) {
            constraintWidget6 = constraintWidget8;
        }
        linearSystem.addCentering(constraintAnchor16.mSolverVariable, solverVariable17, margin6, 0.5f, r5, constraintAnchor17.mSolverVariable, constraintWidget6.mListAnchors[i22].getMargin(), 5);
    }
}
