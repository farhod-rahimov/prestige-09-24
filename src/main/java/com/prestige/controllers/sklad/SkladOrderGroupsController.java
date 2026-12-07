package com.prestige.controllers.sklad;

import com.prestige.models.order.OrderGroup;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/sklad/orders/groups")
public class SkladOrderGroupsController {

    @GetMapping
    public String main(Model model) {
        List<OrderGroup> orderGroups = new ArrayList<>();

        model.addAttribute("orderGroups", orderGroups);

        return "sklad/orders/groups";
    }

    @GetMapping("/add")
    public String addNewGroup(Model model, HttpSession session) {
        model.addAttribute("orderGroup", new OrderGroup());

        // orderGroup.setDefault usdSupplierCurrencyRate if not set

        return "sklad/orders/add-new-group";
    }
}
