package com.bp.demo.controller;

import com.bp.demo.dto.SampleRequestDto;
import com.bp.demo.dto.SampleResponseDto;
import com.bp.demo.dto.SampleSearchCondition;
import com.bp.demo.service.SampleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/samples")
public class SampleController {

    private final SampleService sampleService;

    @GetMapping
    public String list(@ModelAttribute SampleSearchCondition condition,
                       @PageableDefault(size = 10) Pageable pageable,
                       Model model) {
        Page<SampleResponseDto> page = sampleService.search(condition, pageable);
        model.addAttribute("page", page);
        model.addAttribute("condition", condition);
        return "sample/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        SampleResponseDto dto = sampleService.findById(id);
        model.addAttribute("sample", dto);
        return "sample/detail";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("sampleRequest", new SampleRequestDto());
        return "sample/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("sampleRequest") SampleRequestDto dto,
                         BindingResult bindingResult,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "sample/form";
        }
        Long id = sampleService.save(dto);
        redirectAttributes.addFlashAttribute("message", "등록되었습니다.");
        return "redirect:/samples/" + id;
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        SampleResponseDto dto = sampleService.findById(id);
        SampleRequestDto request = new SampleRequestDto();
        request.setTitle(dto.getTitle());
        request.setContent(dto.getContent());
        model.addAttribute("sampleRequest", request);
        model.addAttribute("id", id);
        return "sample/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("sampleRequest") SampleRequestDto dto,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("id", id);
            return "sample/form";
        }
        sampleService.update(id, dto);
        redirectAttributes.addFlashAttribute("message", "수정되었습니다.");
        return "redirect:/samples/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        sampleService.delete(id);
        redirectAttributes.addFlashAttribute("message", "삭제되었습니다.");
        return "redirect:/samples";
    }
}
