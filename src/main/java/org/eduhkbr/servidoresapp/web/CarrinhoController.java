package org.eduhkbr.servidoresapp.web;

import jakarta.servlet.http.HttpSession;
import org.eduhkbr.servidoresapp.cdi.CarrinhoComprasBean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controller simples para expor uma tela JSP de carrinho de compras.
 * Usa uma instância de CarrinhoComprasBean guardada na sessão HTTP.
 */
@Controller
@RequestMapping("/carrinho")
public class CarrinhoController {

    @GetMapping
    public String view(HttpSession session, Model model) {
        CarrinhoComprasBean carrinho = (CarrinhoComprasBean) session.getAttribute("carrinho");
        if (carrinho == null) {
            carrinho = new CarrinhoComprasBean();
            session.setAttribute("carrinho", carrinho);
        }
        model.addAttribute("carrinho", carrinho);
        return "carrinho"; // resolves to /WEB-INF/jsp/carrinho.jsp
    }

    @PostMapping("/adicionar")
    public String adicionar(@RequestParam String produto, @RequestParam Double preco, HttpSession session) {
        CarrinhoComprasBean carrinho = (CarrinhoComprasBean) session.getAttribute("carrinho");
        if (carrinho == null) {
            carrinho = new CarrinhoComprasBean();
            session.setAttribute("carrinho", carrinho);
        }
        carrinho.adicionarItem(produto, preco);
        return "redirect:/carrinho";
    }

    @PostMapping("/remover")
    public String remover(@RequestParam(required = false) Integer index,
                          @RequestParam(required = false) Double preco,
                          HttpSession session) {
        CarrinhoComprasBean carrinho = (CarrinhoComprasBean) session.getAttribute("carrinho");
        if (carrinho != null) {
            if (index != null) {
                carrinho.removerPorIndice(index);
            } else if (preco != null) {
                carrinho.removerItem(preco);
            }
        }
        return "redirect:/carrinho";
    }

    @PostMapping("/limpar")
    public String limpar(HttpSession session) {
        CarrinhoComprasBean carrinho = (CarrinhoComprasBean) session.getAttribute("carrinho");
        if (carrinho != null) {
            carrinho.limpar();
        }
        return "redirect:/carrinho";
    }
}
