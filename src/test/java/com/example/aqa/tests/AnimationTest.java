package com.example.aqa.tests;

import com.example.aqa.pages.AnimationPage;
import com.example.aqa.support.BaseUiTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AnimationTest extends BaseUiTest {

    @Test
    void movingTargetIsClickedAfterAnimationEnds() {
        AnimationPage page = new AnimationPage(driver).open(BASE_URL);

        page.startAnimation()
                .waitForAnimationEnd()
                .clickMovingTarget();

        assertEquals("Moving Target clicked. It's class name is 'btn btn-primary'", page.getStatus());
    }
}
