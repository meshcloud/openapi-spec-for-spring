package io.meshcloud.openapispecforspring.test.app67;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
class App67Controller {
    static final String WORKSPACE_V1 = "application/vnd.example.workspace.v1+json";
    static final String WORKSPACE_V2 = "application/vnd.example.workspace.v2+json";

    @DeleteMapping(path = "/workspaces/{name}", produces = WORKSPACE_V1)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteWorkspace(@PathVariable String name) {}

    @DeleteMapping("/workspaces/{name}/tags")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteWorkspaceTags(@PathVariable String name) {}

    @PostMapping(path = "/workspaces", produces = WORKSPACE_V1)
    void createWorkspaceV1() {}

    @PostMapping(path = "/workspaces", produces = WORKSPACE_V2)
    @ResponseStatus(HttpStatus.CREATED)
    WorkspaceV2 createWorkspaceV2() {
        return new WorkspaceV2("example");
    }

    record WorkspaceV2(String name) {}
}
