# runtime bean inlays for multiple autowired beans
https://youtrack.jetbrains.com/issue/IDEA-387273/Spring-Debugger-bean-runtime-inlays-in-not-suspended-mode-are-shown-randomly-in-case-of-multiple-autowired-beans

1. open the controller class `com.mytests.spring.springdebuggerinlaysmultipleinjections.RestControllerForBeans` in editor
2. start debugger
3. observe the inlays for the autowired beans:

    only some `@Autowired`-annotated fields get the inlays (randomly)
4. put the breakpoint in any controller method and run this endpoint
5. observe the inlays for the autowired beans:
   
    now all inlays are present